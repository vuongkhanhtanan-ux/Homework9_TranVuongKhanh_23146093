package vn.iotstar.springboot1_8.service.Impl;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vn.iotstar.springboot1_8.dto.UserDTO;
import vn.iotstar.springboot1_8.entity.User;
import vn.iotstar.springboot1_8.mapper.UserMapper;
import vn.iotstar.springboot1_8.repository.UserRepository;
import vn.iotstar.springboot1_8.service.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDTO findById(Long id) {
        User user = userRepository.findById(id).orElseThrow();
        return userMapper.toDTO(user);
    }
}
