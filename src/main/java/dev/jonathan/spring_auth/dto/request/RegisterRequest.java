package dev.jonathan.spring_auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank(message = "O nome é obrigatório") @Size(min = 3, max = 255, message = "O nome deve ter entre 3 e 255 caracteres") @Pattern(regexp = "^[A-ZÀ-Ÿa-zà-ÿ ]+$", message = "O nome não pode conter números ou caracteres especiais") String fullName,

    @NotBlank(message = "O email é obrigatório") @Email(message = "O email deve ser válido") String email,

    @NotBlank(message = "A senha é obrigatória")
    @Size(min = 8, message = "A senha deve ter no mínimo 8 caracteres")
    @Pattern(regexp = ".*[a-z].*", message = "A senha deve conter pelo menos uma letra minúscula")
    @Pattern(regexp = ".*[A-Z].*", message = "A senha deve conter pelo menos uma letra maiúscula")
    @Pattern(regexp = ".*\\d.*", message = "A senha deve conter pelo menos um número")
    @Pattern(regexp = ".*[\\W_].*", message = "A senha deve conter pelo menos um caractere especial")
    String password,

    @NotBlank(message = "A confirmação de senha é obrigatória") String confirmPassword) {
}