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
 * The OAuth2ClientSecretRotationPolicy is a POJO class extends AviRestResource that used for creating
 * OAuth2ClientSecretRotationPolicy.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OAuth2ClientSecretRotationPolicy  {
    @JsonProperty("last_updated_at")
    private Integer lastUpdatedAt;

    @JsonProperty("last_updated_by")
    private String lastUpdatedBy;

    @JsonProperty("rotation_interval_days")
    private Integer rotationIntervalDays = 90;



    /**
     * This is the getter method this will return the attribute value.
     * Time of the last policy change, in seconds since epoch.
     * Field introduced in 32.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return lastUpdatedAt
     */
    public Integer getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    /**
     * This is the setter method to the attribute.
     * Time of the last policy change, in seconds since epoch.
     * Field introduced in 32.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param lastUpdatedAt set the lastUpdatedAt.
     */
    public void setLastUpdatedAt(Integer  lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }

    /**
     * This is the getter method this will return the attribute value.
     * User who last changed the policy.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return lastUpdatedBy
     */
    public String getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    /**
     * This is the setter method to the attribute.
     * User who last changed the policy.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param lastUpdatedBy set the lastUpdatedBy.
     */
    public void setLastUpdatedBy(String  lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Days between client secret rotations.
     * Allowed values are 1-365.
     * Field introduced in 32.2.1.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 90.
     * @return rotationIntervalDays
     */
    public Integer getRotationIntervalDays() {
        return rotationIntervalDays;
    }

    /**
     * This is the setter method to the attribute.
     * Days between client secret rotations.
     * Allowed values are 1-365.
     * Field introduced in 32.2.1.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 90.
     * @param rotationIntervalDays set the rotationIntervalDays.
     */
    public void setRotationIntervalDays(Integer  rotationIntervalDays) {
        this.rotationIntervalDays = rotationIntervalDays;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      OAuth2ClientSecretRotationPolicy objOAuth2ClientSecretRotationPolicy = (OAuth2ClientSecretRotationPolicy) o;
      return   Objects.equals(this.rotationIntervalDays, objOAuth2ClientSecretRotationPolicy.rotationIntervalDays)&&
  Objects.equals(this.lastUpdatedAt, objOAuth2ClientSecretRotationPolicy.lastUpdatedAt)&&
  Objects.equals(this.lastUpdatedBy, objOAuth2ClientSecretRotationPolicy.lastUpdatedBy);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class OAuth2ClientSecretRotationPolicy {\n");
                  sb.append("    lastUpdatedAt: ").append(toIndentedString(lastUpdatedAt)).append("\n");
                        sb.append("    lastUpdatedBy: ").append(toIndentedString(lastUpdatedBy)).append("\n");
                        sb.append("    rotationIntervalDays: ").append(toIndentedString(rotationIntervalDays)).append("\n");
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
