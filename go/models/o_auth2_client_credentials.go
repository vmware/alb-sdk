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

	// Layer of the authorization server, as returned at registration. Set only for VCF registered clients. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	AuthServerLayer *string `json:"auth_server_layer,omitempty"`

	// Client ID at the authorization server. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	ClientID *string `json:"client_id"`

	// Client name in the registration token of a registered client. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	ClientName *string `json:"client_name,omitempty"`

	// Client secret. Optional with mutual TLS. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	ClientSecret *string `json:"client_secret,omitempty"`

	// Description of the OAuth2ClientCredentials. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Description *string `json:"description,omitempty"`

	// Rotate client secret per the rotation policy. Field introduced in 32.2.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	EnableSecretRotation *bool `json:"enable_secret_rotation,omitempty"`

	// Components enabled for OAuth 2.0 access with this client. Field introduced in 32.1.6. Maximum of 64 items allowed. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	EnabledComponents []*OAuth2Component `json:"enabled_components,omitempty"`

	// Issuer URL of the authorization server of a registered client. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	IssuerURL *string `json:"issuer_url,omitempty"`

	// Name of the OAuth2ClientCredentials. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	Name *string `json:"name"`

	// Time a registered client was registered, in seconds since epoch. Field introduced in 32.1.6. Unit is SEC. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	RegisteredAt *uint64 `json:"registered_at,omitempty"`

	// Scopes requested for the access token. Field introduced in 32.1.6. Maximum of 16 items allowed. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Scopes []string `json:"scopes,omitempty"`

	// Time the secret of a registered client was last set, rotated or reset, in seconds since epoch. Field introduced in 32.1.6. Unit is SEC. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	SecretRotatedAt *uint64 `json:"secret_rotated_at,omitempty"`

	// Tenant of the OAuth2ClientCredentials. It is a reference to an object of type Tenant. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	TenantRef *string `json:"tenant_ref,omitempty"`

	// TLS settings for the token endpoint, including the mutual TLS client certificate. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	TLSConfig *TLSConfig `json:"tls_config,omitempty"`

	// HTTPS URL of the OAuth 2.0 token endpoint. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	TokenEndpoint *string `json:"token_endpoint"`

	// Type of the client. Cannot be changed. Enum options - OAUTH2_CLIENT_CREDENTIALS_TYPE_EAAS, OAUTH2_CLIENT_CREDENTIALS_TYPE_VCF_REGISTERED. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	Type *string `json:"type"`

	// url
	// Read Only: true
	URL *string `json:"url,omitempty"`

	// UUID of the OAuth2ClientCredentials. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	UUID *string `json:"uuid,omitempty"`
}
