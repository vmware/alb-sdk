// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OAuth2Component Component that uses OAuth with this client.
// swagger:model OAuth2Component
type OAuth2Component struct {

	// Component ID of the component. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	ComponentID *string `json:"component_id,omitempty"`

	// Type of the component. Enum options - OAUTH2_COMPONENT_TYPE_VCENTER, OAUTH2_COMPONENT_TYPE_NSX_MANAGER. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	ComponentType *string `json:"component_type,omitempty"`

	// FQDN of the component. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Fqdn *string `json:"fqdn,omitempty"`

	// Time the component was last enabled or updated, in seconds since epoch. Field introduced in 32.1.6. Unit is SEC. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	LastUpdatedAt *uint64 `json:"last_updated_at,omitempty"`
}
