package cl.dymcyber.wim100.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Objetos que Spring crea una sola vez y reparte donde se necesiten.
 *
 * BCrypt es el algoritmo que cifra las contrasenas. Cifra con una sal distinta
 * cada vez, asi que dos usuarias con la misma clave quedan con hashes
 * diferentes y no se puede deducir una desde la otra.
 */
@Configuration
public class ConfiguracionBeans {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
