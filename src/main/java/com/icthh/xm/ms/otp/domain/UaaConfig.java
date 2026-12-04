package com.icthh.xm.ms.otp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.ToString;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class UaaConfig {
    private String systemAuthUrl;
    private String systemUsername;
    @ToString.Exclude
    private String systemPassword;
    @ToString.Exclude
    private String systemClientToken;
}
