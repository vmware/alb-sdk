// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// WafCRSFeatureInfo waf c r s feature info
// swagger:model WafCRSFeatureInfo
type WafCRSFeatureInfo struct {

	// What is missing on systems without this feature. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Description *string `json:"description,omitempty"`

	// Minimum Avi release per release line that supports this feature, e.g. ['31.2.4', '32.1.3', '32.2.1']. Field introduced in 32.1.6. Maximum of 8 items allowed. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	MinAviReleases []string `json:"min_avi_releases,omitempty"`

	// Name of the WafCRSFeature enum value. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	Name *string `json:"name"`
}
