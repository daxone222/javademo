package org.example.backend.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class PostcodeResult {

    @JsonProperty("postcode")
    private String postcode;

    @JsonProperty("quality")
    private int quality;

    @JsonProperty("eastings")
    private int eastings;

    @JsonProperty("northings")
    private int northings;

    @JsonProperty("country")
    private String country;

    @JsonProperty("nhs_ha")
    private String nhsHa;

    @JsonProperty("longitude")
    private double longitude;

    @JsonProperty("latitude")
    private double latitude;

    @JsonProperty("european_electoral_region")
    private String europeanElectoralRegion;

    @JsonProperty("primary_care_trust")
    private String primaryCareTrust;

    @JsonProperty("region")
    private String region;

    @JsonProperty("lsoa")
    private String lsoa;

    @JsonProperty("msoa")
    private String msoa;

    @JsonProperty("incode")
    private String incode;

    @JsonProperty("outcode")
    private String outcode;

    @JsonProperty("parliamentary_constituency")
    private String parliamentaryConstituency;

    @JsonProperty("parliamentary_constituency_2024")
    private String parliamentaryConstituency2024;

    @JsonProperty("admin_district")
    private String adminDistrict;

    @JsonProperty("parish")
    private String parish;

    @JsonProperty("admin_county")
    private String adminCounty;

    @JsonProperty("date_of_introduction")
    private String dateOfIntroduction;

    @JsonProperty("admin_ward")
    private String adminWard;

    @JsonProperty("ced")
    private String ced;

    @JsonProperty("ccg")
    private String ccg;

    @JsonProperty("nuts")
    private String nuts;

    @JsonProperty("pfa")
    private String pfa;

    @JsonProperty("codes")
    private CodeCodes codes;
}
