package app.rentice.payload.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AssignPermissionRequest 
{
	@NotBlank
	private String role;
	@NotBlank
    private String username;
}