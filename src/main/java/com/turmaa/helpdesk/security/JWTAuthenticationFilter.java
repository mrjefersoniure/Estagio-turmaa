package com.turmaa.helpdesk.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.turmaa.helpdesk.domain.dtos.CredenciaisDTO;

/**
 * Filtro de autenticação JWT que intercepta as requisições de login,
 * autentica as credenciais fornecidas e, se bem-sucedido, gera um token JWT.
 */
public class JWTAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    // Gerenciador de autenticação do Spring Security
    private AuthenticationManager authenticationManager;

    // Utilitário de manipulação de JWT (geração e validação de tokens)
    private JWTUtil jwtUtil;

    // Construtor que injeta o AuthenticationManager e utilitário JWT
    public JWTAuthenticationFilter(AuthenticationManager authenticationManager, JWTUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    /**
     * Método executado ao tentar autenticar.
     * Ele lê as credenciais da requisição e tenta autenticar o usuário.
     */
    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
            throws AuthenticationException {
        try {
            // Converte os dados da requisição JSON (email e senha) para um DTO
            CredenciaisDTO creds = new ObjectMapper().readValue(request.getInputStream(), CredenciaisDTO.class);

            // Cria um token de autenticação com as credenciais recebidas
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(creds.getEmail(), creds.getSenha(), new ArrayList<>());

            // Executa a autenticação com o AuthenticationManager
            return authenticationManager.authenticate(authToken);
        } catch (IOException e) {
            // Em caso de erro na leitura dos dados, lança exceção
            throw new RuntimeException(e);
        }
    }

    /**
     * Método executado quando a autenticação for bem-sucedida.
     * Um token JWT é gerado e adicionado no cabeçalho da resposta.
     */
    @Override
    protected void successfulAuthentication(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain,
            Authentication auth) throws IOException, ServletException {

        // Obtém o nome do usuário autenticado (normalmente o email)
        String username = ((UserSS) auth.getPrincipal()).getUsername();

        // Gera o token JWT com base no nome de usuário
        String token = jwtUtil.generateToken(username);

        // Adiciona o token JWT no cabeçalho da resposta (Authorization: Bearer token)
        response.setHeader("Authorization", "Bearer " + token);

        // Permite que o front-end acesse o cabeçalho Authorization
        response.setHeader("access-control-expose-headers", "Authorization");
    }

    /**
     * Método executado quando a autenticação falha.
     * Retorna um erro JSON personalizado com status 401 (Unauthorized).
     */
    @Override
    protected void unsuccessfulAuthentication(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException failed) throws IOException, ServletException {

        // Define o status HTTP como 401 (não autorizado)
        response.setStatus(401);

        // Define o tipo da resposta como JSON
        response.setContentType("application/json");

        // Escreve a resposta de erro no corpo da requisição
        response.getWriter().append(json());
    }

    /**
     * Método auxiliar que retorna um JSON de erro personalizado.
     * @return String JSON com os detalhes da falha de autenticação
     */
    private String json() {
        long date = new Date().getTime(); // Timestamp atual
        return "{\"timestamp\": " + date + ", "
                + "\"status\": 401, "
                + "\"error\": \"Não autorizado\", "
                + "\"message\": \"Email ou senha inválidos\", "
                + "\"path\": \"/login\"}";
    }
}
