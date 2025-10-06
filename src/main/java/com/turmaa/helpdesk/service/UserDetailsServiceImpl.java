package com.turmaa.helpdesk.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.turmaa.helpdesk.domain.Pessoa;
import com.turmaa.helpdesk.repositories.PessoaRepository;
import com.turmaa.helpdesk.security.UserSS;

/**
 * Implementação de {@link UserDetailsService} usada pelo Spring Security
 * para autenticar usuários com base em seus dados armazenados no banco.
 */
@Service // Indica que esta classe é um componente de serviço gerenciado pelo Spring
public class UserDetailsServiceImpl implements UserDetailsService {

    // Injeta o repositório da entidade Pessoa para buscar dados no banco
    @Autowired
    private PessoaRepository pessoaRepository;

    /**
     * Carrega um usuário com base no e-mail (username) fornecido durante o login.
     *
     * @param email o e-mail enviado pelo usuário no formulário de autenticação
     * @return objeto UserDetails contendo informações necessárias para autenticação e autorização
     * @throws UsernameNotFoundException se o e-mail não estiver cadastrado
     */
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Busca uma Pessoa no banco pelo e-mail (como o sistema permite login por e-mail)
        Optional<Pessoa> pessoa = pessoaRepository.findByEmail(email);

        // Se encontrou, retorna uma instância de UserSS com os dados do usuário
        if (pessoa.isPresent()) {
            return new UserSS(
                pessoa.get().getId(),         // ID do usuário
                pessoa.get().getEmail(),      // e-mail (login)
                pessoa.get().getSenha(),      // senha criptografada
                pessoa.get().getPerfis()      // perfis (roles) do usuário: ADMIN, CLIENTE, etc.
            );
        }

        // Se não encontrou ninguém com esse e-mail, lança exceção tratada pelo Spring Security
        throw new UsernameNotFoundException(email);
    }
}
