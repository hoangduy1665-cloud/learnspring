package com.devteria.identity_service.dto.request; // We will discuss this package below

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonInclude(JsonInclude.Include.NON_NULL) // Hides null fields in the JSON response
public class ApiResponse<T> {
    @Builder.Default
    int code = 1000; // Default success code
    String message;
    T result;
}