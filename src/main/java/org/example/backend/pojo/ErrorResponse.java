package org.example.backend.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ErrorResponse {
    @JsonProperty("status")
    private int status;

    @JsonProperty("error")
    private String error;
}
