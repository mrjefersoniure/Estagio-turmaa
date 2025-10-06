package com.turmaa.helpdesk.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.turmaa.helpdesk.security.JWTAuthenticationFilter;
import com.turmaa.helpdesk.security.JWTAuthorizationFilter;
import com.turmaa.helpdesk.security.JWTUtil;

/**
 * Configuração de segurança da aplicação usando Spring Security com JWT.
 * Estende WebSecurityConfigurerAdapter para customizar a segurança HTTP e autenticação.
 */
@Configuration
@EnableWebSecurity  // Ativa a segurança web do Spring Security
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private Environment env;  // Para acessar o perfil ativo da aplicação

    @Autowired
    private UserDetailsService userDetailsService;  // Serviço que carrega dados do usuário para autenticação

    @Autowired
    private JWTUtil jwtUtil;  // Utilitário para manipulação dos tokens JWT

    // URLs públicas que não exigem autenticação
    private static final String[] PUBLIC_MATCHERS = {
        "/h2-console/**",  // Console do H2 para teste
        "/login"           // Endpoint de login
    };

    /**
     * Configura a segurança HTTP: permissões, filtros JWT, CORS e sessão.
     */
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        // Se o perfil ativo for "test", libera frameOptions para uso do console H2
        if (Arrays.asList(env.getActiveProfiles()).contains("test")) {
            http.headers().frameOptions().disable();
        }

        // Configura CORS e desabilita CSRF (pois usaremos JWT e stateless)
        http.cors().and().csrf().disable();

        // Configura quais URLs são públicas e quais exigem autenticação
        http.authorizeRequests()
            .antMatchers(PUBLIC_MATCHERS).permitAll()  // Permite acesso sem autenticação
            .anyRequest().authenticated();             // Qualquer outra requisição exige autenticação

        // Adiciona filtro para autenticação via JWT (login)
        http.addFilter(new JWTAuthenticationFilter(authenticationManager(), jwtUtil));

        // Adiciona filtro para autorização via JWT (validar token nas requisições)
        http.addFilter(new JWTAuthorizationFilter(authenticationManager(), jwtUtil, userDetailsService));

        // Configura a sessão como stateless, pois usaremos tokens JWT
        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
    }

    /**
     * Configura o mecanismo de autenticação para usar o UserDetailsService e bcrypt para senhas.
     */
    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(bCryptPasswordEncoder());
    }

    /**
     * Bean para codificador de senhas usando BCrypt.
     * @return BCryptPasswordEncoder para criptografar senhas
     */
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Configura a política de CORS permitindo métodos HTTP comuns e aplicando configurações padrões.
     * @return Fonte de configuração CORS para o Spring Security
     */
    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration().applyPermitDefaultValues();
        // Permite métodos HTTP específicos
        configuration.setAllowedMethods(Arrays.asList("POST", "GET", "PUT", "DELETE", "OPTIONS"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // Aplica a configuração CORS para todas as rotas da aplicação
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
