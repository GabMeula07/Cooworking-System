package dev.gabmeula.cooworking_system.config.security;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;

@Component
public class Argon2PasswordEncoder implements PasswordEncoder {

    private final Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);

    private final int iterations = 2;
    private final int memory = 65536;
    private final int parallelism = 1;

    @Override
    public String encode(CharSequence rawPassword) {
        char[] password = rawPassword.toString().toCharArray();
        try {

            return argon2.hash(iterations, memory, parallelism, password);
        } finally {

            argon2.wipeArray(password);
        }
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        char[] password = rawPassword.toString().toCharArray();
        try {
            // Verifica se a senha fornecida bate com o hash armazenado
            return argon2.verify(encodedPassword, password);
        } finally {
            argon2.wipeArray(password);
        }
    }
}
