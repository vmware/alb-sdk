// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// NsxtCredentials nsxt credentials
// swagger:model NsxtCredentials
type NsxtCredentials struct {

	// Time of the last password login to the NSX-T manager, in milliseconds since epoch. Field introduced in 32.2.1. Unit is MILLISECONDS. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Read Only: true
	LastLoginAt *uint64 `json:"last_login_at,omitempty"`

	// Whether the last password login to the NSX-T manager succeeded. Field introduced in 32.2.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Read Only: true
	LastLoginSuccessful *bool `json:"last_login_successful,omitempty"`

	// Password to talk to Nsx-t manager. Field introduced in 20.1.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Password *string `json:"password,omitempty"`

	// Reason the last password login to the NSX-T manager failed. Enum options - FAILURE_REASON_INVALID_CREDENTIALS, FAILURE_REASON_ENDPOINT_UNREACHABLE, FAILURE_REASON_CERTIFICATE_MISMATCH, FAILURE_REASON_ACCOUNT_INACTIVE, FAILURE_REASON_UNKNOWN. Field introduced in 32.2.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	// Read Only: true
	StatusReason *string `json:"status_reason,omitempty"`

	// Username to talk to Nsx-t manager. Field introduced in 20.1.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Username *string `json:"username,omitempty"`
}
