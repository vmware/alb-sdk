// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OAuthProfile o auth profile
// swagger:model OAuthProfile
type OAuthProfile struct {

	// Audience parameter used for JWT token validation. Field introduced in 32.1.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Audience *string `json:"audience,omitempty"`

	// URL of authorization server. Field introduced in 21.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	AuthorizationEndpoint *string `json:"authorization_endpoint,omitempty"`

	// Logout URI of IDP server. Field introduced in 22.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	EndSessionEndpoint *string `json:"end_session_endpoint,omitempty"`

	// URL of token introspection server. Field introduced in 21.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	IntrospectionEndpoint *string `json:"introspection_endpoint,omitempty"`

	// Uniquely identifiable name of the Token Issuer. Field introduced in 21.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Issuer *string `json:"issuer,omitempty"`

	// Lifetime of the cached JWKS keys. Allowed values are 0-1440. Field introduced in 21.1.3. Unit is MIN. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	JwksTimeout *int32 `json:"jwks_timeout,omitempty"`

	// JWKS URL of the endpoint that hosts the public keys that can be used to verify any JWT issued by the authorization server. Field introduced in 21.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	JwksURI *string `json:"jwks_uri,omitempty"`

	// OAuth App Settings for controller authentication. Field introduced in 30.1.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	OauthControllerSettings *OAuthAppSettings `json:"oauth_controller_settings,omitempty"`

	// Type of OAuth profile which defines the usage type. Enum options - CLIENT_OAUTH, CONTROLLER_OAUTH. Field introduced in 30.1.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	OauthProfileType *string `json:"oauth_profile_type,omitempty"`

	// Type of OAuth Provider when using controller oauth as oauth profile type. Enum options - OAUTH_CSP, OAUTH_VCF, OAUTH_OIDC, OAUTH_VCF_IAM, OAUTH_SERVICE. Field introduced in 30.1.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	OauthProvider *string `json:"oauth_provider,omitempty"`

	// Buffering size for the responses from the OAUTH enpoints. Allowed values are 0-32768000. Field introduced in 21.1.3. Unit is BYTES. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	OauthRespBufferSz *int32 `json:"oauth_resp_buffer_sz,omitempty"`

	// Grants enabled for this OIDC profile. Enum options - OIDC_AUTHORIZATION_CODE, OIDC_CLIENT_CREDENTIALS. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	OidcGrantTypes []string `json:"oidc_grant_types,omitempty"`

	// Pool object to interface with Authorization Server endpoints. It is a reference to an object of type Pool. Field introduced in 21.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	PoolRef *string `json:"pool_ref,omitempty"`

	// Redirect URI specified in the request to Authorization Server. Field introduced in 30.1.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	RedirectURI *string `json:"redirect_uri,omitempty"`

	// IdP endpoint to revoke refresh tokens when a session ends. If empty, read from <issuer>/.well-known/openid-configuration. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	RevocationEndpoint *string `json:"revocation_endpoint,omitempty"`

	// TLS configuration for outbound JWKS connections during OAuth token validation. Field introduced in 32.1.4. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	TLSConfig *TLSConfig `json:"tls_config,omitempty"`

	// URL of token exchange server. Field introduced in 21.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	TokenEndpoint *string `json:"token_endpoint,omitempty"`

	// Route IdP calls through the proxy in SystemConfiguration.proxy_configuration. Only CONNECT is supported. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	UseSystemProxy *bool `json:"use_system_proxy,omitempty"`

	// URL of the Userinfo Endpoint. Field introduced in 21.1.3. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	UserinfoEndpoint *string `json:"userinfo_endpoint,omitempty"`

	// Claim key or dotted path for the username. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	UsernameClaim *string `json:"username_claim,omitempty"`
}
