package info.camelismylove.libraryProject.requests;

import info.camelismylove.libraryProject.enums.AccountStatus;
import info.camelismylove.libraryProject.models.Student;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class StudentCreateRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String email;

    @NotBlank
    private String phone;

    private String address;

    public Student toStudent() {
        return Student.builder()
                .name(name).email(email)
                .phone(phone).address(address)
                .accountStatus(AccountStatus.ACTIVE)
                .build();
    }
}
