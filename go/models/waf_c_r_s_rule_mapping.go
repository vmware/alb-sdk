// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// WafCRSRuleMapping waf c r s rule mapping
// swagger:model WafCRSRuleMapping
type WafCRSRuleMapping struct {

	// Explanation shown to the user when the exclusions of the source rule are migrated. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Description *string `json:"description,omitempty"`

	// The source rule keeps its ID, but changed as much as a new rule, e.g. it blocks on its own instead of adding to an anomaly score. A CRS update with use_evaluation_mode_on_crs_update puts it into WAF_MODE_EVALUATION like a new rule, unless its override sets a mode. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	EvaluateAsNew *bool `json:"evaluate_as_new,omitempty"`

	// Rule ID in the source train. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Required: true
	SourceRuleID *string `json:"source_rule_id"`

	// Rule IDs in this CRS that replace the source rule. Empty if the source rule was deleted. If the source rule is in this CRS, the list starts with its ID  the rule keeps its ID but changed. The other rules in that list get the disable and the exclusions of the source rule, not its mode. Field introduced in 32.1.6. Maximum of 32 items allowed. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	TargetRuleIds []string `json:"target_rule_ids,omitempty"`
}
