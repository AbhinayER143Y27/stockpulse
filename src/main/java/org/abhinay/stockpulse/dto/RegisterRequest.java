package org.abhinay.stockpulse.dto;

import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(@NotBlank String user, @NotBlank String password) {

}
