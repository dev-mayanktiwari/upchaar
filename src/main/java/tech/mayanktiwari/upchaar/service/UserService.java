package tech.mayanktiwari.upchaar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tech.mayanktiwari.upchaar.dto.auth.UserRegisterRequest;
import tech.mayanktiwari.upchaar.dto.auth.UserRegisterResponse;
import tech.mayanktiwari.upchaar.entity.User;
import tech.mayanktiwari.upchaar.mapper.UserMapper;
import tech.mayanktiwari.upchaar.repository.UserRepository;
import tech.mayanktiwari.upchaar.utils.PasswordService;

import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.USER;
import static tech.mayanktiwari.upchaar.common.exception.Error.record_already_exist;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordService passwordService;

    @Autowired
    UserMapper userMapper;

    public UserRegisterResponse createUser(UserRegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw record_already_exist.build(USER, request.getEmail());
        }

        User user = userMapper.toRegisterEntity(request);
        user.setPasswordHash(passwordService.encode(request.getPassword()));

        return userMapper.toRegisterResponse(userRepository.save(user));
    }
}
