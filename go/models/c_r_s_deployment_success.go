// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// CRSDeploymentSuccess c r s deployment success
// swagger:model CRSDeploymentSuccess
type CRSDeploymentSuccess struct {

	// List of all installed CRS updates. Field introduced in 20.1.1. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	CrsInfo []*CRSDetails `json:"crs_info,omitempty"`

	// Name of the CRS format of the installed updates, which is CRS for the legacy format and CRS-N for the CRS train N. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	CrsTrain *string `json:"crs_train,omitempty"`
}
