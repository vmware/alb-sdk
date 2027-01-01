// Copyright 2019 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0

package clients

// This file is auto-generated.

import (
	"github.com/vmware/alb-sdk/go/models"
	"github.com/vmware/alb-sdk/go/session"
)

// OAuth2ClientCredentialsClient is a client for avi OAuth2ClientCredentials resource
type OAuth2ClientCredentialsClient struct {
	aviSession *session.AviSession
}

// NewOAuth2ClientCredentialsClient creates a new client for OAuth2ClientCredentials resource
func NewOAuth2ClientCredentialsClient(aviSession *session.AviSession) *OAuth2ClientCredentialsClient {
	return &OAuth2ClientCredentialsClient{aviSession: aviSession}
}

func (client *OAuth2ClientCredentialsClient) getAPIPath(uuid string) string {
	path := "api/oauth2clientcredentials"
	if uuid != "" {
		path += "/" + uuid
	}
	return path
}

// GetAll is a collection API to get a list of OAuth2ClientCredentials objects
func (client *OAuth2ClientCredentialsClient) GetAll(options ...session.ApiOptionsParams) ([]*models.OAuth2ClientCredentials, error) {
	var plist []*models.OAuth2ClientCredentials
	err := client.aviSession.GetCollection(client.getAPIPath(""), &plist, options...)
	return plist, err
}

// Get an existing OAuth2ClientCredentials by uuid
func (client *OAuth2ClientCredentialsClient) Get(uuid string, options ...session.ApiOptionsParams) (*models.OAuth2ClientCredentials, error) {
	var obj *models.OAuth2ClientCredentials
	err := client.aviSession.Get(client.getAPIPath(uuid), &obj, options...)
	return obj, err
}

// GetByName - Get an existing OAuth2ClientCredentials by name
func (client *OAuth2ClientCredentialsClient) GetByName(name string, options ...session.ApiOptionsParams) (*models.OAuth2ClientCredentials, error) {
	var obj *models.OAuth2ClientCredentials
	err := client.aviSession.GetObjectByName("oauth2clientcredentials", name, &obj, options...)
	return obj, err
}

// GetObject - Get an existing OAuth2ClientCredentials by filters like name, cloud, tenant
// Api creates OAuth2ClientCredentials object with every call.
func (client *OAuth2ClientCredentialsClient) GetObject(options ...session.ApiOptionsParams) (*models.OAuth2ClientCredentials, error) {
	var obj *models.OAuth2ClientCredentials
	newOptions := make([]session.ApiOptionsParams, len(options)+1)
	for i, p := range options {
		newOptions[i] = p
	}
	newOptions[len(options)] = session.SetResult(&obj)
	err := client.aviSession.GetObject("oauth2clientcredentials", newOptions...)
	return obj, err
}

// Create a new OAuth2ClientCredentials object
func (client *OAuth2ClientCredentialsClient) Create(obj *models.OAuth2ClientCredentials, options ...session.ApiOptionsParams) (*models.OAuth2ClientCredentials, error) {
	var robj *models.OAuth2ClientCredentials
	err := client.aviSession.Post(client.getAPIPath(""), obj, &robj, options...)
	return robj, err
}

// Update an existing OAuth2ClientCredentials object
func (client *OAuth2ClientCredentialsClient) Update(obj *models.OAuth2ClientCredentials, options ...session.ApiOptionsParams) (*models.OAuth2ClientCredentials, error) {
	var robj *models.OAuth2ClientCredentials
	path := client.getAPIPath(*obj.UUID)
	err := client.aviSession.Put(path, obj, &robj, options...)
	return robj, err
}

// Patch an existing OAuth2ClientCredentials object specified using uuid
// patchOp: Patch operation - add, replace, or delete
// patch: Patch payload should be compatible with the models.OAuth2ClientCredentials
// or it should be json compatible of form map[string]interface{}
func (client *OAuth2ClientCredentialsClient) Patch(uuid string, patch interface{}, patchOp string, options ...session.ApiOptionsParams) (*models.OAuth2ClientCredentials, error) {
	var robj *models.OAuth2ClientCredentials
	path := client.getAPIPath(uuid)
	err := client.aviSession.Patch(path, patch, patchOp, &robj, options...)
	return robj, err
}

// Delete an existing OAuth2ClientCredentials object with a given UUID
func (client *OAuth2ClientCredentialsClient) Delete(uuid string, options ...session.ApiOptionsParams) error {
	if len(options) == 0 {
		return client.aviSession.Delete(client.getAPIPath(uuid))
	} else {
		return client.aviSession.DeleteObject(client.getAPIPath(uuid), options...)
	}
}

// DeleteByName - Delete an existing OAuth2ClientCredentials object with a given name
func (client *OAuth2ClientCredentialsClient) DeleteByName(name string, options ...session.ApiOptionsParams) error {
	res, err := client.GetByName(name, options...)
	if err != nil {
		return err
	}
	return client.Delete(*res.UUID, options...)
}

// GetAviSession
func (client *OAuth2ClientCredentialsClient) GetAviSession() *session.AviSession {
	return client.aviSession
}
