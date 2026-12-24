// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OIDCClientAuthRejectedDetails o ID c client auth rejected details
// swagger:model OIDCClientAuthRejectedDetails
type OIDCClientAuthRejectedDetails struct {

	// How Avi authenticated to the IdP  client secret or a signed key using private_key_jwt. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	AuthMethod *string `json:"auth_method,omitempty"`

	// Name of the OIDC Auth Profile. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	AuthProfile *string `json:"auth_profile,omitempty"`

	// Client ID the IdP rejected. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	ClientID *string `json:"client_id,omitempty"`

	// IdP call that was rejected  token, refresh or revoke. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Operation *string `json:"operation,omitempty"`
}
