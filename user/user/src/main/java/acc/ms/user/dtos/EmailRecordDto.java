package acc.ms.user.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record EmailRecordDto(@NotBlank String userId,
                             @NotBlank @Email String emailTo,
                             @NotBlank @Email String emailFrom,
                             @NotBlank String subject,
                             @NotBlank String text) {
}
