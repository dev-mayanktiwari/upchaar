package tech.mayanktiwari.upchaar.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tech.mayanktiwari.upchaar.dto.auth.UserRegisterRequest;
import tech.mayanktiwari.upchaar.dto.auth.UserRegisterResponse;
import tech.mayanktiwari.upchaar.entity.User;

@Mapper(componentModel = "spring", uses = {}, imports = {tech.mayanktiwari.upchaar.common.constants.Role.class})
public interface UserMapper {

    @Mapping(target = "passwordHash", ignore = true)
    @Mapping(target = "role", expression = "java(Role.fromString(userRegisterRequest.getRole()))")
    @Mapping(target = "hospitalAdmin", ignore = true)
    @Mapping(target = "doctor", ignore = true)
    @Mapping(target = "patient", ignore = true)
    User toRegisterEntity(UserRegisterRequest userRegisterRequest);

    @Mapping(target = "userId", source = "id")
    UserRegisterResponse toRegisterResponse(User user);
}
