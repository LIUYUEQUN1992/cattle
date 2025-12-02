package com.lucifer.business.service.impl;


import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.yulichang.toolkit.MPJWrappers;
import com.lucifer.business.service.LotteryMemberService;
import com.lucifer.common.core.redis.RedisCache;
import com.lucifer.common.domain.business.*;
import com.lucifer.common.domain.business.dto.*;
import com.lucifer.common.domain.business.mapper.*;
import com.lucifer.common.domain.business.query.LotteryMemberAccountQuery;
import com.lucifer.common.domain.business.query.LotteryMemberCouponQuery;
import com.lucifer.common.utils.DateUtils;
import com.lucifer.common.utils.SignInRewardUtils;
import com.lucifer.common.utils.StringUtils;
import com.lucifer.common.utils.bean.BeanUtils;
import com.lucifer.common.utils.http.HttpUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class LotteryMemberServiceImpl extends ServiceImpl<LotteryMemberMapper, LotteryMember> implements LotteryMemberService {

    @Value("${wx.miniapp.appid}")
    private String appId;

    @Value("${wx.miniapp.secret}")
    private String secret;

    private final LotteryCouponMapper lotteryCouponMapper;

    private final LotteryMemberCouponMapper lotteryMemberCouponMapper;

    private final LotteryMemberWaterMapper lotteryMemberWaterMapper;

    private final LotterySignRewardMapper lotterySignRewardMapper;

    private final LotteryMemberMapper lotteryMemberMapper;

    private final RedisCache redisCache;

    private static final String WX_LOGIN_URL = "https://api.weixin.qq.com/sns/jscode2session";

    @Override
    public LotteryMember login(String openid, String encryptedData, String iv, String inviterId) {
        if (StringUtils.isEmpty(openid)) {
            throw new RuntimeException("openid 不能为空");
        }
        // 2. 查询数据库，判断用户是否存在
        LotteryMember user = this.getOne(new LambdaQueryWrapper<LotteryMember>().eq(LotteryMember::getOpenid, openid));
        if (user == null) {
            throw new RuntimeException("用户不存在：" + openid);
        }
        String sessionKey = user.getSessionKey();

        if (openid == null && sessionKey == null) {
            log.error("微信登录失败，错误信息openid或sessionKey为空");
            throw new RuntimeException("微信授权失败");
        }
        log.info("微信登录成功，openid: {}", openid);
        // 解密手机号
        String decryptStr = decrypt(encryptedData, sessionKey, iv);
        log.info("微信登录成功，解密后的数据: {}", decryptStr);
        JSONObject jsonObject = JSONObject.parseObject(decryptStr);

        String phone = jsonObject.getString("purePhoneNumber");
        if (StringUtils.isNotEmpty(phone)) {
            user.setPhone(phone);
        }
        user.setLastLoginTime(new Date());
        // 绑定邀请人
        if (inviterId != null) {
            LotteryMember inviter = this.getById(inviterId);
            if (inviter != null) {
                user.setParentId(inviter.getId());
                //8. 触发分享逻辑上级用户获得一张现金卷
                giveCoupon(inviter.getId(), 1);
            }
        }
        Long id = user.getId();
        //发放卡券
        Long countNums = lotteryMemberCouponMapper.selectCount(new LambdaQueryWrapper<LotteryMemberCouponEntity>().eq(LotteryMemberCouponEntity::getMemberId, id));
        if (countNums <= 0) {
            giveCoupon(user.getId(), 10);
        }
        this.updateById(user);
        //插入缓存
        redisCache.setCacheObject(user.getId().toString(), user);
        return user;
    }

    private void giveCoupon(long memberId, long nums) {
        LotteryCouponDto lotteryCouponDto = lotteryCouponMapper.selectJoinOne(LotteryCouponDto.class, MPJWrappers.<LotteryCouponEntity>lambdaJoin().selectAll(LotteryCouponEntity.class).eq(LotteryCouponEntity::getCouponType, 0));
        if (lotteryCouponDto != null) {
            for (int i = 0; i < nums; i++) {
                //送10张满减卷
                Long id = lotteryCouponDto.getId();
                LotteryMemberCouponEntity lotteryMemberCouponEntity = new LotteryMemberCouponEntity();
                lotteryMemberCouponEntity.setCouponId(id);
                lotteryMemberCouponEntity.setCouponName(lotteryCouponDto.getName());
                lotteryMemberCouponEntity.setFaceValue(lotteryCouponDto.getFaceValue());
                lotteryMemberCouponEntity.setMinSpend(lotteryCouponDto.getMinSpend());
                lotteryMemberCouponEntity.setMemberId(memberId);
                lotteryMemberCouponEntity.setStartTime(new Date());
                lotteryMemberCouponEntity.setEndTime(DateUtils.addDays(new Date(), lotteryCouponDto.getValidDays()));
                lotteryMemberCouponEntity.setStatus("0");
                lotteryMemberCouponMapper.insert(lotteryMemberCouponEntity);
            }
        }
    }

    private void insertCoupon(LotteryMember user) {
        LotteryCouponEntity coupon = new LotteryCouponEntity();
        coupon.setName("被邀请卡券");
        coupon.setCouponType(2L);
        coupon.setFaceValue(BigDecimal.valueOf(2));
        coupon.setMinSpend(BigDecimal.valueOf(100));
    }

    @Override
    public LotteryMember getMemberInfo(String id) {
        return this.getById(id);
    }

    @Override
    public LotteryMemberAccountDto accountInfo(LotteryMemberAccountQuery query, String token) {
        String memberId = token;
        if (token == null) {
            memberId = query.getMemberId();
        }
        LotteryMember member = this.getById(memberId);

        LotteryMemberAccountDto dto = new LotteryMemberAccountDto();
        if (member != null) {
            dto.setMemberId(memberId);
            dto.setFb(member.getFb());
            dto.setItems(buildAccountItems(memberId, query.getZc(), query.getMouthStr()));
        }
        return dto;
    }

    @Override
    public void signReward(Long memberId) {
        //获取福币
        int todayReward = SignInRewardUtils.getTodayReward();
        //更新福币
        LotteryMember lotteryMember = this.getById(memberId);
        if (lotteryMember != null) {
            lotteryMember.setFb(lotteryMember.getFb().add(BigDecimal.valueOf(todayReward)));
            this.updateById(lotteryMember);
            //插入流水
            LotteryMemberWaterEntity waterEntity = new LotteryMemberWaterEntity();
            waterEntity.setMemberId(memberId);
            waterEntity.setAmount(BigDecimal.valueOf(todayReward));
            waterEntity.setDescription("签到获取");
            waterEntity.setTransactionTime(new Date());
            lotteryMemberWaterMapper.insert(waterEntity);
        }
        //改变签到状态
        int value = LocalDate.now().getDayOfWeek().getValue();

        QueryWrapper<LotterySignRewardEntity> signReward = new QueryWrapper<>();
        signReward.lambda().eq(LotterySignRewardEntity::getMemberId, memberId);
        signReward.lambda().eq(LotterySignRewardEntity::getIsDq, true);
        signReward.lambda().eq(LotterySignRewardEntity::getWeekNumber, value);
        LotterySignRewardEntity lotterySignReward = lotterySignRewardMapper.selectOne(signReward);
        if (lotterySignReward != null) {
            lotterySignReward.setRewardTime(new Date());
            lotterySignReward.setIsLq(true);
            lotterySignRewardMapper.updateById(lotterySignReward);
        }
    }

    @Override
    public LotteryMemberSignIndexDto signRewardList(Long memberId) {
        LotteryMemberSignIndexDto dto = new LotteryMemberSignIndexDto();
        //改变签到状态
        List<LotterySignRewardDto> lotterySignRewardEntities = lotterySignRewardMapper.selectJoinList(
                LotterySignRewardDto.class,
                MPJWrappers.<LotterySignRewardEntity>lambdaJoin().selectAll(LotterySignRewardEntity.class)
                        .eq(LotterySignRewardEntity::getMemberId, memberId)
                        .eq(LotterySignRewardEntity::getIsDq, true)
        );
        long signCount = lotterySignRewardEntities.stream().filter(LotterySignRewardDto::getIsLq).count();
        dto.setSignCount(signCount);

        BigDecimal fb = this.getMemberInfo(String.valueOf(memberId)).getFb();
        long myFb = fb.longValue();
        dto.setMyFb(myFb);

        dto.setSignTomorrow(SignInRewardUtils.getTomorrowSignDay());

        if (CollectionUtils.isEmpty(lotterySignRewardEntities)) {
            //自动生成本周的数据记录
            String[] currentWeekDates = SignInRewardUtils.getCurrentWeekDates();
            for (int i = 0; i < currentWeekDates.length; i++) {
                LotterySignRewardEntity lotterySignRewardEntity = getLotterySignRewardEntity(memberId, i, currentWeekDates);
                lotterySignRewardMapper.insert(lotterySignRewardEntity);
                LotterySignRewardDto lotterySignRewardDto = BeanUtils.copyBean(lotterySignRewardEntity, LotterySignRewardDto.class);
                lotterySignRewardEntities.add(lotterySignRewardDto);
            }
        }
        dto.setItems(lotterySignRewardEntities);
        return dto;
    }

    private static LotterySignRewardEntity getLotterySignRewardEntity(Long memberId, int i, String[] currentWeekDates) {
        LotterySignRewardEntity lotterySignRewardEntity = new LotterySignRewardEntity();
        lotterySignRewardEntity.setMemberId(memberId);
        lotterySignRewardEntity.setWeekNumber(i + 1);
        lotterySignRewardEntity.setRewardAmount(BigDecimal.valueOf(SignInRewardUtils.getRewardForDay(i + 1)));
        lotterySignRewardEntity.setIsLq(false);
        lotterySignRewardEntity.setDateStr(currentWeekDates[i]);
        lotterySignRewardEntity.setIsDq(true);
        lotterySignRewardEntity.setRewardTime(null);
        return lotterySignRewardEntity;
    }

    @Override
    public Map<String, Object> handleLogin(String code) {
        // 1. 获取openid和session_key
        Map<String, String> sessionInfo = getSessionInfo(code);
        String openid = sessionInfo.get("openid");
        String sessionKey = sessionInfo.get("session_key");

        // 2. 检查用户是否存在
        LotteryMember lotteryMember = lotteryMemberMapper.selectOne(new QueryWrapper<LotteryMember>().lambda().eq(LotteryMember::getOpenid, openid));
        boolean needPhone = false;

        // 3. 保存/更新用户信息
        if (lotteryMember == null) {
            lotteryMember = new LotteryMember();
            lotteryMember.setOpenid(openid);
            lotteryMember.setSessionKey(sessionKey);
            lotteryMember.setFb(BigDecimal.ZERO);
            lotteryMember.setRegisterTime(new Date());
            lotteryMemberMapper.insert(lotteryMember);
            needPhone = true;
        }
        lotteryMember.setLastLoginTime(new Date());
        lotteryMemberMapper.updateById(lotteryMember);

        // 4. 返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("openid", openid);
        result.put("needPhone", needPhone);
        if (!needPhone){
            result.put("id", lotteryMember.getId());
            result.put("registerTime", DateUtils.dateTime(lotteryMember.getRegisterTime()));
            result.put("openid", lotteryMember.getOpenid());
            result.put("fb", lotteryMember.getFb());
            result.put("phone", lotteryMember.getPhone());
        }
        return result;
    }

    @Override
    public LotteryMemberCouponsDto couponsInfo(LotteryMemberCouponQuery query, String token) {
        String memberId = token;
        if (memberId == null) {
            memberId = query.getMemberId();
        }
        LotteryMemberCouponsDto dto = new LotteryMemberCouponsDto();
        dto.setMemberId(memberId);

        List<LotteryMemberCouponEntity> oneItems = lotteryMemberCouponMapper.selectList(new LambdaQueryWrapper<LotteryMemberCouponEntity>()
                .eq(LotteryMemberCouponEntity::getMemberId, memberId)
                .eq(LotteryMemberCouponEntity::getStatus, 0));
        List<LotteryMemberCouponEntity> twoItems = lotteryMemberCouponMapper.selectList(new LambdaQueryWrapper<LotteryMemberCouponEntity>()
                .eq(LotteryMemberCouponEntity::getMemberId, memberId)
                .eq(LotteryMemberCouponEntity::getStatus, 1));
        List<LotteryMemberCouponEntity> threeItems = lotteryMemberCouponMapper.selectList(new LambdaQueryWrapper<LotteryMemberCouponEntity>()
                .eq(LotteryMemberCouponEntity::getMemberId, memberId)
                .eq(LotteryMemberCouponEntity::getStatus, 2));

        if (!CollectionUtils.isEmpty(oneItems)) {
            dto.setItemsOne(BeanUtils.copyList(oneItems, LotteryMemberCouponsItemDto.class));
            dto.setOneNums(oneItems.size());
        }
        if (!CollectionUtils.isEmpty(twoItems)) {
            dto.setItemsTwo(BeanUtils.copyList(twoItems, LotteryMemberCouponsItemDto.class));
            dto.setTwoNums(twoItems.size());
        }
        if (!CollectionUtils.isEmpty(threeItems)) {
            dto.setItemsThree(BeanUtils.copyList(threeItems, LotteryMemberCouponsItemDto.class));
            dto.setThreeNums(threeItems.size());
        }
        return dto;
    }

    private Map<String, String> getSessionInfo(String code) {
        String url = WX_LOGIN_URL + "?appid=" + appId + "&secret=" + secret + "&js_code=" + code + "&grant_type=authorization_code";
        String result = HttpUtils.sendGet(url);
        JSONObject jsonObject = JSONObject.parseObject(result);
        if (jsonObject.containsKey("errcode")) {
            throw new RuntimeException("微信接口错误: " + jsonObject.getString("errmsg"));
        }
        String openid = jsonObject.getString("openid");
        String sessionKey = jsonObject.getString("session_key");

        Map<String, String> resultStr = new HashMap<>();
        resultStr.put("openid", openid);
        resultStr.put("session_key", sessionKey);
        return resultStr;
    }

    private List<LotteryMemberAccountItemDto> buildAccountItems(String memberId, Boolean zc, String mouthStr) {
        // 直接初始化返回列表
        List<LotteryMemberAccountItemDto> lotteryMemberAccountItemDtos = new ArrayList<>();
        // 构建查询条件
        boolean hasMouthStr = StringUtils.isNotEmpty(mouthStr);
        // 如果 zc 为空，直接返回空列表
        if (zc == null) {
            lotteryMemberAccountItemDtos = lotteryMemberWaterMapper.selectJoinList(LotteryMemberAccountItemDto.class,
                    MPJWrappers.<LotteryMemberWaterEntity>lambdaJoin()
                            .eq(LotteryMemberWaterEntity::getMemberId, memberId)
                            .like(hasMouthStr, LotteryMemberWaterEntity::getTransactionTime, mouthStr)
            );
        } else {
            // 执行查询
            lotteryMemberAccountItemDtos = lotteryMemberWaterMapper.selectJoinList(LotteryMemberAccountItemDto.class,
                    MPJWrappers.<LotteryMemberWaterEntity>lambdaJoin()
                            .eq(LotteryMemberWaterEntity::getMemberId, memberId)
                            .apply(zc, "amount >= 0")  // 当 zc 为 true，筛选大于等于 0
                            .apply(!zc, "amount <= 0") // 当 zc 为 false，筛选小于等于 0
                            .like(hasMouthStr, LotteryMemberWaterEntity::getTransactionTime, mouthStr)
            );
        }
        return lotteryMemberAccountItemDtos;
    }


    public static String decrypt(String encryptedData, String sessionKey, String iv) {
        try {
            byte[] data = Base64.getDecoder().decode(encryptedData);
            byte[] key = Base64.getDecoder().decode(sessionKey);
            byte[] ivByte = Base64.getDecoder().decode(iv);

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            SecretKeySpec secretKeySpec = new SecretKeySpec(key, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(ivByte);

            cipher.init(Cipher.DECRYPT_MODE, secretKeySpec, ivParameterSpec);
            byte[] result = cipher.doFinal(data);

            return new String(result, "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException("解密失败", e);
        }
    }
}
