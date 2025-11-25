package org.example.backend.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class PostcodeResponse {

    @JsonProperty("status")
    private int status;

    @JsonProperty("result")
    private PostcodeResult result;
}
