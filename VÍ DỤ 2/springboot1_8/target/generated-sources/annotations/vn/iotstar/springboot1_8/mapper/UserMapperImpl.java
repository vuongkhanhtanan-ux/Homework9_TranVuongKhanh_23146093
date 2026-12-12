package vn.iotstar.springboot1_8.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import vn.iotstar.springboot1_8.dto.UserDTO;
import vn.iotstar.springboot1_8.entity.Role;
import vn.iotstar.springboot1_8.entity.User;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-12T22:04:49+0700",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.47.100.v20261201-0841, environment: Java 25.0.5.1 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDTO toDTO(User user) {
        if ( user == null ) {
            return null;
        }

        UserDTO.UserDTOBuilder userDTO = UserDTO.builder();

        userDTO.roleName( userRoleName( user ) );
        userDTO.email( user.getEmail() );
        userDTO.enabled( user.isEnabled() );
        userDTO.fullName( user.getFullName() );
        userDTO.id( user.getId() );
        userDTO.images( user.getImages() );
        userDTO.username( user.getUsername() );

        return userDTO.build();
    }

    private String userRoleName(User user) {
        Role role = user.getRole();
        if ( role == null ) {
            return null;
        }
        return role.getName();
    }
}
