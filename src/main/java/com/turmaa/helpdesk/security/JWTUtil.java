package com.turmaa.helpdesk.security;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

/**
 * Classe utilitária para manipulação de tokens JWT.
 * Responsável por gerar, validar e extrair informações de tokens.
 */
@Component
public class JWTUtil {

    /**
     * Chave secreta usada para assinar o token JWT.
     * Definida no arquivo application.properties.
     */
    @Value("${jwt.secret}")
    private String secret;

    /**
     * Tempo de expiração do token em milissegundos.
     * Definido no arquivo application.properties.
     */
    @Value("${jwt.expiration}")
    private Long expiration;

    /**
     * Gera um token JWT com base no e-mail do usuário.
     *
     * @param email E-mail do usuário (será usado como subject do token)
     * @return Token JWT como String
     */
    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email) // Define o "subject" do token
                .setExpiration(new Date(System.currentTimeMillis() + expiration)) // Define a expiração
                .signWith(SignatureAlgorithm.HS512, secret.getBytes()) // Assina o token
                .compact(); // Retorna o token como String compactada
    }

    /**
     * Verifica se o token JWT é válido.
     *
     * @param token Token JWT a ser validado
     * @return true se o token for válido e não expirado; false caso contrário
     */
    public boolean tokenValido(String token) {
        Claims claims = getClaims(token);
        if (claims != null) {
            String username = claims.getSubject();
            Date expirationDate = claims.getExpiration();
            Date now = new Date(System.currentTimeMillis());
            return username != null && expirationDate != null && now.before(expirationDate);
        }
        return false;
    }

    /**
     * Recupera o e-mail (subject) armazenado no token.
     *
     * @param token Token JWT
     * @return E-mail contido no subject do token ou null se inválido
     */
    public String getUsername(String token) {
        Claims claims = getClaims(token);
        if (claims != null) {
            return claims.getSubject();
        }
        return null;
    }

    /**
     * Extrai os Claims (corpo com as informações) do token JWT.
     *
     * @param token Token JWT
     * @return Objeto Claims com as informações do token, ou null se inválido
     */
    private Claims getClaims(String token) {
        try {
            return Jwts.parser()
                    .setSigningKey(secret.getBytes())
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            return null;
        }
    }
}
