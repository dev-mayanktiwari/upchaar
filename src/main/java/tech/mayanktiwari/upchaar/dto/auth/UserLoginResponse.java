package tech.mayanktiwari.upchaar.dto.auth;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import tech.mayanktiwari.upchaar.common.constants.Role;

@Getter
@Setter
@Builder
public class UserLoginResponse {

    private String token;
    private Role role;
    private Boolean profileComplete;

}
