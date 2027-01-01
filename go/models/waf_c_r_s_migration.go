// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// WafCRSMigration waf c r s migration
// swagger:model WafCRSMigration
type WafCRSMigration struct {

	// Source rules that are renumbered, split, removed or changed in this CRS. A source rule that is not listed and keeps its ID is compared by its rule text. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Rules []*WafCRSRuleMapping `json:"rules,omitempty"`

	// Train of the CRS the rules are migrated from. Enum options - WAF_CRS_TRAIN_3, WAF_CRS_TRAIN_4. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	SourceTrain *string `json:"source_train"`
}
