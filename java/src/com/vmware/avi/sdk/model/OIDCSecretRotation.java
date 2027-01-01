/*
 * Copyright 2021 VMware, Inc.
 * SPDX-License-Identifier: Apache License 2.0
 */

package com.vmware.avi.sdk.model;

import java.util.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * The OIDCSecretRotation is a POJO class extends AviRestResource that used for creating
 * OIDCSecretRotation.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OIDCSecretRotation  {
    @JsonProperty("max_secret_age_days")
    private Integer maxSecretAgeDays = 0;

    @JsonProperty("rotate_before_expiry_days")
    private Integer rotateBeforeExpiryDays = 7;



    /**
     * This is the getter method this will return the attribute value.
     * Also rotate when the client secret is older than this many days, or its age is unknown.
     * 0 = rotate by expiry only.
     * Allowed values are 0-730.
     * Special values are 0 - expiry only.
     * Field introduced in 32.1.6.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 0.
     * @return maxSecretAgeDays
     */
    public Integer getMaxSecretAgeDays() {
        return maxSecretAgeDays;
    }

    /**
     * This is the setter method to the attribute.
     * Also rotate when the client secret is older than this many days, or its age is unknown.
     * 0 = rotate by expiry only.
     * Allowed values are 0-730.
     * Special values are 0 - expiry only.
     * Field introduced in 32.1.6.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 0.
     * @param maxSecretAgeDays set the maxSecretAgeDays.
     */
    public void setMaxSecretAgeDays(Integer  maxSecretAgeDays) {
        this.maxSecretAgeDays = maxSecretAgeDays;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Rotate when the client secret expires within this many days.
     * Allowed values are 1-60.
     * Field introduced in 32.1.6.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 7.
     * @return rotateBeforeExpiryDays
     */
    public Integer getRotateBeforeExpiryDays() {
        return rotateBeforeExpiryDays;
    }

    /**
     * This is the setter method to the attribute.
     * Rotate when the client secret expires within this many days.
     * Allowed values are 1-60.
     * Field introduced in 32.1.6.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 7.
     * @param rotateBeforeExpiryDays set the rotateBeforeExpiryDays.
     */
    public void setRotateBeforeExpiryDays(Integer  rotateBeforeExpiryDays) {
        this.rotateBeforeExpiryDays = rotateBeforeExpiryDays;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      OIDCSecretRotation objOIDCSecretRotation = (OIDCSecretRotation) o;
      return   Objects.equals(this.rotateBeforeExpiryDays, objOIDCSecretRotation.rotateBeforeExpiryDays)&&
  Objects.equals(this.maxSecretAgeDays, objOIDCSecretRotation.maxSecretAgeDays);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class OIDCSecretRotation {\n");
                  sb.append("    maxSecretAgeDays: ").append(toIndentedString(maxSecretAgeDays)).append("\n");
                        sb.append("    rotateBeforeExpiryDays: ").append(toIndentedString(rotateBeforeExpiryDays)).append("\n");
                  sb.append("}");
      return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(java.lang.Object o) {
      if (o == null) {
          return "null";
      }
      return o.toString().replace("\n", "\n    ");
    }
}
