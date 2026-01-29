package com.usuario.usuarioservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserRequest {
    private String name;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min = 8,max=12, message = "La contraseña debe tener al menos 8 caracteres")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=(?:[^0-9]*[0-9]){0,2}[^0-9]*$).*$",
            message = "La contraseña debe tener al menos una mayúscula y como máximo dos números"
    )

    private String password;
    private PhonesDto phones;
}



