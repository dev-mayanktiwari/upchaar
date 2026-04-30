package tech.mayanktiwari.upchaar.service;

import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.EMAIL;
import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.USER;
import static tech.mayanktiwari.upchaar.common.exception.Error.record_already_exist;
import static tech.mayanktiwari.upchaar.common.exception.Error.record_not_found;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.mayanktiwari.upchaar.dto.auth.UserLoginRequest;
import tech.mayanktiwari.upchaar.dto.auth.UserLoginResponse;
import tech.mayanktiwari.upchaar.dto.auth.UserRegisterRequest;
import tech.mayanktiwari.upchaar.dto.auth.UserRegisterResponse;
import tech.mayanktiwari.upchaar.entity.User;
import tech.mayanktiwari.upchaar.events.UserRegisteredEvent;
import tech.mayanktiwari.upchaar.mapper.UserMapper;
import tech.mayanktiwari.upchaar.repository.UserRepository;
import tech.mayanktiwari.upchaar.security.JwtService;
import tech.mayanktiwari.upchaar.utils.PasswordService;

@Service
@RequiredArgsConstructor
public class AuthService {

    UserRepository userRepository;
    PasswordService passwordService;
    UserMapper userMapper;
    ApplicationEventPublisher eventPublisher;
    JwtService jwtService;

    @Transactional
    public UserRegisterResponse createUser(UserRegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw record_already_exist.build(USER, request.getEmail());
        }

        User user = userMapper.toRegisterEntity(request);
        user.setPasswordHash(passwordService.encode(request.getPassword()));

        User saved = userRepository.save(user);

        eventPublisher.publishEvent(
            UserRegisteredEvent.builder()
                .userId(user.getId())
                .email(saved.getEmail())
                .name(saved.getEmail().split("@")[0])
                .build()
        );

        return userMapper.toRegisterResponse(saved);
    }

    @Transactional
    public UserLoginResponse loginUser(UserLoginRequest request) {
        User user = userRepository
            .findByEmail(request.getEmail())
            .orElseThrow(() -> record_not_found.build(USER, EMAIL));

        if (!user.getIsActive() || !passwordService.matches(request.getPassword(), user.getPasswordHash())) {
            throw record_not_found.build(USER, EMAIL);
        }

        return UserLoginResponse.builder()
            .token(jwtService.generateToken(user))
            .role(user.getRole())
            .profileComplete(user.getProfileComplete())
            .build();
    }
}
