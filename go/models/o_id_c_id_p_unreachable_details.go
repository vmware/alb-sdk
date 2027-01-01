// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OIDCIDPUnreachableDetails o ID c Id p unreachable details
// swagger:model OIDCIdPUnreachableDetails
type OIDCIDPUnreachableDetails struct {

	// Name of the OIDC Auth Profile. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	AuthProfile *string `json:"auth_profile,omitempty"`

	// IdP call that failed  discovery, token, refresh, revoke or jwks. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Operation *string `json:"operation,omitempty"`

	// Failure without tokens or secrets, such as a timeout or HTTP status. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Reason *string `json:"reason,omitempty"`
}
