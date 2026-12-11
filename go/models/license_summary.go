// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// LicenseSummary license summary
// swagger:model LicenseSummary
type LicenseSummary struct {

	// Whether the controller is licensed, i.e. Cloud Console, License Hub or Legacy licensing is enabled. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Licensed *bool `json:"licensed,omitempty"`

	// Licensing mechanism that is enabled. Enum options - LICENSING_TYPE_NONE, LICENSING_TYPE_CLOUD_CONSOLE, LICENSING_TYPE_LICENSE_HUB, LICENSING_TYPE_LEGACY. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	LicensingType *string `json:"licensing_type,omitempty"`
}
