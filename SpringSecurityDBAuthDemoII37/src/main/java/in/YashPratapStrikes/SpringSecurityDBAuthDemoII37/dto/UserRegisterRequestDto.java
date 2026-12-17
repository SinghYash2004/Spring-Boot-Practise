package in.YashPratapStrikes.SpringSecurityDBAuthDemoII37.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserRegisterRequestDto {

    private String username;

    private String password;
}