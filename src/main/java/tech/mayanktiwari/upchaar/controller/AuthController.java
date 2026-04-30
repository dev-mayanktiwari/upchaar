package tech.mayanktiwari.upchaar.controller;

import static tech.mayanktiwari.upchaar.common.response.ResponseBuilder.buildSuccessResponse;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.mayanktiwari.upchaar.common.response.GenericApiResponse;
import tech.mayanktiwari.upchaar.dto.auth.UserLoginRequest;
import tech.mayanktiwari.upchaar.dto.auth.UserLoginResponse;
import tech.mayanktiwari.upchaar.dto.auth.UserRegisterRequest;
import tech.mayanktiwari.upchaar.dto.auth.UserRegisterResponse;
import tech.mayanktiwari.upchaar.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<GenericApiResponse<UserRegisterResponse>> createUser(
        @RequestBody @Valid UserRegisterRequest userRegisterRequest
    ) {
        return buildSuccessResponse("user created successfully", authService.createUser(userRegisterRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<GenericApiResponse<UserLoginResponse>> login(
        @RequestBody @Valid UserLoginRequest userLoginRequest
    ) {
        return buildSuccessResponse("log in successful", authService.loginUser(userLoginRequest));
    }
}
