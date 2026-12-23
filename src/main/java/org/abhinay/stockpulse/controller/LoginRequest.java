package org.abhinay.stockpulse.controller;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest (@NotBlank String user,@NotBlank String password){
}
