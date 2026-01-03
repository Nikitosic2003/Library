package dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor

public class ReaderRequest {

    @NotBlank(message = "First name can not be null")
    @Size(max = 16, message = "First name can not be longer than 16 symbols")
    private String firstName;

    @NotBlank(message = "Last name can not be null")
    @Size(max = 22, message = "Last name can not be longer than 22 symbols")
    private String lastName;

    @NotBlank(message = "Email can not be null")
    @Email(message = "Email should be in the format 'user@example.com'")
    @Size(max = 30, message = "Email can not be longer than 30 symbols")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Phone can not be null")
    @Pattern(regexp = "^((8|\\+7)[\\- ]?)?(\\(?\\d{3}\\)?[\\- ]?)?[\\d\\- ]{7,10}$",
            message = ("Phone number should be in the format 'X-XXX-XXX-XX-XX'"))
    @Column(unique = true)
    private String phone;
}
