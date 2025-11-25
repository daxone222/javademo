package org.example.backend.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CodeCodes {
    @JsonProperty("admin_district")
    private String adminDistrict;

    @JsonProperty("admin_county")
    private String adminCounty;

    @JsonProperty("admin_ward")
    private String adminWard;

    @JsonProperty("parish")
    private String parish;

    @JsonProperty("parliamentary_constituency")
    private String parliamentaryConstituency;

    @JsonProperty("parliamentary_constituency_2024")
    private String parliamentaryConstituency2024;

    @JsonProperty("ccg")
    private String ccg;

    @JsonProperty("ccg_id")
    private String ccgId;

    @JsonProperty("ced")
    private String ced;

    @JsonProperty("nuts")
    private String nuts;

    @JsonProperty("lsoa")
    private String lsoa;

    @JsonProperty("msoa")
    private String msoa;

    @JsonProperty("lau2")
    private String lau2;

    @JsonProperty("pfa")
    private String pfa;
}
