package dev.jonathan.spring_auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(
    @NotBlank(message = "O email é obrigatório") @Email(message = "O email deve ser válido") String email,
    @NotBlank(message = "A senha é obrigatória") @Size(min = 8, message = "A senha deve ter no mínimo 8 caracteres") String password,
    @NotBlank(message = "O ID do dispositivo é obrigatório") String deviceId
) {

}
