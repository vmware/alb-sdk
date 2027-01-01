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
 * The OAuth2ClientSecretDetails is a POJO class extends AviRestResource that used for creating
 * OAuth2ClientSecretDetails.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OAuth2ClientSecretDetails  {
    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("failure_reason")
    private String failureReason;

    @JsonProperty("issuer_url")
    private String issuerUrl;

    @JsonProperty("name")
    private String name;

    @JsonProperty("operation")
    private String operation;



    /**
     * This is the getter method this will return the attribute value.
     * Client id of avi's client at the authorization server.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return clientId
     */
    public String getClientId() {
        return clientId;
    }

    /**
     * This is the setter method to the attribute.
     * Client id of avi's client at the authorization server.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param clientId set the clientId.
     */
    public void setClientId(String  clientId) {
        this.clientId = clientId;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Reason code of a failed rotation.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return failureReason
     */
    public String getFailureReason() {
        return failureReason;
    }

    /**
     * This is the setter method to the attribute.
     * Reason code of a failed rotation.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param failureReason set the failureReason.
     */
    public void setFailureReason(String  failureReason) {
        this.failureReason = failureReason;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Issuer url of the authorization server.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return issuerUrl
     */
    public String getIssuerUrl() {
        return issuerUrl;
    }

    /**
     * This is the setter method to the attribute.
     * Issuer url of the authorization server.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param issuerUrl set the issuerUrl.
     */
    public void setIssuerUrl(String  issuerUrl) {
        this.issuerUrl = issuerUrl;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Name of the oauth2clientcredentials.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * This is the setter method to the attribute.
     * Name of the oauth2clientcredentials.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param name set the name.
     */
    public void setName(String  name) {
        this.name = name;
    }

    /**
     * This is the getter method this will return the attribute value.
     * How the secret was replaced  rotation or reset.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return operation
     */
    public String getOperation() {
        return operation;
    }

    /**
     * This is the setter method to the attribute.
     * How the secret was replaced  rotation or reset.
     * Field introduced in 32.2.1.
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
      OAuth2ClientSecretDetails objOAuth2ClientSecretDetails = (OAuth2ClientSecretDetails) o;
      return   Objects.equals(this.name, objOAuth2ClientSecretDetails.name)&&
  Objects.equals(this.clientId, objOAuth2ClientSecretDetails.clientId)&&
  Objects.equals(this.issuerUrl, objOAuth2ClientSecretDetails.issuerUrl)&&
  Objects.equals(this.failureReason, objOAuth2ClientSecretDetails.failureReason)&&
  Objects.equals(this.operation, objOAuth2ClientSecretDetails.operation);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class OAuth2ClientSecretDetails {\n");
                  sb.append("    clientId: ").append(toIndentedString(clientId)).append("\n");
                        sb.append("    failureReason: ").append(toIndentedString(failureReason)).append("\n");
                        sb.append("    issuerUrl: ").append(toIndentedString(issuerUrl)).append("\n");
                        sb.append("    name: ").append(toIndentedString(name)).append("\n");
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
