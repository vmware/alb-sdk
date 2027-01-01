// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OIDCClientSecretDetails o ID c client secret details
// swagger:model OIDCClientSecretDetails
type OIDCClientSecretDetails struct {

	// Name of the OIDC Auth Profile. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	AuthProfile *string `json:"auth_profile,omitempty"`

	// Client ID of Avi's client at the IdP. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	ClientID *string `json:"client_id,omitempty"`

	// Days until the client secret expires. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	DaysLeft *uint32 `json:"days_left,omitempty"`

	// Reason code of a failed rotation, such as idp_did_not_rotate, idp_unreachable, idp_rejected or save_failed. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Reason *string `json:"reason,omitempty"`
}
