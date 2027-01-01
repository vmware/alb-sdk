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
 * The OIDCClientAuthRejectedDetails is a POJO class extends AviRestResource that used for creating
 * OIDCClientAuthRejectedDetails.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OIDCClientAuthRejectedDetails  {
    @JsonProperty("auth_method")
    private String authMethod;

    @JsonProperty("auth_profile")
    private String authProfile;

    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("operation")
    private String operation;



    /**
     * This is the getter method this will return the attribute value.
     * How avi authenticated to the idp  client secret or a signed key using private_key_jwt.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return authMethod
     */
    public String getAuthMethod() {
        return authMethod;
    }

    /**
     * This is the setter method to the attribute.
     * How avi authenticated to the idp  client secret or a signed key using private_key_jwt.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param authMethod set the authMethod.
     */
    public void setAuthMethod(String  authMethod) {
        this.authMethod = authMethod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Name of the oidc auth profile.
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
     * Name of the oidc auth profile.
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
     * Client id the idp rejected.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return clientId
     */
    public String getClientId() {
        return clientId;
    }

    /**
     * This is the setter method to the attribute.
     * Client id the idp rejected.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param clientId set the clientId.
     */
    public void setClientId(String  clientId) {
        this.clientId = clientId;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Idp call that was rejected  token, refresh or revoke.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return operation
     */
    public String getOperation() {
        return operation;
    }

    /**
     * This is the setter method to the attribute.
     * Idp call that was rejected  token, refresh or revoke.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param operation set the operation.
     */
    public void setOperation(String  operation) {
        this.operation = operation;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      OIDCClientAuthRejectedDetails objOIDCClientAuthRejectedDetails = (OIDCClientAuthRejectedDetails) o;
      return   Objects.equals(this.authProfile, objOIDCClientAuthRejectedDetails.authProfile)&&
  Objects.equals(this.clientId, objOIDCClientAuthRejectedDetails.clientId)&&
  Objects.equals(this.authMethod, objOIDCClientAuthRejectedDetails.authMethod)&&
  Objects.equals(this.operation, objOIDCClientAuthRejectedDetails.operation);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class OIDCClientAuthRejectedDetails {\n");
                  sb.append("    authMethod: ").append(toIndentedString(authMethod)).append("\n");
                        sb.append("    authProfile: ").append(toIndentedString(authProfile)).append("\n");
                        sb.append("    clientId: ").append(toIndentedString(clientId)).append("\n");
                        sb.append("    operation: ").append(toIndentedString(operation)).append("\n");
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
