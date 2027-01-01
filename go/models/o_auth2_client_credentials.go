// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OAuth2ClientCredentials OAuth 2.0 client used by Avi to get access tokens for outbound calls.
// swagger:model OAuth2ClientCredentials
type OAuth2ClientCredentials struct {

	// UNIX time since epoch in microseconds. Units(MICROSECONDS).
	// Read Only: true
	LastModified *string `json:"_last_modified,omitempty"`

	// Audience of the access token. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Audience *string `json:"audience,omitempty"`

	// How the client secret is sent to the token endpoint. Private key JWT is not supported. Enum options - OIDC_CLIENT_AUTH_SECRET_BASIC, OIDC_CLIENT_AUTH_SECRET_POST, OIDC_CLIENT_AUTH_PRIVATE_KEY_JWT. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	AuthMethod *string `json:"auth_method,omitempty"`

	// Client ID at the authorization server. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	ClientID *string `json:"client_id"`

	// Client secret. Optional with mutual TLS. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	ClientSecret *string `json:"client_secret,omitempty"`

	// Description of the OAuth2ClientCredentials. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Description *string `json:"description,omitempty"`

	// Name of the OAuth2ClientCredentials. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	Name *string `json:"name"`

	// Scopes requested for the access token. Field introduced in 32.1.6. Maximum of 16 items allowed. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Scopes []string `json:"scopes,omitempty"`

	// Tenant of the OAuth2ClientCredentials. It is a reference to an object of type Tenant. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	TenantRef *string `json:"tenant_ref,omitempty"`

	// TLS settings for the token endpoint, including the mutual TLS client certificate. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	TLSConfig *TLSConfig `json:"tls_config,omitempty"`

	// HTTPS URL of the OAuth 2.0 token endpoint. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	TokenEndpoint *string `json:"token_endpoint"`

	// Type of the client. Cannot be changed. Enum options - OAUTH2_CLIENT_CREDENTIALS_TYPE_EAAS. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	Type *string `json:"type"`

	// url
	// Read Only: true
	URL *string `json:"url,omitempty"`

	// UUID of the OAuth2ClientCredentials. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	UUID *string `json:"uuid,omitempty"`
}
