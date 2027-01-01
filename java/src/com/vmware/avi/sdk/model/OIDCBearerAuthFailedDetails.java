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
 * The OIDCBearerAuthFailedDetails is a POJO class extends AviRestResource that used for creating
 * OIDCBearerAuthFailedDetails.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OIDCBearerAuthFailedDetails  {
    @JsonProperty("auth_profile")
    private String authProfile;

    @JsonProperty("count")
    private Integer count;

    @JsonProperty("reasons")
    private String reasons;



    /**
     * This is the getter method this will return the attribute value.
     * Name of the oidc auth profile the tokens were issued for.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return authProfile
     */
    public String getAuthProfile() {
        return authProfile;
    }

    /**
     * This is the setter method to the attribute.
     * Name of the oidc auth profile the tokens were issued for.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param authProfile set the authProfile.
     */
    public void setAuthProfile(String  authProfile) {
        this.authProfile = authProfile;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Rejected bearer tokens this event reports  the one that raised it and those held back since the previous event.
     * At most one event is raised per 5 minutes.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return count
     */
    public Integer getCount() {
        return count;
    }

    /**
     * This is the setter method to the attribute.
     * Rejected bearer tokens this event reports  the one that raised it and those held back since the previous event.
     * At most one event is raised per 5 minutes.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param count set the count.
     */
    public void setCount(Integer  count) {
        this.count = count;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Reason codes with their counts, such as token_expired  3, audience_mismatch  1.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return reasons
     */
    public String getReasons() {
        return reasons;
    }

    /**
     * This is the setter method to the attribute.
     * Reason codes with their counts, such as token_expired  3, audience_mismatch  1.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param reasons set the reasons.
     */
    public void setReasons(String  reasons) {
        this.reasons = reasons;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      OIDCBearerAuthFailedDetails objOIDCBearerAuthFailedDetails = (OIDCBearerAuthFailedDetails) o;
      return   Objects.equals(this.authProfile, objOIDCBearerAuthFailedDetails.authProfile)&&
  Objects.equals(this.count, objOIDCBearerAuthFailedDetails.count)&&
  Objects.equals(this.reasons, objOIDCBearerAuthFailedDetails.reasons);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class OIDCBearerAuthFailedDetails {\n");
                  sb.append("    authProfile: ").append(toIndentedString(authProfile)).append("\n");
                        sb.append("    count: ").append(toIndentedString(count)).append("\n");
                        sb.append("    reasons: ").append(toIndentedString(reasons)).append("\n");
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
