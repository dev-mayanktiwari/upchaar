package tech.mayanktiwari.upchaar.controller;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.mayanktiwari.upchaar.common.response.GenericApiResponse;
import tech.mayanktiwari.upchaar.dto.auth.UserRegisterRequest;
import tech.mayanktiwari.upchaar.dto.auth.UserRegisterResponse;
import tech.mayanktiwari.upchaar.service.UserService;

import static tech.mayanktiwari.upchaar.common.response.ResponseBuilder.buildSuccessResponse;

@RestController
@RequestMapping("/api/v1/user")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<GenericApiResponse<UserRegisterResponse>> createUser(@RequestBody @Valid UserRegisterRequest userRegisterRequest) {
        return buildSuccessResponse("user created successfully", userService.createUser(userRegisterRequest));
    }
}
