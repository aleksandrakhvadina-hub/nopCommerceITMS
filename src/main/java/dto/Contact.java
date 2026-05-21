package dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Contact {
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String jobTitle;
    private String department;
    private String leadSource;
    private String street;
    private String description;
}
