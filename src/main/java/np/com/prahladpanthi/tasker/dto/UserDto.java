package np.com.prahladpanthi.tasker.dto;

import lombok.Data;

@Data
public class UserDto extends BaseDto {

    private String username;

    private String email;

    private Long roleEntityId;
}
