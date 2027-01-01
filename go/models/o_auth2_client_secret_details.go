// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OAuth2ClientSecretDetails o auth2 client secret details
// swagger:model OAuth2ClientSecretDetails
type OAuth2ClientSecretDetails struct {

	// Client ID of Avi's client at the authorization server. Field introduced in 32.2.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	ClientID *string `json:"client_id,omitempty"`

	// Reason code of a failed rotation. Field introduced in 32.2.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	FailureReason *string `json:"failure_reason,omitempty"`

	// Issuer URL of the authorization server. Field introduced in 32.2.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	IssuerURL *string `json:"issuer_url,omitempty"`

	// Name of the OAuth2ClientCredentials. Field introduced in 32.2.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Name *string `json:"name,omitempty"`

	// How the secret was replaced  rotation or reset. Field introduced in 32.2.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Operation *string `json:"operation,omitempty"`
}
