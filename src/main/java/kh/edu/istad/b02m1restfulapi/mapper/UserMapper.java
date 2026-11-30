package kh.edu.istad.b02m1restfulapi.mapper;

import kh.edu.istad.b02m1restfulapi.dto.UserCreateRequest;
import kh.edu.istad.b02m1restfulapi.dto.UserResponse;
import kh.edu.istad.b02m1restfulapi.dto.UserUpDateRequest;
import kh.edu.istad.b02m1restfulapi.model.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {
    // write mapping logic
    // Source Type = User entity as parameter
    // Target Type = User Response dto as return type
    UserResponse mapUserToUserResponse(User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

//    User mapUserUpdateRequestToUser(UserUpDateRequest userUpDateRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void mapUserUpdateRequestToUser(
            UserUpDateRequest userUpDateRequest,
            @MappingTarget User user
    );
}
