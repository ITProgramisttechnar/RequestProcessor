package com.example.request_processor.request;

import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class NotificationRequest {

    @NotBlank
    @Pattern(regexp = "SMS|EMAIL|PUSH|TG_MESSAGE")
    private String type;

    @NotBlank
    private String message;
}
