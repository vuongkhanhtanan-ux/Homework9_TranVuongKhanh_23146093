package vn.iotstar.springboot1_8.service;

import vn.iotstar.springboot1_8.dto.UserDTO;

public interface UserService {
    UserDTO findById(Long id);
}