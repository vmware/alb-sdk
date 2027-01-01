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
 * The VCenterCredentials is a POJO class extends AviRestResource that used for creating
 * VCenterCredentials.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class VCenterCredentials  {
    @JsonProperty("last_login_at")
    private Integer lastLoginAt;

    @JsonProperty("last_login_successful")
    private Boolean lastLoginSuccessful;

    @JsonProperty("password")
    private String password;

    @JsonProperty("status_reason")
    private String statusReason;

    @JsonProperty("username")
    private String username;



    /**
     * This is the getter method this will return the attribute value.
     * Time of the last password login to the vcenter, in milliseconds since epoch.
     * Field introduced in 32.2.1.
     * Unit is milliseconds.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * @return lastLoginAt
     */
    public Integer getLastLoginAt() {
        return lastLoginAt;
    }

    /**
     * This is the setter method to the attribute.
     * Time of the last password login to the vcenter, in milliseconds since epoch.
     * Field introduced in 32.2.1.
     * Unit is milliseconds.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * @param lastLoginAt set the lastLoginAt.
     */
    public void setLastLoginAt(Integer  lastLoginAt) {
        this.lastLoginAt = lastLoginAt;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Whether the last password login to the vcenter succeeded.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * @return lastLoginSuccessful
     */
    public Boolean getLastLoginSuccessful() {
        return lastLoginSuccessful;
    }

    /**
     * This is the setter method to the attribute.
     * Whether the last password login to the vcenter succeeded.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * @param lastLoginSuccessful set the lastLoginSuccessful.
     */
    public void setLastLoginSuccessful(Boolean  lastLoginSuccessful) {
        this.lastLoginSuccessful = lastLoginSuccessful;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Password to talk to vcenter server.
     * Field introduced in 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * This is the setter method to the attribute.
     * Password to talk to vcenter server.
     * Field introduced in 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param password set the password.
     */
    public void setPassword(String  password) {
        this.password = password;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Reason the last password login to the vcenter failed.
     * Enum options - FAILURE_REASON_INVALID_CREDENTIALS, FAILURE_REASON_ENDPOINT_UNREACHABLE, FAILURE_REASON_CERTIFICATE_MISMATCH,
     * FAILURE_REASON_ACCOUNT_INACTIVE, FAILURE_REASON_UNKNOWN.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * @return statusReason
     */
    public String getStatusReason() {
        return statusReason;
    }

    /**
     * This is the setter method to the attribute.
     * Reason the last password login to the vcenter failed.
     * Enum options - FAILURE_REASON_INVALID_CREDENTIALS, FAILURE_REASON_ENDPOINT_UNREACHABLE, FAILURE_REASON_CERTIFICATE_MISMATCH,
     * FAILURE_REASON_ACCOUNT_INACTIVE, FAILURE_REASON_UNKNOWN.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * @param statusReason set the statusReason.
     */
    public void setStatusReason(String  statusReason) {
        this.statusReason = statusReason;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Username to talk to vcenter server.
     * Field introduced in 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * This is the setter method to the attribute.
     * Username to talk to vcenter server.
     * Field introduced in 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param username set the username.
     */
    public void setUsername(String  username) {
        this.username = username;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      VCenterCredentials objVCenterCredentials = (VCenterCredentials) o;
      return   Objects.equals(this.username, objVCenterCredentials.username)&&
  Objects.equals(this.password, objVCenterCredentials.password)&&
  Objects.equals(this.lastLoginSuccessful, objVCenterCredentials.lastLoginSuccessful)&&
  Objects.equals(this.lastLoginAt, objVCenterCredentials.lastLoginAt)&&
  Objects.equals(this.statusReason, objVCenterCredentials.statusReason);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class VCenterCredentials {\n");
                  sb.append("    lastLoginAt: ").append(toIndentedString(lastLoginAt)).append("\n");
                        sb.append("    lastLoginSuccessful: ").append(toIndentedString(lastLoginSuccessful)).append("\n");
                        sb.append("    password: ").append(toIndentedString(password)).append("\n");
                        sb.append("    statusReason: ").append(toIndentedString(statusReason)).append("\n");
                        sb.append("    username: ").append(toIndentedString(username)).append("\n");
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
