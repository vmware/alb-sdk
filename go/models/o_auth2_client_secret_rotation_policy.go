// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OAuth2ClientSecretRotationPolicy Rotation policy of the registered client secrets.
// swagger:model OAuth2ClientSecretRotationPolicy
type OAuth2ClientSecretRotationPolicy struct {

	// Time of the last policy change, in seconds since epoch. Field introduced in 32.2.1. Unit is SEC. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	LastUpdatedAt *uint64 `json:"last_updated_at,omitempty"`

	// User who last changed the policy. Field introduced in 32.2.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	LastUpdatedBy *string `json:"last_updated_by,omitempty"`

	// Days between client secret rotations. Allowed values are 1-365. Field introduced in 32.2.1. Unit is DAYS. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	RotationIntervalDays *uint32 `json:"rotation_interval_days,omitempty"`
}
