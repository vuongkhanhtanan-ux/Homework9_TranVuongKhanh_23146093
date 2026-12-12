package vn.iotstar.springboot1_8.dto;


import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserDTO {
    private Long id;
    @Email @NotBlank
    private String email;
    @NotBlank
    private String fullName;
    @NotNull
    private Long roleId;
    private String roleName;
    private boolean enabled;
    private long productCount;
    private LocalDateTime createdAt;
}
