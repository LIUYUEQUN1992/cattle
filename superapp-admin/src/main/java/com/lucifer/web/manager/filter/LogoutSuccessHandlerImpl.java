package com.lucifer.web.manager.filter;

import com.alibaba.fastjson2.JSON;
import com.lucifer.common.constant.Constants;
import com.lucifer.common.core.domain.Result;
import com.lucifer.common.core.domain.model.LoginUser;
import com.lucifer.common.utils.MessageUtils;
import com.lucifer.common.utils.ServletUtils;
import com.lucifer.common.utils.StringUtils;
import com.lucifer.web.manager.factory.AsyncFactory;
import com.lucifer.web.manager.factory.AsyncManager;
import com.lucifer.web.service.other.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 自定义退出处理类 返回成功
 *
 * @author lucifer
 */
@Configuration
@RequiredArgsConstructor
public class LogoutSuccessHandlerImpl implements LogoutSuccessHandler {
    private final TokenService tokenService;

    /**
     * 退出处理
     *
     * @return
     */
    @Override
    public void onLogoutSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
            throws IOException, ServletException {
        LoginUser loginUser = tokenService.getLoginUser(request);
        if (StringUtils.isNotNull(loginUser)) {
            String userName = loginUser.getUsername();
            // 删除用户缓存记录
            tokenService.delLoginUser(loginUser.getToken());
            // 记录用户退出日志
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(userName, Constants.LOGOUT, MessageUtils.message("user.logout.success")));
        }
        ServletUtils.renderString(response, JSON.toJSONString(Result.success(MessageUtils.message("user.logout.success"))));
    }
}
