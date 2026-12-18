package com.experto.seguridad.dto.seguridad;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RecuperarPasswordDto(
        @NotBlank(message = "El usuario o identificación es obligatorio")
        @Size(min = 4, max = 50, message = "El usuario debe tener entre 4 y 50 caracteres")
        String username,

        @NotBlank(message = "El correo electrónico es obligatorio")
        @Email(message = "Formato de correo inválido")
        @Size(max = 50, message = "Máximo 50 caracteres")
        String email
) {
    public static RecuperarPasswordDto vacio() {
        return new RecuperarPasswordDto(null, null);
    }
}
