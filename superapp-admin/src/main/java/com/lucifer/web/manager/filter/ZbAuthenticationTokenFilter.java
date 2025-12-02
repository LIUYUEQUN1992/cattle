package com.lucifer.web.manager.filter;

import com.lucifer.common.constant.Constants;
import com.lucifer.common.domain.zb.dto.ZbAccountDto;
import com.lucifer.common.utils.JwtUtils;
import com.lucifer.common.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 专门处理 /zb/** 相关接口的认证
 */
@Component
@RequiredArgsConstructor
public class ZbAuthenticationTokenFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        String requestURI = request.getRequestURI();
        if (requestURI.startsWith("/zb")) {
            String token = request.getHeader("Authorization");
            if (StringUtils.hasText(token) && token.startsWith(Constants.TOKEN_ZB_PREFIX)) {
                token = token.substring(3);
            }

            if (StringUtils.hasText(token)) {
                try {
                    ZbAccountDto accountDto = jwtUtils.getLoginUser(token, ZbAccountDto.class);
                    // 创建一个UsernamePasswordAuthenticationToken对象（这里把ZbAccountDto当作principal）
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(accountDto, null, null);
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    // 放到上下文
                    SecurityContextHolder.getContext().setAuthentication(authentication);

                } catch (Exception e) {
                    logger.error("Token解析失败", e);
                }
            }
        }
        chain.doFilter(request, response);
    }
}
