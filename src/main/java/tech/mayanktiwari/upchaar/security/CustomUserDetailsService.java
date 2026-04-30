package tech.mayanktiwari.upchaar.security;

import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.EMAIL;
import static tech.mayanktiwari.upchaar.common.constants.GeneralConstants.USER;
import static tech.mayanktiwari.upchaar.common.exception.Error.record_not_found;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import tech.mayanktiwari.upchaar.entity.User;
import tech.mayanktiwari.upchaar.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

  private UserRepository userRepository;

  @Override
  public UserDetails loadUserByUsername(String email) {
    User user = userRepository
      .findByEmail(email)
      .orElseThrow(() -> record_not_found.build(USER, EMAIL));

    return new UserPrincipal(
      user.getId(),
      user.getEmail(),
      user.getPasswordHash(),
      user.getRole()
    );
  }
}
