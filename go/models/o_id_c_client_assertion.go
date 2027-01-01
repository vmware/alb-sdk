// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0
package models

// This file is auto-generated.

// OIDCClientAssertion o ID c client assertion
// swagger:model OIDCClientAssertion
type OIDCClientAssertion struct {

	// Value of the audience claim in the client assertion. Enum options - OIDC_CLIENT_ASSERTION_AUDIENCE_TOKEN_ENDPOINT, OIDC_CLIENT_ASSERTION_AUDIENCE_ISSUER. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	Audience *string `json:"audience,omitempty"`

	// Client certificate with an RSA key of 2048 bits or more, or an EC P-256 key. The key signs private_key_jwt assertions. It is a reference to an object of type SSLKeyAndCertificate. Field introduced in 32.1.6. Allowed with any value in Enterprise, Essentials, Basic, Enterprise with Cloud Services edition.
	KeyRef *string `json:"key_ref,omitempty"`
}
