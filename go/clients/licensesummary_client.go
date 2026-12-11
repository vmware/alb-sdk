// Copyright 2019 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0

package clients

// This file is auto-generated.

import (
	"github.com/vmware/alb-sdk/go/models"
	"github.com/vmware/alb-sdk/go/session"
)

// LicenseSummaryClient is a client for avi LicenseSummary resource
type LicenseSummaryClient struct {
	aviSession *session.AviSession
}

// NewLicenseSummaryClient creates a new client for LicenseSummary resource
func NewLicenseSummaryClient(aviSession *session.AviSession) *LicenseSummaryClient {
	return &LicenseSummaryClient{aviSession: aviSession}
}

func (client *LicenseSummaryClient) getAPIPath(uuid string) string {
	path := "api/licensesummary"
	if uuid != "" {
		path += "/" + uuid
	}
	return path
}

// GetAll is a collection API to get a list of LicenseSummary objects
func (client *LicenseSummaryClient) GetAll(options ...session.ApiOptionsParams) ([]*models.LicenseSummary, error) {
	var plist []*models.LicenseSummary
	err := client.aviSession.GetCollection(client.getAPIPath(""), &plist, options...)
	return plist, err
}

// Get an existing LicenseSummary by uuid
func (client *LicenseSummaryClient) Get(uuid string, options ...session.ApiOptionsParams) (*models.LicenseSummary, error) {
	var obj *models.LicenseSummary
	err := client.aviSession.Get(client.getAPIPath(uuid), &obj, options...)
	return obj, err
}

// GetByName - Get an existing LicenseSummary by name
func (client *LicenseSummaryClient) GetByName(name string, options ...session.ApiOptionsParams) (*models.LicenseSummary, error) {
	var obj *models.LicenseSummary
	err := client.aviSession.GetObjectByName("licensesummary", name, &obj, options...)
	return obj, err
}

// GetObject - Get an existing LicenseSummary by filters like name, cloud, tenant
// Api creates LicenseSummary object with every call.
func (client *LicenseSummaryClient) GetObject(options ...session.ApiOptionsParams) (*models.LicenseSummary, error) {
	var obj *models.LicenseSummary
	newOptions := make([]session.ApiOptionsParams, len(options)+1)
	for i, p := range options {
		newOptions[i] = p
	}
	newOptions[len(options)] = session.SetResult(&obj)
	err := client.aviSession.GetObject("licensesummary", newOptions...)
	return obj, err
}

// Create a new LicenseSummary object
func (client *LicenseSummaryClient) Create(obj *models.LicenseSummary, options ...session.ApiOptionsParams) (*models.LicenseSummary, error) {
	var robj *models.LicenseSummary
	err := client.aviSession.Post(client.getAPIPath(""), obj, &robj, options...)
	return robj, err
}

// Patch an existing LicenseSummary object specified using uuid
// patchOp: Patch operation - add, replace, or delete
// patch: Patch payload should be compatible with the models.LicenseSummary
// or it should be json compatible of form map[string]interface{}
func (client *LicenseSummaryClient) Patch(uuid string, patch interface{}, patchOp string, options ...session.ApiOptionsParams) (*models.LicenseSummary, error) {
	var robj *models.LicenseSummary
	path := client.getAPIPath(uuid)
	err := client.aviSession.Patch(path, patch, patchOp, &robj, options...)
	return robj, err
}

// Delete an existing LicenseSummary object with a given UUID
func (client *LicenseSummaryClient) Delete(uuid string, options ...session.ApiOptionsParams) error {
	if len(options) == 0 {
		return client.aviSession.Delete(client.getAPIPath(uuid))
	} else {
		return client.aviSession.DeleteObject(client.getAPIPath(uuid), options...)
	}
}

// GetAviSession
func (client *LicenseSummaryClient) GetAviSession() *session.AviSession {
	return client.aviSession
}
