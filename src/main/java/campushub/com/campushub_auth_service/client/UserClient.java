package campushub.com.campushub_auth_service.client;

import campushub.com.campushub_auth_service.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "campushub-user-service")
public interface UserClient {

    @GetMapping("/users/email/{email}")
    UserDto getUserByEmail(@PathVariable String email);
}
