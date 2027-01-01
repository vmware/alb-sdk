// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OIDCSecretRotation o ID c secret rotation
// swagger:model OIDCSecretRotation
type OIDCSecretRotation struct {

	// Also rotate when the client secret is older than this many days, or its age is unknown. 0 = rotate by expiry only. Allowed values are 0-730. Special values are 0 - Expiry only. Field introduced in 32.1.6. Unit is DAYS. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	MaxSecretAgeDays *uint32 `json:"max_secret_age_days,omitempty"`

	// Rotate when the client secret expires within this many days. Allowed values are 1-60. Field introduced in 32.1.6. Unit is DAYS. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	RotateBeforeExpiryDays *uint32 `json:"rotate_before_expiry_days,omitempty"`
}
