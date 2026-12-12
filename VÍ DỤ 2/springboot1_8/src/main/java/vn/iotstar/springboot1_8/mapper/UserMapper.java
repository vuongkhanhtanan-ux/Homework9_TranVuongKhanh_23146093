package vn.iotstar.springboot1_8.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import vn.iotstar.springboot1_8.dto.UserDTO;
import vn.iotstar.springboot1_8.entity.User;


@Mapper(componentModel = "spring")
public interface UserMapper{
    @Mapping(target = "roleName", source = "role.name")
    UserDTO toDTO(User user);
}
