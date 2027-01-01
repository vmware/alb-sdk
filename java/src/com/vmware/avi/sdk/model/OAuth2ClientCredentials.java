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
 * The OAuth2ClientCredentials is a POJO class extends AviRestResource that used for creating
 * OAuth2ClientCredentials.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OAuth2ClientCredentials extends AviRestResource  {
    @JsonProperty("audience")
    private String audience;

    @JsonProperty("auth_method")
    private String authMethod;

    @JsonProperty("auth_server_layer")
    private String authServerLayer;

    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("client_name")
    private String clientName;

    @JsonProperty("client_secret")
    private String clientSecret;

    @JsonProperty("description")
    private String description;

    @JsonProperty("enable_secret_rotation")
    private Boolean enableSecretRotation;

    @JsonProperty("enabled_components")
    private List<OAuth2Component> enabledComponents;

    @JsonProperty("issuer_url")
    private String issuerUrl;

    @JsonProperty("name")
    private String name;

    @JsonProperty("registered_at")
    private Integer registeredAt;

    @JsonProperty("scopes")
    private List<String> scopes;

    @JsonProperty("secret_rotated_at")
    private Integer secretRotatedAt;

    @JsonProperty("tenant_ref")
    private String tenantRef;

    @JsonProperty("tls_config")
    private TlsConfig tlsConfig;

    @JsonProperty("token_endpoint")
    private String tokenEndpoint;

    @JsonProperty("type")
    private String type;

    @JsonProperty("url")
    private String url = "url";

    @JsonProperty("uuid")
    private String uuid;



    /**
     * This is the getter method this will return the attribute value.
     * Audience of the access token.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return audience
     */
    public String getAudience() {
        return audience;
    }

    /**
     * This is the setter method to the attribute.
     * Audience of the access token.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param audience set the audience.
     */
    public void setAudience(String  audience) {
        this.audience = audience;
    }

    /**
     * This is the getter method this will return the attribute value.
     * How the client secret is sent to the token endpoint.
     * Private key jwt is not supported.
     * Enum options - OIDC_CLIENT_AUTH_SECRET_BASIC, OIDC_CLIENT_AUTH_SECRET_POST, OIDC_CLIENT_AUTH_PRIVATE_KEY_JWT.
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
     * How the client secret is sent to the token endpoint.
     * Private key jwt is not supported.
     * Enum options - OIDC_CLIENT_AUTH_SECRET_BASIC, OIDC_CLIENT_AUTH_SECRET_POST, OIDC_CLIENT_AUTH_PRIVATE_KEY_JWT.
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
     * Layer of the authorization server, as returned at registration.
     * Set only for vcf registered clients.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return authServerLayer
     */
    public String getAuthServerLayer() {
        return authServerLayer;
    }

    /**
     * This is the setter method to the attribute.
     * Layer of the authorization server, as returned at registration.
     * Set only for vcf registered clients.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param authServerLayer set the authServerLayer.
     */
    public void setAuthServerLayer(String  authServerLayer) {
        this.authServerLayer = authServerLayer;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Client id at the authorization server.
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
     * Client id at the authorization server.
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
     * Client name in the registration token of a registered client.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return clientName
     */
    public String getClientName() {
        return clientName;
    }

    /**
     * This is the setter method to the attribute.
     * Client name in the registration token of a registered client.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param clientName set the clientName.
     */
    public void setClientName(String  clientName) {
        this.clientName = clientName;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Client secret.
     * Optional with mutual tls.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return clientSecret
     */
    public String getClientSecret() {
        return clientSecret;
    }

    /**
     * This is the setter method to the attribute.
     * Client secret.
     * Optional with mutual tls.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param clientSecret set the clientSecret.
     */
    public void setClientSecret(String  clientSecret) {
        this.clientSecret = clientSecret;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Description of the oauth2clientcredentials.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return description
     */
    public String getDescription() {
        return description;
    }

    /**
     * This is the setter method to the attribute.
     * Description of the oauth2clientcredentials.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param description set the description.
     */
    public void setDescription(String  description) {
        this.description = description;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Rotate client secret per the rotation policy.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return enableSecretRotation
     */
    public Boolean getEnableSecretRotation() {
        return enableSecretRotation;
    }

    /**
     * This is the setter method to the attribute.
     * Rotate client secret per the rotation policy.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param enableSecretRotation set the enableSecretRotation.
     */
    public void setEnableSecretRotation(Boolean  enableSecretRotation) {
        this.enableSecretRotation = enableSecretRotation;
    }
    /**
     * This is the getter method this will return the attribute value.
     * Components enabled for oauth 2.0 access with this client.
     * Field introduced in 32.1.6.
     * Maximum of 64 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return enabledComponents
     */
    public List<OAuth2Component> getEnabledComponents() {
        return enabledComponents;
    }

    /**
     * This is the setter method. this will set the enabledComponents
     * Components enabled for oauth 2.0 access with this client.
     * Field introduced in 32.1.6.
     * Maximum of 64 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return enabledComponents
     */
    public void setEnabledComponents(List<OAuth2Component>  enabledComponents) {
        this.enabledComponents = enabledComponents;
    }

    /**
     * This is the setter method this will set the enabledComponents
     * Components enabled for oauth 2.0 access with this client.
     * Field introduced in 32.1.6.
     * Maximum of 64 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return enabledComponents
     */
    public OAuth2ClientCredentials addEnabledComponentsItem(OAuth2Component enabledComponentsItem) {
      if (this.enabledComponents == null) {
        this.enabledComponents = new ArrayList<OAuth2Component>();
      }
      this.enabledComponents.add(enabledComponentsItem);
      return this;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Issuer url of the authorization server of a registered client.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return issuerUrl
     */
    public String getIssuerUrl() {
        return issuerUrl;
    }

    /**
     * This is the setter method to the attribute.
     * Issuer url of the authorization server of a registered client.
     * Field introduced in 32.1.6.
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
     * Field introduced in 32.1.6.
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
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param name set the name.
     */
    public void setName(String  name) {
        this.name = name;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Time a registered client was registered, in seconds since epoch.
     * Field introduced in 32.1.6.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return registeredAt
     */
    public Integer getRegisteredAt() {
        return registeredAt;
    }

    /**
     * This is the setter method to the attribute.
     * Time a registered client was registered, in seconds since epoch.
     * Field introduced in 32.1.6.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param registeredAt set the registeredAt.
     */
    public void setRegisteredAt(Integer  registeredAt) {
        this.registeredAt = registeredAt;
    }
    /**
     * This is the getter method this will return the attribute value.
     * Scopes requested for the access token.
     * Field introduced in 32.1.6.
     * Maximum of 16 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return scopes
     */
    public List<String> getScopes() {
        return scopes;
    }

    /**
     * This is the setter method. this will set the scopes
     * Scopes requested for the access token.
     * Field introduced in 32.1.6.
     * Maximum of 16 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return scopes
     */
    public void setScopes(List<String>  scopes) {
        this.scopes = scopes;
    }

    /**
     * This is the setter method this will set the scopes
     * Scopes requested for the access token.
     * Field introduced in 32.1.6.
     * Maximum of 16 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return scopes
     */
    public OAuth2ClientCredentials addScopesItem(String scopesItem) {
      if (this.scopes == null) {
        this.scopes = new ArrayList<String>();
      }
      this.scopes.add(scopesItem);
      return this;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Time the secret of a registered client was last set, rotated or reset, in seconds since epoch.
     * Field introduced in 32.1.6.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return secretRotatedAt
     */
    public Integer getSecretRotatedAt() {
        return secretRotatedAt;
    }

    /**
     * This is the setter method to the attribute.
     * Time the secret of a registered client was last set, rotated or reset, in seconds since epoch.
     * Field introduced in 32.1.6.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param secretRotatedAt set the secretRotatedAt.
     */
    public void setSecretRotatedAt(Integer  secretRotatedAt) {
        this.secretRotatedAt = secretRotatedAt;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Tenant of the oauth2clientcredentials.
     * It is a reference to an object of type tenant.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return tenantRef
     */
    public String getTenantRef() {
        return tenantRef;
    }

    /**
     * This is the setter method to the attribute.
     * Tenant of the oauth2clientcredentials.
     * It is a reference to an object of type tenant.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param tenantRef set the tenantRef.
     */
    public void setTenantRef(String  tenantRef) {
        this.tenantRef = tenantRef;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Tls settings for the token endpoint, including the mutual tls client certificate.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return tlsConfig
     */
    public TlsConfig getTlsConfig() {
        return tlsConfig;
    }

    /**
     * This is the setter method to the attribute.
     * Tls settings for the token endpoint, including the mutual tls client certificate.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param tlsConfig set the tlsConfig.
     */
    public void setTlsConfig(TlsConfig tlsConfig) {
        this.tlsConfig = tlsConfig;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Https url of the oauth 2.0 token endpoint.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return tokenEndpoint
     */
    public String getTokenEndpoint() {
        return tokenEndpoint;
    }

    /**
     * This is the setter method to the attribute.
     * Https url of the oauth 2.0 token endpoint.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param tokenEndpoint set the tokenEndpoint.
     */
    public void setTokenEndpoint(String  tokenEndpoint) {
        this.tokenEndpoint = tokenEndpoint;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Type of the client.
     * Cannot be changed.
     * Enum options - OAUTH2_CLIENT_CREDENTIALS_TYPE_EAAS, OAUTH2_CLIENT_CREDENTIALS_TYPE_VCF_REGISTERED.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return type
     */
    public String getType() {
        return type;
    }

    /**
     * This is the setter method to the attribute.
     * Type of the client.
     * Cannot be changed.
     * Enum options - OAUTH2_CLIENT_CREDENTIALS_TYPE_EAAS, OAUTH2_CLIENT_CREDENTIALS_TYPE_VCF_REGISTERED.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param type set the type.
     */
    public void setType(String  type) {
        this.type = type;
    }
    /**
     * This is the getter method this will return the attribute value.
     * Avi controller URL of the object.
     * @return url
     */
    public String getUrl() {
        return url;
    }

   /**
    * This is the setter method. this will set the url
    * Avi controller URL of the object.
    * @return url
    */
   public void setUrl(String  url) {
     this.url = url;
   }

    /**
     * This is the getter method this will return the attribute value.
     * Uuid of the oauth2clientcredentials.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return uuid
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * This is the setter method to the attribute.
     * Uuid of the oauth2clientcredentials.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param uuid set the uuid.
     */
    public void setUuid(String  uuid) {
        this.uuid = uuid;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      OAuth2ClientCredentials objOAuth2ClientCredentials = (OAuth2ClientCredentials) o;
      return   Objects.equals(this.uuid, objOAuth2ClientCredentials.uuid)&&
  Objects.equals(this.name, objOAuth2ClientCredentials.name)&&
  Objects.equals(this.description, objOAuth2ClientCredentials.description)&&
  Objects.equals(this.type, objOAuth2ClientCredentials.type)&&
  Objects.equals(this.clientId, objOAuth2ClientCredentials.clientId)&&
  Objects.equals(this.clientSecret, objOAuth2ClientCredentials.clientSecret)&&
  Objects.equals(this.tokenEndpoint, objOAuth2ClientCredentials.tokenEndpoint)&&
  Objects.equals(this.scopes, objOAuth2ClientCredentials.scopes)&&
  Objects.equals(this.audience, objOAuth2ClientCredentials.audience)&&
  Objects.equals(this.tlsConfig, objOAuth2ClientCredentials.tlsConfig)&&
  Objects.equals(this.authMethod, objOAuth2ClientCredentials.authMethod)&&
  Objects.equals(this.issuerUrl, objOAuth2ClientCredentials.issuerUrl)&&
  Objects.equals(this.clientName, objOAuth2ClientCredentials.clientName)&&
  Objects.equals(this.authServerLayer, objOAuth2ClientCredentials.authServerLayer)&&
  Objects.equals(this.secretRotatedAt, objOAuth2ClientCredentials.secretRotatedAt)&&
  Objects.equals(this.registeredAt, objOAuth2ClientCredentials.registeredAt)&&
  Objects.equals(this.enabledComponents, objOAuth2ClientCredentials.enabledComponents)&&
  Objects.equals(this.enableSecretRotation, objOAuth2ClientCredentials.enableSecretRotation)&&
  Objects.equals(this.tenantRef, objOAuth2ClientCredentials.tenantRef);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class OAuth2ClientCredentials {\n");
                  sb.append("    audience: ").append(toIndentedString(audience)).append("\n");
                        sb.append("    authMethod: ").append(toIndentedString(authMethod)).append("\n");
                        sb.append("    authServerLayer: ").append(toIndentedString(authServerLayer)).append("\n");
                        sb.append("    clientId: ").append(toIndentedString(clientId)).append("\n");
                        sb.append("    clientName: ").append(toIndentedString(clientName)).append("\n");
                        sb.append("    clientSecret: ").append(toIndentedString(clientSecret)).append("\n");
                        sb.append("    description: ").append(toIndentedString(description)).append("\n");
                        sb.append("    enableSecretRotation: ").append(toIndentedString(enableSecretRotation)).append("\n");
                        sb.append("    enabledComponents: ").append(toIndentedString(enabledComponents)).append("\n");
                        sb.append("    issuerUrl: ").append(toIndentedString(issuerUrl)).append("\n");
                        sb.append("    name: ").append(toIndentedString(name)).append("\n");
                        sb.append("    registeredAt: ").append(toIndentedString(registeredAt)).append("\n");
                        sb.append("    scopes: ").append(toIndentedString(scopes)).append("\n");
                        sb.append("    secretRotatedAt: ").append(toIndentedString(secretRotatedAt)).append("\n");
                        sb.append("    tenantRef: ").append(toIndentedString(tenantRef)).append("\n");
                        sb.append("    tlsConfig: ").append(toIndentedString(tlsConfig)).append("\n");
                        sb.append("    tokenEndpoint: ").append(toIndentedString(tokenEndpoint)).append("\n");
                        sb.append("    type: ").append(toIndentedString(type)).append("\n");
                                    sb.append("    uuid: ").append(toIndentedString(uuid)).append("\n");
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
