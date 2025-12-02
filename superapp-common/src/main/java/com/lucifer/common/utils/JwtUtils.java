package com.lucifer.common.utils;


import com.alibaba.fastjson2.JSON;
import com.lucifer.common.constant.Constants;
import com.lucifer.common.constant.HttpStatus;
import com.lucifer.common.core.domain.model.LoginUser;
import com.lucifer.common.domain.zb.dto.ZbAccountDto;
import com.lucifer.common.exception.ServiceException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.Map;

import static com.lucifer.common.utils.SecurityUtils.getAuthentication;

@Slf4j
@Component
public class JwtUtils {

    // 令牌秘钥
    @Value("${token.secret}")
    private String SECRET_KEY;
    private static final long EXPIRE_TIME = 7 * 24 * 60 * 60 * 1000L; // 7天
    public static ZbAccountDto getLoginUser() {
        try {
            return (ZbAccountDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        } catch (Exception e) {
            throw new ServiceException("获取用户信息异常", HttpStatus.UNAUTHORIZED);
        }
    }

    public String createToken(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY.getBytes())
                .compact();
    }

    public Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY.getBytes())
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * 从token里取出LOGIN_NZ_KEY并反序列化成对象
     */
    public <T> T getLoginUser(String token, Class<T> clazz) {
        Claims claims = parseToken(token);
        Object userJson = claims.get(Constants.LOGIN_NZ_KEY);
        if (userJson == null) {
            throw new RuntimeException("Token中找不到用户信息");
        }
        return JSON.parseObject(userJson.toString(), clazz);
    }
}
