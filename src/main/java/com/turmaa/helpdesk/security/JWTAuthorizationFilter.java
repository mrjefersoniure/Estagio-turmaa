package com.turmaa.helpdesk.security;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import io.jsonwebtoken.ExpiredJwtException;

public class JWTAuthorizationFilter extends BasicAuthenticationFilter {

    // Utilitário para geração e validação de tokens JWT
    private JWTUtil jwtUtil;

    // Serviço para carregar os detalhes do usuário (usado para verificar permissões)
    private UserDetailsService userDetailsService;

    // Construtor que recebe o AuthenticationManager e dependências
    public JWTAuthorizationFilter(org.springframework.security.authentication.AuthenticationManager authenticationManager,
                                  JWTUtil jwtUtil, UserDetailsService userDetailsService) {
        super(authenticationManager);
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    /**
     * Método que intercepta todas as requisições HTTP.
     * Verifica se existe um token JWT válido no cabeçalho Authorization.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws IOException, ServletException {

        // Recupera o valor do cabeçalho "Authorization"
        String header = request.getHeader("Authorization");

        // Verifica se o cabeçalho está ausente ou não começa com "Bearer "
        if (header == null || !header.startsWith("Bearer ")) {
            // Se não houver token, segue com o fluxo normal da requisição
            chain.doFilter(request, response);
            return;
        }

        // Tenta obter a autenticação com base no token extraído
        UsernamePasswordAuthenticationToken authentication = getAuthentication(header.substring(7)); // remove "Bearer "

        // Se não conseguiu autenticar (token inválido, expirado, etc.), segue sem autenticar
        if (authentication == null) {
            chain.doFilter(request, response);
            return;
        }

        // Se a autenticação foi bem-sucedida, define no contexto de segurança do Spring
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Continua o processamento da requisição
        chain.doFilter(request, response);
    }

    /**
     * Método que valida o token JWT e retorna a autenticação do usuário se for válido.
     */
    private UsernamePasswordAuthenticationToken getAuthentication(String token) {
        try {
            // Verifica se o token é válido
            if (jwtUtil.tokenValido(token)) {
                // Recupera o nome do usuário a partir do token
                String username = jwtUtil.getUsername(token);

                // Carrega os detalhes do usuário do banco de dados (ou outro backend configurado)
                UserDetails user = userDetailsService.loadUserByUsername(username);

                // Retorna o token de autenticação com as permissões do usuário
                return new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
            }
        } catch (ExpiredJwtException e) {
            // Token expirado — silenciosamente ignorado (não autentica)
        }

        // Se o token não for válido ou estiver expirado, retorna null
        return null;
    }
}
