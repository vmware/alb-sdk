// Copyright 2021 VMware, Inc.
// SPDX-License-Identifier: Apache License 2.0

package clients

import (
	"github.com/vmware/alb-sdk/go/session"
)

// AviClient -- an API Client for Avi Controller
type AviClient struct {
	AviSession                               *session.AviSession
	ALBServicesAssetResponse                 *ALBServicesAssetResponseClient
	ALBServicesConfig                        *ALBServicesConfigClient
	ALBServicesFileDownload                  *ALBServicesFileDownloadClient
	ALBServicesFileUpload                    *ALBServicesFileUploadClient
	ALBServicesJob                           *ALBServicesJobClient
	ALBServicesLogin                         *ALBServicesLoginClient
	ALBServicesStatus                        *ALBServicesStatusClient
	APIPath                                  *APIPathClient
	APIPolicy                                *APIPolicyClient
	APIPromotionRequest                      *APIPromotionRequestClient
	APIRateLimitProfile                      *APIRateLimitProfileClient
	APISchema                                *APISchemaClient
	APISpecGenerate                          *APISpecGenerateClient
	APIViolationCorrectionInteractiveRequest *APIViolationCorrectionInteractiveRequestClient
	ActionGroupConfig                        *ActionGroupConfigClient
	AkoAmkoCluster                           *AkoAmkoClusterClient
	AkoAmkoClusterInventory                  *AkoAmkoClusterInventoryClient
	Alert                                    *AlertClient
	AlertConfig                              *AlertConfigClient
	AlertCount                               *AlertCountClient
	AlertEmailConfig                         *AlertEmailConfigClient
	AlertObjectList                          *AlertObjectListClient
	AlertScriptConfig                        *AlertScriptConfigClient
	AlertSyslogConfig                        *AlertSyslogConfigClient
	AnalyticsProfile                         *AnalyticsProfileClient
	Application                              *ApplicationClient
	ApplicationInsightsPolicy                *ApplicationInsightsPolicyClient
	ApplicationPersistenceProfile            *ApplicationPersistenceProfileClient
	ApplicationProfile                       *ApplicationProfileClient
	AuthMappingProfile                       *AuthMappingProfileClient
	AuthProfile                              *AuthProfileClient
	AuthTokenCreateResponse                  *AuthTokenCreateResponseClient
	AutoScaleLaunchConfig                    *AutoScaleLaunchConfigClient
	AvailabilityZone                         *AvailabilityZoneClient
	Backup                                   *BackupClient
	BackupConfiguration                      *BackupConfigurationClient
	BotConfigConsolidator                    *BotConfigConsolidatorClient
	BotDetectionPolicy                       *BotDetectionPolicyClient
	BotIPReputationTypeMapping               *BotIPReputationTypeMappingClient
	BotMapping                               *BotMappingClient
	CSRFPolicy                               *CSRFPolicyClient
	CertJwtStore                             *CertJwtStoreClient
	CertificateManagementProfile             *CertificateManagementProfileClient
	ChangelogResponse                        *ChangelogResponseClient
	CheckPasswordResponse                    *CheckPasswordResponseClient
	ClfProfile                               *ClfProfileClient
	Cloud                                    *CloudClient
	CloudConnectorUser                       *CloudConnectorUserClient
	CloudInventory                           *CloudInventoryClient
	CloudLicenseSubscribeResult              *CloudLicenseSubscribeResultClient
	CloudProperties                          *CloudPropertiesClient
	CloudRuntime                             *CloudRuntimeClient
	Cluster                                  *ClusterClient
	ClusterCloudDetails                      *ClusterCloudDetailsClient
	ConfigExportBundleInfo                   *ConfigExportBundleInfoClient
	ControllerBannerList                     *ControllerBannerListClient
	ControllerInventoryResponse              *ControllerInventoryResponseClient
	ControllerLicense                        *ControllerLicenseClient
	ControllerPortalRegistration             *ControllerPortalRegistrationClient
	ControllerProperties                     *ControllerPropertiesClient
	ControllerSite                           *ControllerSiteClient
	ControllerVersion                        *ControllerVersionClient
	CustomIPAMDNSProfile                     *CustomIPAMDNSProfileClient
	DNSLookupResult                          *DNSLookupResultClient
	DNSPolicy                                *DNSPolicyClient
	DebugController                          *DebugControllerClient
	DebugServiceEngine                       *DebugServiceEngineClient
	DebugVirtualService                      *DebugVirtualServiceClient
	DefaultValuesAugmentation                *DefaultValuesAugmentationClient
	DynamicDNSRecord                         *DynamicDNSRecordClient
	ErrorPageBody                            *ErrorPageBodyClient
	ErrorPageProfile                         *ErrorPageProfileClient
	EventGenerateRequest                     *EventGenerateRequestClient
	EventLog                                 *EventLogClient
	FileObject                               *FileObjectClient
	FileServiceIPAMDNSScriptUploadAck        *FileServiceIPAMDNSScriptUploadAckClient
	FileServiceListing                       *FileServiceListingClient
	Generic                                  *GenericClient
	GeoDB                                    *GeoDBClient
	Gslb                                     *GslbClient
	GslbCRMRuntime                           *GslbCRMRuntimeClient
	GslbFileServiceUploadAck                 *GslbFileServiceUploadAckClient
	GslbGeoDbProfile                         *GslbGeoDbProfileClient
	GslbHSMRuntime                           *GslbHSMRuntimeClient
	GslbInventory                            *GslbInventoryClient
	GslbSMRuntime                            *GslbSMRuntimeClient
	GslbService                              *GslbServiceClient
	GslbServiceInventory                     *GslbServiceInventoryClient
	GslbSiteOps                              *GslbSiteOpsClient
	HTTPPolicySet                            *HTTPPolicySetClient
	HardwareSecurityModuleGroup              *HardwareSecurityModuleGroupClient
	HealthMonitor                            *HealthMonitorClient
	IPAMDNSProviderProfile                   *IPAMDNSProviderProfileClient
	IPAddrGroup                              *IPAddrGroupClient
	IPPropertiesResponse                     *IPPropertiesResponseClient
	IPReputationDB                           *IPReputationDBClient
	IcapProfile                              *IcapProfileClient
	Image                                    *ImageClient
	ImageInventory                           *ImageInventoryClient
	ImageRawInventoryResponse                *ImageRawInventoryResponseClient
	InitialData                              *InitialDataClient
	InventoryFaultConfig                     *InventoryFaultConfigClient
	InventoryMapResponse                     *InventoryMapResponseClient
	JWTServerProfile                         *JWTServerProfileClient
	JobEntry                                 *JobEntryClient
	L4PolicySet                              *L4PolicySetClient
	LabelGroup                               *LabelGroupClient
	LabelProfile                             *LabelProfileClient
	LicenseLedgerDetails                     *LicenseLedgerDetailsClient
	LicenseStateResponse                     *LicenseStateResponseClient
	LicenseStatus                            *LicenseStatusClient
	LicenseSummary                           *LicenseSummaryClient
	LicenseUsageInfo                         *LicenseUsageInfoClient
	LicensingActionResult                    *LicensingActionResultClient
	LicensingSerialKeyRequest                *LicensingSerialKeyRequestClient
	LocalWorkerFdsVersion                    *LocalWorkerFdsVersionClient
	LogControllerMapping                     *LogControllerMappingClient
	MemoryBalancerRequest                    *MemoryBalancerRequestClient
	MicroService                             *MicroServiceClient
	MicroServiceGroup                        *MicroServiceGroupClient
	NatPolicy                                *NatPolicyClient
	Network                                  *NetworkClient
	NetworkInventory                         *NetworkInventoryClient
	NetworkProfile                           *NetworkProfileClient
	NetworkRuntime                           *NetworkRuntimeClient
	NetworkSecurityPolicy                    *NetworkSecurityPolicyClient
	NetworkService                           *NetworkServiceClient
	NetworkSubnetList                        *NetworkSubnetListClient
	NsxtSegmentRuntime                       *NsxtSegmentRuntimeClient
	OAuth2ClientCredentials                  *OAuth2ClientCredentialsClient
	ObjectGraphList                          *ObjectGraphListClient
	PKIProfile                               *PKIProfileClient
	PatchControllerParams                    *PatchControllerParamsClient
	PatchSeGroupParams                       *PatchSeGroupParamsClient
	PatchSystemParams                        *PatchSystemParamsClient
	Pool                                     *PoolClient
	PoolGroup                                *PoolGroupClient
	PoolGroupDeploymentPolicy                *PoolGroupDeploymentPolicyClient
	PoolGroupInventory                       *PoolGroupInventoryClient
	PoolInventory                            *PoolInventoryClient
	PoolInventoryServerList                  *PoolInventoryServerListClient
	PositiveSecurityPolicy                   *PositiveSecurityPolicyClient
	PriorityLabels                           *PriorityLabelsClient
	ProtocolParser                           *ProtocolParserClient
	RateLimitConfiguration                   *RateLimitConfigurationClient
	RefreshSessionResponse                   *RefreshSessionResponseClient
	Report                                   *ReportClient
	ReportProfile                            *ReportProfileClient
	RestoreParams                            *RestoreParamsClient
	ResumeSeGroupParams                      *ResumeSeGroupParamsClient
	RetentionPolicy                          *RetentionPolicyClient
	Role                                     *RoleClient
	RollbackControllerParams                 *RollbackControllerParamsClient
	RollbackPatchControllerParams            *RollbackPatchControllerParamsClient
	RollbackPatchSeGroupParams               *RollbackPatchSeGroupParamsClient
	RollbackPatchSystemParams                *RollbackPatchSystemParamsClient
	RollbackSeGroupParams                    *RollbackSeGroupParamsClient
	RollbackSystemParams                     *RollbackSystemParamsClient
	SCPoolServerStateInfo                    *SCPoolServerStateInfoClient
	SCVsStateInfo                            *SCVsStateInfoClient
	SSLKeyAndCertificate                     *SSLKeyAndCertificateClient
	SSLProfile                               *SSLProfileClient
	SSOPolicy                                *SSOPolicyClient
	Scheduler                                *SchedulerClient
	SeGroupResumeParams                      *SeGroupResumeParamsClient
	SeGroupVersion                           *SeGroupVersionClient
	SeProperties                             *SePropertiesClient
	SeVersion                                *SeVersionClient
	SecureChannelAvailableLocalIPs           *SecureChannelAvailableLocalIPsClient
	SecureChannelMapping                     *SecureChannelMappingClient
	SecureChannelToken                       *SecureChannelTokenClient
	SecurityManagerData                      *SecurityManagerDataClient
	SecurityPolicy                           *SecurityPolicyClient
	ServerAutoScalePolicy                    *ServerAutoScalePolicyClient
	ServiceAuthProfile                       *ServiceAuthProfileClient
	ServiceEngine                            *ServiceEngineClient
	ServiceEngineGroup                       *ServiceEngineGroupClient
	ServiceEngineGroupInventory              *ServiceEngineGroupInventoryClient
	ServiceEngineInventory                   *ServiceEngineInventoryClient
	SessionKeyForwarder                      *SessionKeyForwarderClient
	SiteVersion                              *SiteVersionClient
	SnmpTrapProfile                          *SnmpTrapProfileClient
	SspInstance                              *SspInstanceClient
	StatediffOperation                       *StatediffOperationClient
	StatediffSnapshot                        *StatediffSnapshotClient
	StringGroup                              *StringGroupClient
	SwitchToTenantResponse                   *SwitchToTenantResponseClient
	SystemConfiguration                      *SystemConfigurationClient
	SystemConfigurationComplianceMode        *SystemConfigurationComplianceModeClient
	SystemLimits                             *SystemLimitsClient
	SystemReport                             *SystemReportClient
	SystemUserTokenCheckout                  *SystemUserTokenCheckoutClient
	TaskJournal                              *TaskJournalClient
	TechSupport                              *TechSupportClient
	TechSupportMessage                       *TechSupportMessageClient
	TechSupportProfile                       *TechSupportProfileClient
	Tenant                                   *TenantClient
	TenantBinding                            *TenantBindingClient
	TenantSystemConfiguration                *TenantSystemConfigurationClient
	TestSeDatastoreLevel1                    *TestSeDatastoreLevel1Client
	TestSeDatastoreLevel2                    *TestSeDatastoreLevel2Client
	TestSeDatastoreLevel3                    *TestSeDatastoreLevel3Client
	TrafficCloneProfile                      *TrafficCloneProfileClient
	TrustedHostProfile                       *TrustedHostProfileClient
	UIErrorAck                               *UIErrorAckClient
	UpgradeControllerParams                  *UpgradeControllerParamsClient
	UpgradeProfile                           *UpgradeProfileClient
	UpgradeSeGroupParams                     *UpgradeSeGroupParamsClient
	UpgradeStatusInfo                        *UpgradeStatusInfoClient
	UpgradeStatusSummary                     *UpgradeStatusSummaryClient
	UpgradeSystemParams                      *UpgradeSystemParamsClient
	User                                     *UserClient
	UserAccountProfile                       *UserAccountProfileClient
	UserActivity                             *UserActivityClient
	UserPreferences                          *UserPreferencesClient
	UserTenantListResponse                   *UserTenantListResponseClient
	UserTokenCheckout                        *UserTokenCheckoutClient
	VCenterServer                            *VCenterServerClient
	VIDCInfo                                 *VIDCInfoClient
	VIMgrClusterRuntime                      *VIMgrClusterRuntimeClient
	VIMgrHostRuntime                         *VIMgrHostRuntimeClient
	VIMgrNWRuntime                           *VIMgrNWRuntimeClient
	VIMgrSEVMRuntime                         *VIMgrSEVMRuntimeClient
	VIMgrVMRuntime                           *VIMgrVMRuntimeClient
	VIMgrVcenterRuntime                      *VIMgrVcenterRuntimeClient
	VIPGNameInfo                             *VIPGNameInfoClient
	VSDataScriptSet                          *VSDataScriptSetClient
	VirtualService                           *VirtualServiceClient
	VrfContext                               *VrfContextClient
	VsGs                                     *VsGsClient
	VsInventory                              *VsInventoryClient
	VsVip                                    *VsVipClient
	VsvipInventory                           *VsvipInventoryClient
	WafApplicationSignatureProvider          *WafApplicationSignatureProviderClient
	WafCRS                                   *WafCRSClient
	WafPolicy                                *WafPolicyClient
	WafPolicyPSMGroup                        *WafPolicyPSMGroupClient
	WafPolicyPSMGroupInventory               *WafPolicyPSMGroupInventoryClient
	WafProfile                               *WafProfileClient
	WebappUT                                 *WebappUTClient
	Webhook                                  *WebhookClient
}

// NewAviClient initiates an AviSession and returns an AviClient wrapping that session
func NewAviClient(host string, username string, options ...func(*session.AviSession) error) (*AviClient, error) {
	aviClient := AviClient{}
	aviSession, err := session.NewAviSession(host, username, options...)
	if err != nil {
		return &aviClient, err
	}
	aviClient.AviSession = aviSession
	aviClient.ALBServicesAssetResponse = NewALBServicesAssetResponseClient(aviSession)
	aviClient.ALBServicesConfig = NewALBServicesConfigClient(aviSession)
	aviClient.ALBServicesFileDownload = NewALBServicesFileDownloadClient(aviSession)
	aviClient.ALBServicesFileUpload = NewALBServicesFileUploadClient(aviSession)
	aviClient.ALBServicesJob = NewALBServicesJobClient(aviSession)
	aviClient.ALBServicesLogin = NewALBServicesLoginClient(aviSession)
	aviClient.ALBServicesStatus = NewALBServicesStatusClient(aviSession)
	aviClient.APIPath = NewAPIPathClient(aviSession)
	aviClient.APIPolicy = NewAPIPolicyClient(aviSession)
	aviClient.APIPromotionRequest = NewAPIPromotionRequestClient(aviSession)
	aviClient.APIRateLimitProfile = NewAPIRateLimitProfileClient(aviSession)
	aviClient.APISchema = NewAPISchemaClient(aviSession)
	aviClient.APISpecGenerate = NewAPISpecGenerateClient(aviSession)
	aviClient.APIViolationCorrectionInteractiveRequest = NewAPIViolationCorrectionInteractiveRequestClient(aviSession)
	aviClient.ActionGroupConfig = NewActionGroupConfigClient(aviSession)
	aviClient.AkoAmkoCluster = NewAkoAmkoClusterClient(aviSession)
	aviClient.AkoAmkoClusterInventory = NewAkoAmkoClusterInventoryClient(aviSession)
	aviClient.Alert = NewAlertClient(aviSession)
	aviClient.AlertConfig = NewAlertConfigClient(aviSession)
	aviClient.AlertCount = NewAlertCountClient(aviSession)
	aviClient.AlertEmailConfig = NewAlertEmailConfigClient(aviSession)
	aviClient.AlertObjectList = NewAlertObjectListClient(aviSession)
	aviClient.AlertScriptConfig = NewAlertScriptConfigClient(aviSession)
	aviClient.AlertSyslogConfig = NewAlertSyslogConfigClient(aviSession)
	aviClient.AnalyticsProfile = NewAnalyticsProfileClient(aviSession)
	aviClient.Application = NewApplicationClient(aviSession)
	aviClient.ApplicationInsightsPolicy = NewApplicationInsightsPolicyClient(aviSession)
	aviClient.ApplicationPersistenceProfile = NewApplicationPersistenceProfileClient(aviSession)
	aviClient.ApplicationProfile = NewApplicationProfileClient(aviSession)
	aviClient.AuthMappingProfile = NewAuthMappingProfileClient(aviSession)
	aviClient.AuthProfile = NewAuthProfileClient(aviSession)
	aviClient.AuthTokenCreateResponse = NewAuthTokenCreateResponseClient(aviSession)
	aviClient.AutoScaleLaunchConfig = NewAutoScaleLaunchConfigClient(aviSession)
	aviClient.AvailabilityZone = NewAvailabilityZoneClient(aviSession)
	aviClient.Backup = NewBackupClient(aviSession)
	aviClient.BackupConfiguration = NewBackupConfigurationClient(aviSession)
	aviClient.BotConfigConsolidator = NewBotConfigConsolidatorClient(aviSession)
	aviClient.BotDetectionPolicy = NewBotDetectionPolicyClient(aviSession)
	aviClient.BotIPReputationTypeMapping = NewBotIPReputationTypeMappingClient(aviSession)
	aviClient.BotMapping = NewBotMappingClient(aviSession)
	aviClient.CSRFPolicy = NewCSRFPolicyClient(aviSession)
	aviClient.CertJwtStore = NewCertJwtStoreClient(aviSession)
	aviClient.CertificateManagementProfile = NewCertificateManagementProfileClient(aviSession)
	aviClient.ChangelogResponse = NewChangelogResponseClient(aviSession)
	aviClient.CheckPasswordResponse = NewCheckPasswordResponseClient(aviSession)
	aviClient.ClfProfile = NewClfProfileClient(aviSession)
	aviClient.Cloud = NewCloudClient(aviSession)
	aviClient.CloudConnectorUser = NewCloudConnectorUserClient(aviSession)
	aviClient.CloudInventory = NewCloudInventoryClient(aviSession)
	aviClient.CloudLicenseSubscribeResult = NewCloudLicenseSubscribeResultClient(aviSession)
	aviClient.CloudProperties = NewCloudPropertiesClient(aviSession)
	aviClient.CloudRuntime = NewCloudRuntimeClient(aviSession)
	aviClient.Cluster = NewClusterClient(aviSession)
	aviClient.ClusterCloudDetails = NewClusterCloudDetailsClient(aviSession)
	aviClient.ConfigExportBundleInfo = NewConfigExportBundleInfoClient(aviSession)
	aviClient.ControllerBannerList = NewControllerBannerListClient(aviSession)
	aviClient.ControllerInventoryResponse = NewControllerInventoryResponseClient(aviSession)
	aviClient.ControllerLicense = NewControllerLicenseClient(aviSession)
	aviClient.ControllerPortalRegistration = NewControllerPortalRegistrationClient(aviSession)
	aviClient.ControllerProperties = NewControllerPropertiesClient(aviSession)
	aviClient.ControllerSite = NewControllerSiteClient(aviSession)
	aviClient.ControllerVersion = NewControllerVersionClient(aviSession)
	aviClient.CustomIPAMDNSProfile = NewCustomIPAMDNSProfileClient(aviSession)
	aviClient.DNSLookupResult = NewDNSLookupResultClient(aviSession)
	aviClient.DNSPolicy = NewDNSPolicyClient(aviSession)
	aviClient.DebugController = NewDebugControllerClient(aviSession)
	aviClient.DebugServiceEngine = NewDebugServiceEngineClient(aviSession)
	aviClient.DebugVirtualService = NewDebugVirtualServiceClient(aviSession)
	aviClient.DefaultValuesAugmentation = NewDefaultValuesAugmentationClient(aviSession)
	aviClient.DynamicDNSRecord = NewDynamicDNSRecordClient(aviSession)
	aviClient.ErrorPageBody = NewErrorPageBodyClient(aviSession)
	aviClient.ErrorPageProfile = NewErrorPageProfileClient(aviSession)
	aviClient.EventGenerateRequest = NewEventGenerateRequestClient(aviSession)
	aviClient.EventLog = NewEventLogClient(aviSession)
	aviClient.FileObject = NewFileObjectClient(aviSession)
	aviClient.FileServiceIPAMDNSScriptUploadAck = NewFileServiceIPAMDNSScriptUploadAckClient(aviSession)
	aviClient.FileServiceListing = NewFileServiceListingClient(aviSession)
	aviClient.Generic = NewGenericClient(aviSession)
	aviClient.GeoDB = NewGeoDBClient(aviSession)
	aviClient.Gslb = NewGslbClient(aviSession)
	aviClient.GslbCRMRuntime = NewGslbCRMRuntimeClient(aviSession)
	aviClient.GslbFileServiceUploadAck = NewGslbFileServiceUploadAckClient(aviSession)
	aviClient.GslbGeoDbProfile = NewGslbGeoDbProfileClient(aviSession)
	aviClient.GslbHSMRuntime = NewGslbHSMRuntimeClient(aviSession)
	aviClient.GslbInventory = NewGslbInventoryClient(aviSession)
	aviClient.GslbSMRuntime = NewGslbSMRuntimeClient(aviSession)
	aviClient.GslbService = NewGslbServiceClient(aviSession)
	aviClient.GslbServiceInventory = NewGslbServiceInventoryClient(aviSession)
	aviClient.GslbSiteOps = NewGslbSiteOpsClient(aviSession)
	aviClient.HTTPPolicySet = NewHTTPPolicySetClient(aviSession)
	aviClient.HardwareSecurityModuleGroup = NewHardwareSecurityModuleGroupClient(aviSession)
	aviClient.HealthMonitor = NewHealthMonitorClient(aviSession)
	aviClient.IPAMDNSProviderProfile = NewIPAMDNSProviderProfileClient(aviSession)
	aviClient.IPAddrGroup = NewIPAddrGroupClient(aviSession)
	aviClient.IPPropertiesResponse = NewIPPropertiesResponseClient(aviSession)
	aviClient.IPReputationDB = NewIPReputationDBClient(aviSession)
	aviClient.IcapProfile = NewIcapProfileClient(aviSession)
	aviClient.Image = NewImageClient(aviSession)
	aviClient.ImageInventory = NewImageInventoryClient(aviSession)
	aviClient.ImageRawInventoryResponse = NewImageRawInventoryResponseClient(aviSession)
	aviClient.InitialData = NewInitialDataClient(aviSession)
	aviClient.InventoryFaultConfig = NewInventoryFaultConfigClient(aviSession)
	aviClient.InventoryMapResponse = NewInventoryMapResponseClient(aviSession)
	aviClient.JWTServerProfile = NewJWTServerProfileClient(aviSession)
	aviClient.JobEntry = NewJobEntryClient(aviSession)
	aviClient.L4PolicySet = NewL4PolicySetClient(aviSession)
	aviClient.LabelGroup = NewLabelGroupClient(aviSession)
	aviClient.LabelProfile = NewLabelProfileClient(aviSession)
	aviClient.LicenseLedgerDetails = NewLicenseLedgerDetailsClient(aviSession)
	aviClient.LicenseStateResponse = NewLicenseStateResponseClient(aviSession)
	aviClient.LicenseStatus = NewLicenseStatusClient(aviSession)
	aviClient.LicenseSummary = NewLicenseSummaryClient(aviSession)
	aviClient.LicenseUsageInfo = NewLicenseUsageInfoClient(aviSession)
	aviClient.LicensingActionResult = NewLicensingActionResultClient(aviSession)
	aviClient.LicensingSerialKeyRequest = NewLicensingSerialKeyRequestClient(aviSession)
	aviClient.LocalWorkerFdsVersion = NewLocalWorkerFdsVersionClient(aviSession)
	aviClient.LogControllerMapping = NewLogControllerMappingClient(aviSession)
	aviClient.MemoryBalancerRequest = NewMemoryBalancerRequestClient(aviSession)
	aviClient.MicroService = NewMicroServiceClient(aviSession)
	aviClient.MicroServiceGroup = NewMicroServiceGroupClient(aviSession)
	aviClient.NatPolicy = NewNatPolicyClient(aviSession)
	aviClient.Network = NewNetworkClient(aviSession)
	aviClient.NetworkInventory = NewNetworkInventoryClient(aviSession)
	aviClient.NetworkProfile = NewNetworkProfileClient(aviSession)
	aviClient.NetworkRuntime = NewNetworkRuntimeClient(aviSession)
	aviClient.NetworkSecurityPolicy = NewNetworkSecurityPolicyClient(aviSession)
	aviClient.NetworkService = NewNetworkServiceClient(aviSession)
	aviClient.NetworkSubnetList = NewNetworkSubnetListClient(aviSession)
	aviClient.NsxtSegmentRuntime = NewNsxtSegmentRuntimeClient(aviSession)
	aviClient.OAuth2ClientCredentials = NewOAuth2ClientCredentialsClient(aviSession)
	aviClient.ObjectGraphList = NewObjectGraphListClient(aviSession)
	aviClient.PKIProfile = NewPKIProfileClient(aviSession)
	aviClient.PatchControllerParams = NewPatchControllerParamsClient(aviSession)
	aviClient.PatchSeGroupParams = NewPatchSeGroupParamsClient(aviSession)
	aviClient.PatchSystemParams = NewPatchSystemParamsClient(aviSession)
	aviClient.Pool = NewPoolClient(aviSession)
	aviClient.PoolGroup = NewPoolGroupClient(aviSession)
	aviClient.PoolGroupDeploymentPolicy = NewPoolGroupDeploymentPolicyClient(aviSession)
	aviClient.PoolGroupInventory = NewPoolGroupInventoryClient(aviSession)
	aviClient.PoolInventory = NewPoolInventoryClient(aviSession)
	aviClient.PoolInventoryServerList = NewPoolInventoryServerListClient(aviSession)
	aviClient.PositiveSecurityPolicy = NewPositiveSecurityPolicyClient(aviSession)
	aviClient.PriorityLabels = NewPriorityLabelsClient(aviSession)
	aviClient.ProtocolParser = NewProtocolParserClient(aviSession)
	aviClient.RateLimitConfiguration = NewRateLimitConfigurationClient(aviSession)
	aviClient.RefreshSessionResponse = NewRefreshSessionResponseClient(aviSession)
	aviClient.Report = NewReportClient(aviSession)
	aviClient.ReportProfile = NewReportProfileClient(aviSession)
	aviClient.RestoreParams = NewRestoreParamsClient(aviSession)
	aviClient.ResumeSeGroupParams = NewResumeSeGroupParamsClient(aviSession)
	aviClient.RetentionPolicy = NewRetentionPolicyClient(aviSession)
	aviClient.Role = NewRoleClient(aviSession)
	aviClient.RollbackControllerParams = NewRollbackControllerParamsClient(aviSession)
	aviClient.RollbackPatchControllerParams = NewRollbackPatchControllerParamsClient(aviSession)
	aviClient.RollbackPatchSeGroupParams = NewRollbackPatchSeGroupParamsClient(aviSession)
	aviClient.RollbackPatchSystemParams = NewRollbackPatchSystemParamsClient(aviSession)
	aviClient.RollbackSeGroupParams = NewRollbackSeGroupParamsClient(aviSession)
	aviClient.RollbackSystemParams = NewRollbackSystemParamsClient(aviSession)
	aviClient.SCPoolServerStateInfo = NewSCPoolServerStateInfoClient(aviSession)
	aviClient.SCVsStateInfo = NewSCVsStateInfoClient(aviSession)
	aviClient.SSLKeyAndCertificate = NewSSLKeyAndCertificateClient(aviSession)
	aviClient.SSLProfile = NewSSLProfileClient(aviSession)
	aviClient.SSOPolicy = NewSSOPolicyClient(aviSession)
	aviClient.Scheduler = NewSchedulerClient(aviSession)
	aviClient.SeGroupResumeParams = NewSeGroupResumeParamsClient(aviSession)
	aviClient.SeGroupVersion = NewSeGroupVersionClient(aviSession)
	aviClient.SeProperties = NewSePropertiesClient(aviSession)
	aviClient.SeVersion = NewSeVersionClient(aviSession)
	aviClient.SecureChannelAvailableLocalIPs = NewSecureChannelAvailableLocalIPsClient(aviSession)
	aviClient.SecureChannelMapping = NewSecureChannelMappingClient(aviSession)
	aviClient.SecureChannelToken = NewSecureChannelTokenClient(aviSession)
	aviClient.SecurityManagerData = NewSecurityManagerDataClient(aviSession)
	aviClient.SecurityPolicy = NewSecurityPolicyClient(aviSession)
	aviClient.ServerAutoScalePolicy = NewServerAutoScalePolicyClient(aviSession)
	aviClient.ServiceAuthProfile = NewServiceAuthProfileClient(aviSession)
	aviClient.ServiceEngine = NewServiceEngineClient(aviSession)
	aviClient.ServiceEngineGroup = NewServiceEngineGroupClient(aviSession)
	aviClient.ServiceEngineGroupInventory = NewServiceEngineGroupInventoryClient(aviSession)
	aviClient.ServiceEngineInventory = NewServiceEngineInventoryClient(aviSession)
	aviClient.SessionKeyForwarder = NewSessionKeyForwarderClient(aviSession)
	aviClient.SiteVersion = NewSiteVersionClient(aviSession)
	aviClient.SnmpTrapProfile = NewSnmpTrapProfileClient(aviSession)
	aviClient.SspInstance = NewSspInstanceClient(aviSession)
	aviClient.StatediffOperation = NewStatediffOperationClient(aviSession)
	aviClient.StatediffSnapshot = NewStatediffSnapshotClient(aviSession)
	aviClient.StringGroup = NewStringGroupClient(aviSession)
	aviClient.SwitchToTenantResponse = NewSwitchToTenantResponseClient(aviSession)
	aviClient.SystemConfiguration = NewSystemConfigurationClient(aviSession)
	aviClient.SystemConfigurationComplianceMode = NewSystemConfigurationComplianceModeClient(aviSession)
	aviClient.SystemLimits = NewSystemLimitsClient(aviSession)
	aviClient.SystemReport = NewSystemReportClient(aviSession)
	aviClient.SystemUserTokenCheckout = NewSystemUserTokenCheckoutClient(aviSession)
	aviClient.TaskJournal = NewTaskJournalClient(aviSession)
	aviClient.TechSupport = NewTechSupportClient(aviSession)
	aviClient.TechSupportMessage = NewTechSupportMessageClient(aviSession)
	aviClient.TechSupportProfile = NewTechSupportProfileClient(aviSession)
	aviClient.Tenant = NewTenantClient(aviSession)
	aviClient.TenantBinding = NewTenantBindingClient(aviSession)
	aviClient.TenantSystemConfiguration = NewTenantSystemConfigurationClient(aviSession)
	aviClient.TestSeDatastoreLevel1 = NewTestSeDatastoreLevel1Client(aviSession)
	aviClient.TestSeDatastoreLevel2 = NewTestSeDatastoreLevel2Client(aviSession)
	aviClient.TestSeDatastoreLevel3 = NewTestSeDatastoreLevel3Client(aviSession)
	aviClient.TrafficCloneProfile = NewTrafficCloneProfileClient(aviSession)
	aviClient.TrustedHostProfile = NewTrustedHostProfileClient(aviSession)
	aviClient.UIErrorAck = NewUIErrorAckClient(aviSession)
	aviClient.UpgradeControllerParams = NewUpgradeControllerParamsClient(aviSession)
	aviClient.UpgradeProfile = NewUpgradeProfileClient(aviSession)
	aviClient.UpgradeSeGroupParams = NewUpgradeSeGroupParamsClient(aviSession)
	aviClient.UpgradeStatusInfo = NewUpgradeStatusInfoClient(aviSession)
	aviClient.UpgradeStatusSummary = NewUpgradeStatusSummaryClient(aviSession)
	aviClient.UpgradeSystemParams = NewUpgradeSystemParamsClient(aviSession)
	aviClient.User = NewUserClient(aviSession)
	aviClient.UserAccountProfile = NewUserAccountProfileClient(aviSession)
	aviClient.UserActivity = NewUserActivityClient(aviSession)
	aviClient.UserPreferences = NewUserPreferencesClient(aviSession)
	aviClient.UserTenantListResponse = NewUserTenantListResponseClient(aviSession)
	aviClient.UserTokenCheckout = NewUserTokenCheckoutClient(aviSession)
	aviClient.VCenterServer = NewVCenterServerClient(aviSession)
	aviClient.VIDCInfo = NewVIDCInfoClient(aviSession)
	aviClient.VIMgrClusterRuntime = NewVIMgrClusterRuntimeClient(aviSession)
	aviClient.VIMgrHostRuntime = NewVIMgrHostRuntimeClient(aviSession)
	aviClient.VIMgrNWRuntime = NewVIMgrNWRuntimeClient(aviSession)
	aviClient.VIMgrSEVMRuntime = NewVIMgrSEVMRuntimeClient(aviSession)
	aviClient.VIMgrVMRuntime = NewVIMgrVMRuntimeClient(aviSession)
	aviClient.VIMgrVcenterRuntime = NewVIMgrVcenterRuntimeClient(aviSession)
	aviClient.VIPGNameInfo = NewVIPGNameInfoClient(aviSession)
	aviClient.VSDataScriptSet = NewVSDataScriptSetClient(aviSession)
	aviClient.VirtualService = NewVirtualServiceClient(aviSession)
	aviClient.VrfContext = NewVrfContextClient(aviSession)
	aviClient.VsGs = NewVsGsClient(aviSession)
	aviClient.VsInventory = NewVsInventoryClient(aviSession)
	aviClient.VsVip = NewVsVipClient(aviSession)
	aviClient.VsvipInventory = NewVsvipInventoryClient(aviSession)
	aviClient.WafApplicationSignatureProvider = NewWafApplicationSignatureProviderClient(aviSession)
	aviClient.WafCRS = NewWafCRSClient(aviSession)
	aviClient.WafPolicy = NewWafPolicyClient(aviSession)
	aviClient.WafPolicyPSMGroup = NewWafPolicyPSMGroupClient(aviSession)
	aviClient.WafPolicyPSMGroupInventory = NewWafPolicyPSMGroupInventoryClient(aviSession)
	aviClient.WafProfile = NewWafProfileClient(aviSession)
	aviClient.WebappUT = NewWebappUTClient(aviSession)
	aviClient.Webhook = NewWebhookClient(aviSession)
	return &aviClient, nil
}
