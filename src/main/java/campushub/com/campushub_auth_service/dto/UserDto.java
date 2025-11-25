package campushub.com.campushub_auth_service.dto;

import lombok.Data;

@Data
public class UserDto {

    private Long id;
    private String email;
    private String password; // hash
    private String role;
    private String status;
}
