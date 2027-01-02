package com.attendo.attendancanceManagement.dto.update;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdatePassword {
  @NotNull
    Long id;
    @NotBlank(message = "Password cannot be blank")
    String oldPass;
    @NotBlank(message = "Password cannot be blank")
    String newPass;

}
