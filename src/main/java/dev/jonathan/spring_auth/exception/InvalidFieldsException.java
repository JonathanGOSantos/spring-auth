package dev.jonathan.spring_auth.exception;

import java.util.List;

import dev.jonathan.spring_auth.util.InvalidField;

public class InvalidFieldsException extends RuntimeException {
  private final List<InvalidField> invalidsFields;
  
  public InvalidFieldsException(List<InvalidField> invalidsFields) {
    super("Campos inválidos foram encontrados: " + invalidsFields.toString());
    this.invalidsFields = invalidsFields;
  }

  public List<InvalidField> getInvalidsFields() {
    return invalidsFields;
  }
}
