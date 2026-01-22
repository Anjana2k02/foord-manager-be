package com.foodmanager.exception;

import java.time.Instant;
import java.util.List;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class ApiError {
  Instant timestamp;
  int status;
  String error;
  String message;
  String path;
  List<FieldValidationError> fieldErrors;

  @Value
  @Builder
  public static class FieldValidationError {
    String field;
    String message;
  }
}
