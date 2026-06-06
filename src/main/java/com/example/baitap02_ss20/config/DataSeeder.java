package com.example.baitap02_ss20.config;

import com.example.baitap02_ss20.entity.Account;
import com.example.baitap02_ss20.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if(accountRepository.findByUsername("admin").isEmpty()) {

            Account account = new Account();

            account.setUsername("admin");
            account.setPassword(
                    passwordEncoder.encode("123456")
            );
            account.setIsActive(true);

            accountRepository.save(account);
        }
    }
}