package com.lucifer.common.config;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import java.time.ZoneId;
import java.util.TimeZone;

/**
 * 程序注解配置
 *
 * @author lucifer
 */
@Configuration
// 表示通过aop框架暴露该代理对象,AopContext能够访问
@EnableAspectJAutoProxy(exposeProxy = true)
// 指定要扫描的Mapper类的包的路径
@MapperScan("com.lucifer.**.mapper")
@Slf4j
public class ApplicationConfig {
    /**
     * 时区配置
     */
    @Bean
    public Jackson2ObjectMapperBuilderCustomizer jacksonObjectMapperCustomization() {
        TimeZone aDefault = TimeZone.getTimeZone(ZoneId.of("Asia/Shanghai"));
        log.info("项目时区:{}", aDefault.getID());
        return jacksonObjectMapperBuilder -> jacksonObjectMapperBuilder.timeZone(aDefault);
    }
}
