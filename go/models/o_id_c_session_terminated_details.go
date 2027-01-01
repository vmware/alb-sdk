// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OIDCSessionTerminatedDetails o ID c session terminated details
// swagger:model OIDCSessionTerminatedDetails
type OIDCSessionTerminatedDetails struct {

	// Name of the OIDC Auth Profile. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	AuthProfile *string `json:"auth_profile,omitempty"`

	// Reason code  invalid_grant, subject_changed, invalid_id_token, no_access, no_refresh_token or idp_unreachable. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Reason *string `json:"reason,omitempty"`

	// Avi user whose session ended. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	User *string `json:"user,omitempty"`
}
