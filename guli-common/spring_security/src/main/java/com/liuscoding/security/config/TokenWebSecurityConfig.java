package com.liuscoding.security.config;


import com.liuscoding.security.filter.TokenAuthenticationFilter;
import com.liuscoding.security.filter.TokenLoginFilter;
import com.liuscoding.security.security.DefaultPasswordEncoder;
import com.liuscoding.security.security.TokenLogoutHandler;
import com.liuscoding.security.security.TokenManager;
import com.liuscoding.security.security.UnauthorizedEntryPoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;

/**
 * <p>
 * Security配置类（Spring Security 7：WebSecurityConfigurerAdapter 已移除，改为声明 SecurityFilterChain Bean）
 * </p>
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class TokenWebSecurityConfig {

    private final UserDetailsService userDetailsService;
    private final TokenManager tokenManager;
    private final DefaultPasswordEncoder defaultPasswordEncoder;
    private final RedisTemplate redisTemplate;


    public TokenWebSecurityConfig(UserDetailsService userDetailsService, DefaultPasswordEncoder defaultPasswordEncoder,
                                  TokenManager tokenManager, RedisTemplate redisTemplate) {
        this.userDetailsService = userDetailsService;
        this.defaultPasswordEncoder = defaultPasswordEncoder;
        this.tokenManager = tokenManager;
        this.redisTemplate = redisTemplate;
    }

    /**
     * 配置设置
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .exceptionHandling(handling -> handling.authenticationEntryPoint(new UnauthorizedEntryPoint()))
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
                .logout(logout -> logout.logoutUrl("/admin/acl/index/logout")
                        .addLogoutHandler(new TokenLogoutHandler(tokenManager, redisTemplate)))
                .addFilter(new TokenLoginFilter(authenticationManager(http), tokenManager, redisTemplate))
                .addFilter(new TokenAuthenticationFilter(authenticationManager(http), tokenManager, redisTemplate))
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    /**
     * 密码处理
     */
    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder builder = http.getSharedObject(AuthenticationManagerBuilder.class);
        builder.userDetailsService(userDetailsService).passwordEncoder(defaultPasswordEncoder);
        return builder.build();
    }

    /**
     * 配置哪些请求不拦截
     */
    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return web -> web.ignoring().requestMatchers(
                "/api/**", "/swagger-resources/**", "/webjars/**", "/v2/**",
                "/swagger-ui.html/**", "/doc.html/**"
        );
    }
}
