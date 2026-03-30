package com.example.demo_buoi6.service;

import com.example.demo_buoi6.model.Account;
import com.example.demo_buoi6.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AccountService implements UserDetailsService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Trying to login user: " + username);
        Account account = accountRepository.findByLoginName(username)
                .orElseThrow(() -> {
                    System.out.println("User not found in DB: " + username);
                    return new UsernameNotFoundException("Could not find user");
                });

        System.out.println("User found: " + account.getLogin_name() + ", password length in DB: " + account.getPassword().length() + " with roles: " + 
                account.getRoles().stream().map(r -> r.getName()).collect(Collectors.joining(", ")));

        Set<SimpleGrantedAuthority> authorities = account.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toSet());

        return new org.springframework.security.core.userdetails.User(
                account.getLogin_name(),
                account.getPassword(),
                authorities
        );
    }
}
