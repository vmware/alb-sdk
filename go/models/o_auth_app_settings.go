// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OAuthAppSettings o auth app settings
// swagger:model OAuthAppSettings
type OAuthAppSettings struct {

	// Signing key settings for OIDC_CLIENT_AUTH_PRIVATE_KEY_JWT. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	ClientAssertion *OIDCClientAssertion `json:"client_assertion,omitempty"`

	// Application specific identifier. Field introduced in 21.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	ClientID *string `json:"client_id"`

	// Application specific identifier secret. Field introduced in 21.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	ClientSecret *string `json:"client_secret,omitempty"`

	// Client secret expiry in seconds since epoch as defined in RFC 7591, set by the operator or read through registration_client_endpoint. Absent = unknown. OIDC only. Field introduced in 32.1.6. Unit is SEC. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	ClientSecretExpiresAt *uint64 `json:"client_secret_expires_at,omitempty"`

	// OpenID Connect specific configuration. Field introduced in 21.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	OidcConfig *OIDCConfig `json:"oidc_config,omitempty"`

	// RFC 7592 registration access token for registration_client_endpoint. OIDC only. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	RegistrationAccessToken *string `json:"registration_access_token,omitempty"`

	// RFC 7592 client configuration endpoint over https. Used to read the client secret expiry and, with secret_rotation, to renew client_secret. OIDC only. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	RegistrationClientEndpoint *string `json:"registration_client_endpoint,omitempty"`

	// Scope specified to give limited access to the app. Field introduced in 21.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Scopes []string `json:"scopes,omitempty"`

	// Automatic client secret rotation through registration_client_endpoint as defined in RFC 7592. Absent = disabled. OIDC only. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	SecretRotation *OIDCSecretRotation `json:"secret_rotation,omitempty"`

	// How this client authenticates to the IdP. OIDC only. Enum options - OIDC_CLIENT_AUTH_SECRET_BASIC, OIDC_CLIENT_AUTH_SECRET_POST, OIDC_CLIENT_AUTH_PRIVATE_KEY_JWT. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	TokenEndpointAuthMethod *string `json:"token_endpoint_auth_method,omitempty"`
}
