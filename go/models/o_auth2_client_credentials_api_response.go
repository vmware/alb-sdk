// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OAuth2ClientCredentialsAPIResponse o auth2 client credentials Api response
// swagger:model OAuth2ClientCredentialsApiResponse
type OAuth2ClientCredentialsAPIResponse struct {

	// count
	// Required: true
	Count *int32 `json:"count"`

	// next
	Next *string `json:"next,omitempty"`

	// results
	// Required: true
	Results []*OAuth2ClientCredentials `json:"results,omitempty"`
}
