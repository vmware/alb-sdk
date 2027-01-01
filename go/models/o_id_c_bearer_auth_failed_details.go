// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OIDCBearerAuthFailedDetails o ID c bearer auth failed details
// swagger:model OIDCBearerAuthFailedDetails
type OIDCBearerAuthFailedDetails struct {

	// Name of the OIDC Auth Profile the tokens were issued for. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	AuthProfile *string `json:"auth_profile,omitempty"`

	// Rejected Bearer tokens this event reports  the one that raised it and those held back since the previous event. At most one event is raised per 5 minutes. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Count *uint32 `json:"count,omitempty"`

	// Reason codes with their counts, such as token_expired  3, audience_mismatch  1. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Reasons *string `json:"reasons,omitempty"`
}
