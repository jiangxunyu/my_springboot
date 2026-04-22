package com.jxy.my_springboot_project.security.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author jxy
 * @date 2021/8/26
 * @Description
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "jwt")
public class SecurityProperties {

    public String secret;

    public String tokenHeader;

    public String tokenPrefix;

    public Long expiration;

    public String antMatchers;

    public String codeKey;
}
