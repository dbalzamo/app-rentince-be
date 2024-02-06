package app.rentice.dto;

import app.rentice.model.Role;
import lombok.Data;


import java.util.HashSet;
import java.util.Set;

@Data
public class UserDto
{
    private Long id;

    private String username;

    private String password;

    private String email;

    private Set<Role> role = new HashSet<Role>();

}
