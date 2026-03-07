package tech.mayanktiwari.upchaar.dto.auth;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegisterResponse {

    private String email;
    private String userId;
    private String role;

}
