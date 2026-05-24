package dev.gabmeula.cooworking_system.auth.usecase;

import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import dev.gabmeula.cooworking_system.auth.dto.RegisterRequestDTO;
import dev.gabmeula.cooworking_system.auth.dto.UserResponseDTO;
import dev.gabmeula.cooworking_system.auth.entity.User;
import dev.gabmeula.cooworking_system.auth.repository.UserRepository;
import dev.gabmeula.cooworking_system.organization.entity.Organization;
import dev.gabmeula.cooworking_system.shared.utils.SlugUtils;
import jakarta.transaction.Transactional;

@Service
public class CreateAccountWithOrganization {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public CreateAccountWithOrganization(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponseDTO execute(RegisterRequestDTO dto) {
        String slug = SlugUtils.slugify(dto.orgName()) + "-" + UUID.randomUUID().toString().substring(0, 8);

        Organization org = new Organization(dto.orgName(), slug);

        String hashPassword = passwordEncoder.encode(dto.password());
        User user = new User(dto.name(), dto.email(), hashPassword, org);

        userRepository.save(user);
        UserResponseDTO userResponse = new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getOrganizationName());

        return userResponse;
    }

}
