/*
 * Copyright 2021 VMware, Inc.
 * SPDX-License-Identifier: Apache License 2.0
 */

package com.vmware.avi.sdk.model;

import java.util.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * The ControllerProperties is a POJO class extends AviRestResource that used for creating
 * ControllerProperties.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ControllerProperties extends AviRestResource  {
    @JsonProperty("alert_manager_use_evms")
    private Boolean alertManagerUseEvms = true;

    @JsonProperty("allow_admin_network_updates")
    private Boolean allowAdminNetworkUpdates = false;

    @JsonProperty("allow_ip_forwarding")
    private Boolean allowIpForwarding = false;

    @JsonProperty("allow_unauthenticated_apis")
    private Boolean allowUnauthenticatedApis = false;

    @JsonProperty("api_idle_timeout")
    private Integer apiIdleTimeout = 15;

    @JsonProperty("api_perf_logging_threshold")
    private Integer apiPerfLoggingThreshold = 10000;

    @JsonProperty("appviewx_compat_mode")
    private Boolean appviewxCompatMode = false;

    @JsonProperty("archive_retention_framework_period")
    private Integer archiveRetentionFrameworkPeriod = 60;

    @JsonProperty("async_cert_chaining_interval")
    private Integer asyncCertChainingInterval = 2;

    @JsonProperty("async_patch_merge_period")
    private Integer asyncPatchMergePeriod = 0;

    @JsonProperty("async_patch_request_cleanup_duration")
    private Integer asyncPatchRequestCleanupDuration = 60;

    @JsonProperty("attach_ip_retry_interval")
    private Integer attachIpRetryInterval = 360;

    @JsonProperty("attach_ip_retry_limit")
    private Integer attachIpRetryLimit = 4;

    @JsonProperty("cc_user_password_expiry_days")
    private Integer ccUserPasswordExpiryDays = 30;

    @JsonProperty("cc_user_password_rotation_job_period")
    private Integer ccUserPasswordRotationJobPeriod = 24;

    @JsonProperty("cert_rotation_jwt_retention_days")
    private Integer certRotationJwtRetentionDays = 180;

    @JsonProperty("check_vsvip_fqdn_syntax")
    private Boolean checkVsvipFqdnSyntax = true;

    @JsonProperty("cleanup_expired_authtoken_timeout_period")
    private Integer cleanupExpiredAuthtokenTimeoutPeriod = 60;

    @JsonProperty("cleanup_sessions_timeout_period")
    private Integer cleanupSessionsTimeoutPeriod = 60;

    @JsonProperty("clock_skew_config")
    private ClockSkewToleranceConfig clockSkewConfig;

    @JsonProperty("cloud_discovery_interval")
    private Integer cloudDiscoveryInterval = 5;

    @JsonProperty("cloud_reconcile")
    private Boolean cloudReconcile = true;

    @JsonProperty("cloud_reconcile_interval")
    private Integer cloudReconcileInterval = 5;

    @JsonProperty("cluster_ip_gratuitous_arp_period")
    private Integer clusterIpGratuitousArpPeriod = 60;

    @JsonProperty("consistency_check_timeout_period")
    private Integer consistencyCheckTimeoutPeriod = 60;

    @JsonProperty("controller_resource_info_collection_period")
    private Integer controllerResourceInfoCollectionPeriod = 525600;

    @JsonProperty("crashed_se_reboot")
    private Integer crashedSeReboot = 900;

    @JsonProperty("dead_se_detection_timer")
    private Integer deadSeDetectionTimer = 360;

    @JsonProperty("default_minimum_api_timeout")
    private Integer defaultMinimumApiTimeout = 60;

    @JsonProperty("del_offline_se_after_reboot_delay")
    private Integer delOfflineSeAfterRebootDelay = 300;

    @JsonProperty("detach_ip_retry_interval")
    private Integer detachIpRetryInterval = 60;

    @JsonProperty("detach_ip_retry_limit")
    private Integer detachIpRetryLimit = 4;

    @JsonProperty("detach_ip_timeout")
    private Integer detachIpTimeout = 300;

    @JsonProperty("dns_refresh_period")
    private Integer dnsRefreshPeriod = 60;

    @JsonProperty("dummy")
    private Integer dummy;

    @JsonProperty("edit_system_limits")
    private Boolean editSystemLimits = false;

    @JsonProperty("enable_api_sharding")
    private Boolean enableApiSharding = true;

    @JsonProperty("enable_memory_balancer")
    private Boolean enableMemoryBalancer = true;

    @JsonProperty("enable_nsx_streaming_agent")
    private Boolean enableNsxStreamingAgent = true;

    @JsonProperty("enable_per_process_stop")
    private Boolean enablePerProcessStop = false;

    @JsonIgnore
    private Boolean enableResmgrLogCachePrint = false;

    @JsonProperty("enable_streaming_based_nsx_ip_group_sync")
    private Boolean enableStreamingBasedNsxIpGroupSync = true;

    @JsonProperty("event_manager_api_rate_limit_per_min")
    private Integer eventManagerApiRateLimitPerMin = 60;

    @JsonProperty("event_manager_file_modified_ts_filter")
    private Integer eventManagerFileModifiedTsFilter = 180;

    @JsonProperty("event_manager_max_goroutines")
    private Integer eventManagerMaxGoroutines = 8;

    @JsonProperty("event_manager_max_subscribers")
    private Integer eventManagerMaxSubscribers = 5;

    @JsonProperty("event_manager_processing_time_threshold")
    private Integer eventManagerProcessingTimeThreshold = 4;

    @JsonProperty("false_positive_learning_config")
    private FalsePositiveLearningConfig falsePositiveLearningConfig;

    @JsonProperty("fatal_error_lease_time")
    private Integer fatalErrorLeaseTime = 120;

    @JsonProperty("federated_datastore_cleanup_duration")
    private Integer federatedDatastoreCleanupDuration = 120;

    @JsonProperty("file_object_cleanup_period")
    private Integer fileObjectCleanupPeriod = 1440;

    @JsonProperty("fileobject_max_file_versions")
    private Integer fileobjectMaxFileVersions = 3;

    @JsonProperty("gslb_fileobject_max_version_count")
    private Integer gslbFileobjectMaxVersionCount = 3;

    @JsonProperty("gslb_purge_batch_size")
    private Integer gslbPurgeBatchSize = 1000;

    @JsonProperty("gslb_purge_sleep_time_ms")
    private Integer gslbPurgeSleepTimeMs = 50;

    @JsonProperty("ignore_vrf_in_networksubnetlist")
    private Boolean ignoreVrfInNetworksubnetlist = false;

    @JsonProperty("ipgls_client_cache_size")
    private Integer ipglsClientCacheSize = 10000;

    @JsonProperty("ipgls_client_cache_ttl_minutes")
    private Integer ipglsClientCacheTtlMinutes = 5;

    @JsonProperty("log_records_allocated_size")
    private Integer logRecordsAllocatedSize;

    @JsonProperty("log_records_allocation_percentage_for_events")
    private Integer logRecordsAllocationPercentageForEvents = 50;

    @JsonProperty("log_records_cleanup_target_percentage")
    private Integer logRecordsCleanupTargetPercentage = 90;

    @JsonProperty("log_records_frequent_cleanup_event_generation_threshold")
    private Integer logRecordsFrequentCleanupEventGenerationThreshold = 2;

    @JsonProperty("log_records_purge_interval")
    private Integer logRecordsPurgeInterval = 300;

    @JsonProperty("max_dead_se_in_grp")
    private Integer maxDeadSeInGrp = 1;

    @JsonProperty("max_pcap_per_tenant")
    private Integer maxPcapPerTenant = 4;

    @JsonProperty("max_se_spawn_interval_delay")
    private Integer maxSeSpawnIntervalDelay = 1800;

    @JsonProperty("max_seq_attach_ip_failures")
    private Integer maxSeqAttachIpFailures = 3;

    @JsonProperty("max_seq_vnic_failures")
    private Integer maxSeqVnicFailures = 3;

    @JsonProperty("max_threads_cc_vip_bg_worker")
    private Integer maxThreadsCcVipBgWorker = 20;

    @JsonProperty("oauth2_client_secret_rotation_policy")
    private OAuth2ClientSecretRotationPolicy oauth2ClientSecretRotationPolicy;

    @JsonProperty("oidc_controller_client_secret_job_period")
    private Integer oidcControllerClientSecretJobPeriod = 24;

    @JsonProperty("permission_scoped_shared_admin_networks")
    private Boolean permissionScopedSharedAdminNetworks = false;

    @JsonProperty("persistence_key_rotate_period")
    private Integer persistenceKeyRotatePeriod = 0;

    @JsonProperty("portal_request_burst_limit")
    private Integer portalRequestBurstLimit = 0;

    @JsonProperty("portal_request_rate_limit")
    private Integer portalRequestRateLimit = 0;

    @JsonProperty("portal_token")
    private String portalToken;

    @JsonProperty("postgres_vacuum_period")
    private Integer postgresVacuumPeriod = 20160;

    @JsonProperty("process_locked_useraccounts_timeout_period")
    private Integer processLockedUseraccountsTimeoutPeriod = 1;

    @JsonProperty("process_pki_profile_timeout_period")
    private Integer processPkiProfileTimeoutPeriod = 1440;

    @JsonProperty("promoted_log_fields")
    private PromotedLogFields promotedLogFields;

    @JsonProperty("query_host_fail")
    private Integer queryHostFail = 180;

    @JsonProperty("resmgr_log_caching_period")
    private Integer resmgrLogCachingPeriod = 21600;

    @JsonProperty("restrict_cloud_read_access")
    private Boolean restrictCloudReadAccess = false;

    @JsonProperty("safenet_hsm_version")
    private String safenetHsmVersion;

    @JsonProperty("se_create_timeout")
    private Integer seCreateTimeout = 900;

    @JsonProperty("se_failover_attempt_interval")
    private Integer seFailoverAttemptInterval = 300;

    @JsonProperty("se_from_marketplace")
    private String seFromMarketplace = "IMAGE_SE";

    @JsonProperty("se_offline_del")
    private Integer seOfflineDel = 172000;

    @JsonProperty("se_spawn_retry_interval")
    private Integer seSpawnRetryInterval = 300;

    @JsonProperty("se_upgrade_flow_cleanup_timeout")
    private Integer seUpgradeFlowCleanupTimeout = 90;

    @JsonProperty("se_vnic_cooldown")
    private Integer seVnicCooldown = 120;

    @JsonProperty("se_vnic_gc_wait_time")
    private Integer seVnicGcWaitTime = 300;

    @JsonProperty("secure_channel_cleanup_timeout")
    private Integer secureChannelCleanupTimeout = 60;

    @JsonProperty("secure_channel_controller_token_timeout")
    private Integer secureChannelControllerTokenTimeout = 60;

    @JsonProperty("secure_channel_se_token_timeout")
    private Integer secureChannelSeTokenTimeout = 60;

    @JsonProperty("shared_ssl_certificates")
    private Boolean sharedSslCertificates = false;

    @JsonProperty("skip_beego_perf_collection")
    private Boolean skipBeegoPerfCollection = true;

    @JsonProperty("soft_min_mem_per_se_limit")
    private Integer softMinMemPerSeLimit = 1900;

    @JsonProperty("ssl_certificate_expiry_warning_days")
    private List<Integer> sslCertificateExpiryWarningDays;

    @JsonProperty("statecache_properties")
    private SCProperties statecacheProperties;

    @JsonProperty("telemetry_interval")
    private Integer telemetryInterval = 1440;

    @JsonProperty("unresponsive_se_reboot")
    private Integer unresponsiveSeReboot = 300;

    @JsonProperty("update_dns_entry_retry_limit")
    private Integer updateDnsEntryRetryLimit = 3;

    @JsonProperty("update_dns_entry_timeout")
    private Integer updateDnsEntryTimeout = 120;

    @JsonProperty("upgrade_dns_ttl")
    private Integer upgradeDnsTtl = 5;

    @JsonProperty("upgrade_se_per_vs_scale_ops_txn_time")
    private Integer upgradeSePerVsScaleOpsTxnTime = 3;

    @JsonProperty("url")
    private String url = "url";

    @JsonProperty("user_agent_cache_config")
    private UserAgentCacheConfig userAgentCacheConfig;

    @JsonProperty("uuid")
    private String uuid;

    @JsonProperty("vnic_op_fail_time")
    private Integer vnicOpFailTime = 180;

    @JsonProperty("vs_awaiting_se_timeout")
    private Integer vsAwaitingSeTimeout = 60;

    @JsonProperty("vs_key_rotate_period")
    private Integer vsKeyRotatePeriod = 360;

    @JsonProperty("vs_scaleout_ready_check_interval")
    private Integer vsScaleoutReadyCheckInterval = 60;

    @JsonProperty("vs_se_attach_ip_fail")
    private Integer vsSeAttachIpFail = 600;

    @JsonProperty("vs_se_bootup_fail")
    private Integer vsSeBootupFail = 480;

    @JsonProperty("vs_se_bootup_fail_patch")
    private Integer vsSeBootupFailPatch = 600;

    @JsonProperty("vs_se_create_fail")
    private Integer vsSeCreateFail = 1500;

    @JsonProperty("vs_se_license_reservation_fail")
    private Integer vsSeLicenseReservationFail = 30;

    @JsonProperty("vs_se_ping_fail")
    private Integer vsSePingFail = 60;

    @JsonProperty("vs_se_vnic_fail")
    private Integer vsSeVnicFail = 300;

    @JsonProperty("vs_se_vnic_ip_fail")
    private Integer vsSeVnicIpFail = 120;

    @JsonProperty("vsphere_ha_detection_timeout")
    private Integer vsphereHaDetectionTimeout = 120;

    @JsonProperty("vsphere_ha_recovery_timeout")
    private Integer vsphereHaRecoveryTimeout = 480;

    @JsonProperty("vsphere_ha_timer_interval")
    private Integer vsphereHaTimerInterval = 20;

    @JsonProperty("warmstart_se_reconnect_wait_time")
    private Integer warmstartSeReconnectWaitTime = 480;

    @JsonProperty("warmstart_vs_resync_wait_time")
    private Integer warmstartVsResyncWaitTime = 300;



    /**
     * This is the getter method this will return the attribute value.
     * Enable to use event manager as source of eventsdisable to use log manager as source of events.
     * Field introduced in 30.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @return alertManagerUseEvms
     */
    public Boolean getAlertManagerUseEvms() {
        return alertManagerUseEvms;
    }

    /**
     * This is the setter method to the attribute.
     * Enable to use event manager as source of eventsdisable to use log manager as source of events.
     * Field introduced in 30.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @param alertManagerUseEvms set the alertManagerUseEvms.
     */
    public void setAlertManagerUseEvms(Boolean  alertManagerUseEvms) {
        this.alertManagerUseEvms = alertManagerUseEvms;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Allow non-admin tenants to update admin vrfcontext and network objects.
     * Field introduced in 18.2.7, 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @return allowAdminNetworkUpdates
     */
    public Boolean getAllowAdminNetworkUpdates() {
        return allowAdminNetworkUpdates;
    }

    /**
     * This is the setter method to the attribute.
     * Allow non-admin tenants to update admin vrfcontext and network objects.
     * Field introduced in 18.2.7, 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @param allowAdminNetworkUpdates set the allowAdminNetworkUpdates.
     */
    public void setAllowAdminNetworkUpdates(Boolean  allowAdminNetworkUpdates) {
        this.allowAdminNetworkUpdates = allowAdminNetworkUpdates;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Field introduced in 17.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @return allowIpForwarding
     */
    public Boolean getAllowIpForwarding() {
        return allowIpForwarding;
    }

    /**
     * This is the setter method to the attribute.
     * Field introduced in 17.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @param allowIpForwarding set the allowIpForwarding.
     */
    public void setAllowIpForwarding(Boolean  allowIpForwarding) {
        this.allowIpForwarding = allowIpForwarding;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Allow unauthenticated access for special apis.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @return allowUnauthenticatedApis
     */
    public Boolean getAllowUnauthenticatedApis() {
        return allowUnauthenticatedApis;
    }

    /**
     * This is the setter method to the attribute.
     * Allow unauthenticated access for special apis.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @param allowUnauthenticatedApis set the allowUnauthenticatedApis.
     */
    public void setAllowUnauthenticatedApis(Boolean  allowUnauthenticatedApis) {
        this.allowUnauthenticatedApis = allowUnauthenticatedApis;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Allowed values are 0-1440.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 15.
     * @return apiIdleTimeout
     */
    public Integer getApiIdleTimeout() {
        return apiIdleTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Allowed values are 0-1440.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 15.
     * @param apiIdleTimeout set the apiIdleTimeout.
     */
    public void setApiIdleTimeout(Integer  apiIdleTimeout) {
        this.apiIdleTimeout = apiIdleTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Threshold to log request timing in portal_performance.log and server-timing response header.
     * Any stage taking longer than 1% of the threshold will be included in the server-timing header.
     * Field introduced in 18.1.4, 18.2.1.
     * Unit is milliseconds.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 10000.
     * @return apiPerfLoggingThreshold
     */
    public Integer getApiPerfLoggingThreshold() {
        return apiPerfLoggingThreshold;
    }

    /**
     * This is the setter method to the attribute.
     * Threshold to log request timing in portal_performance.log and server-timing response header.
     * Any stage taking longer than 1% of the threshold will be included in the server-timing header.
     * Field introduced in 18.1.4, 18.2.1.
     * Unit is milliseconds.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 10000.
     * @param apiPerfLoggingThreshold set the apiPerfLoggingThreshold.
     */
    public void setApiPerfLoggingThreshold(Integer  apiPerfLoggingThreshold) {
        this.apiPerfLoggingThreshold = apiPerfLoggingThreshold;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Export configuration in appviewx compatibility mode.
     * Field introduced in 17.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @return appviewxCompatMode
     */
    public Boolean getAppviewxCompatMode() {
        return appviewxCompatMode;
    }

    /**
     * This is the setter method to the attribute.
     * Export configuration in appviewx compatibility mode.
     * Field introduced in 17.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @param appviewxCompatMode set the appviewxCompatMode.
     */
    public void setAppviewxCompatMode(Boolean  appviewxCompatMode) {
        this.appviewxCompatMode = appviewxCompatMode;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for archive and retention framework job.
     * Allowed values are 1-240.
     * Field introduced in 31.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return archiveRetentionFrameworkPeriod
     */
    public Integer getArchiveRetentionFrameworkPeriod() {
        return archiveRetentionFrameworkPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for archive and retention framework job.
     * Allowed values are 1-240.
     * Field introduced in 31.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param archiveRetentionFrameworkPeriod set the archiveRetentionFrameworkPeriod.
     */
    public void setArchiveRetentionFrameworkPeriod(Integer  archiveRetentionFrameworkPeriod) {
        this.archiveRetentionFrameworkPeriod = archiveRetentionFrameworkPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Time in seconds to wait before starting async certificate chaining.
     * Allowed values are 0-120.
     * Field introduced in 31.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 2.
     * @return asyncCertChainingInterval
     */
    public Integer getAsyncCertChainingInterval() {
        return asyncCertChainingInterval;
    }

    /**
     * This is the setter method to the attribute.
     * Time in seconds to wait before starting async certificate chaining.
     * Allowed values are 0-120.
     * Field introduced in 31.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 2.
     * @param asyncCertChainingInterval set the asyncCertChainingInterval.
     */
    public void setAsyncCertChainingInterval(Integer  asyncCertChainingInterval) {
        this.asyncCertChainingInterval = asyncCertChainingInterval;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for which asynchronous patch requests are queued.
     * Allowed values are 30-120.
     * Special values are 0 - deactivated.
     * Field introduced in 18.2.11, 20.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 0.
     * @return asyncPatchMergePeriod
     */
    public Integer getAsyncPatchMergePeriod() {
        return asyncPatchMergePeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for which asynchronous patch requests are queued.
     * Allowed values are 30-120.
     * Special values are 0 - deactivated.
     * Field introduced in 18.2.11, 20.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 0.
     * @param asyncPatchMergePeriod set the asyncPatchMergePeriod.
     */
    public void setAsyncPatchMergePeriod(Integer  asyncPatchMergePeriod) {
        this.asyncPatchMergePeriod = asyncPatchMergePeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Duration for which asynchronous patch requests should be kept, after being marked as success or fail.
     * Allowed values are 5-120.
     * Field introduced in 18.2.11, 20.1.3.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return asyncPatchRequestCleanupDuration
     */
    public Integer getAsyncPatchRequestCleanupDuration() {
        return asyncPatchRequestCleanupDuration;
    }

    /**
     * This is the setter method to the attribute.
     * Duration for which asynchronous patch requests should be kept, after being marked as success or fail.
     * Allowed values are 5-120.
     * Field introduced in 18.2.11, 20.1.3.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param asyncPatchRequestCleanupDuration set the asyncPatchRequestCleanupDuration.
     */
    public void setAsyncPatchRequestCleanupDuration(Integer  asyncPatchRequestCleanupDuration) {
        this.asyncPatchRequestCleanupDuration = asyncPatchRequestCleanupDuration;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 360.
     * @return attachIpRetryInterval
     */
    public Integer getAttachIpRetryInterval() {
        return attachIpRetryInterval;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 360.
     * @param attachIpRetryInterval set the attachIpRetryInterval.
     */
    public void setAttachIpRetryInterval(Integer  attachIpRetryInterval) {
        this.attachIpRetryInterval = attachIpRetryInterval;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 4.
     * @return attachIpRetryLimit
     */
    public Integer getAttachIpRetryLimit() {
        return attachIpRetryLimit;
    }

    /**
     * This is the setter method to the attribute.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 4.
     * @param attachIpRetryLimit set the attachIpRetryLimit.
     */
    public void setAttachIpRetryLimit(Integer  attachIpRetryLimit) {
        this.attachIpRetryLimit = attachIpRetryLimit;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Number of days after which cloudconnectoruser (service account) password expires.
     * Rotation is triggered 5 days before expiry.
     * Set to 0 to disable automatic rotation.
     * Allowed values are 1-730.
     * Special values are 0 - disabled.
     * Field introduced in 32.1.1.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 30.
     * @return ccUserPasswordExpiryDays
     */
    public Integer getCcUserPasswordExpiryDays() {
        return ccUserPasswordExpiryDays;
    }

    /**
     * This is the setter method to the attribute.
     * Number of days after which cloudconnectoruser (service account) password expires.
     * Rotation is triggered 5 days before expiry.
     * Set to 0 to disable automatic rotation.
     * Allowed values are 1-730.
     * Special values are 0 - disabled.
     * Field introduced in 32.1.1.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 30.
     * @param ccUserPasswordExpiryDays set the ccUserPasswordExpiryDays.
     */
    public void setCcUserPasswordExpiryDays(Integer  ccUserPasswordExpiryDays) {
        this.ccUserPasswordExpiryDays = ccUserPasswordExpiryDays;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period in hours for cloudconnectoruser (service account) password rotation check job.
     * Default is 24 hours (1 day).
     * Range is 1-168 hours (1 hour to 7 days).
     * Allowed values are 1-168.
     * Field introduced in 32.1.1.
     * Unit is hours.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 24.
     * @return ccUserPasswordRotationJobPeriod
     */
    public Integer getCcUserPasswordRotationJobPeriod() {
        return ccUserPasswordRotationJobPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period in hours for cloudconnectoruser (service account) password rotation check job.
     * Default is 24 hours (1 day).
     * Range is 1-168 hours (1 hour to 7 days).
     * Allowed values are 1-168.
     * Field introduced in 32.1.1.
     * Unit is hours.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 24.
     * @param ccUserPasswordRotationJobPeriod set the ccUserPasswordRotationJobPeriod.
     */
    public void setCcUserPasswordRotationJobPeriod(Integer  ccUserPasswordRotationJobPeriod) {
        this.ccUserPasswordRotationJobPeriod = ccUserPasswordRotationJobPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Number of days to retain jwt tokens generated during certificate rotation.
     * Use multiples of 30 for months (e.g., 30 = 1 month, 60 = 2 months, 180 = 6 months).
     * Allowed values are 1-3650.
     * Field introduced in 32.1.1.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 180.
     * @return certRotationJwtRetentionDays
     */
    public Integer getCertRotationJwtRetentionDays() {
        return certRotationJwtRetentionDays;
    }

    /**
     * This is the setter method to the attribute.
     * Number of days to retain jwt tokens generated during certificate rotation.
     * Use multiples of 30 for months (e.g., 30 = 1 month, 60 = 2 months, 180 = 6 months).
     * Allowed values are 1-3650.
     * Field introduced in 32.1.1.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 180.
     * @param certRotationJwtRetentionDays set the certRotationJwtRetentionDays.
     */
    public void setCertRotationJwtRetentionDays(Integer  certRotationJwtRetentionDays) {
        this.certRotationJwtRetentionDays = certRotationJwtRetentionDays;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Enforce vsvip fqdn syntax checks.
     * Field introduced in 20.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @return checkVsvipFqdnSyntax
     */
    public Boolean getCheckVsvipFqdnSyntax() {
        return checkVsvipFqdnSyntax;
    }

    /**
     * This is the setter method to the attribute.
     * Enforce vsvip fqdn syntax checks.
     * Field introduced in 20.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @param checkVsvipFqdnSyntax set the checkVsvipFqdnSyntax.
     */
    public void setCheckVsvipFqdnSyntax(Boolean  checkVsvipFqdnSyntax) {
        this.checkVsvipFqdnSyntax = checkVsvipFqdnSyntax;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for auth token cleanup job.
     * Field introduced in 18.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return cleanupExpiredAuthtokenTimeoutPeriod
     */
    public Integer getCleanupExpiredAuthtokenTimeoutPeriod() {
        return cleanupExpiredAuthtokenTimeoutPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for auth token cleanup job.
     * Field introduced in 18.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param cleanupExpiredAuthtokenTimeoutPeriod set the cleanupExpiredAuthtokenTimeoutPeriod.
     */
    public void setCleanupExpiredAuthtokenTimeoutPeriod(Integer  cleanupExpiredAuthtokenTimeoutPeriod) {
        this.cleanupExpiredAuthtokenTimeoutPeriod = cleanupExpiredAuthtokenTimeoutPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for sessions cleanup job.
     * Field introduced in 18.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return cleanupSessionsTimeoutPeriod
     */
    public Integer getCleanupSessionsTimeoutPeriod() {
        return cleanupSessionsTimeoutPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for sessions cleanup job.
     * Field introduced in 18.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param cleanupSessionsTimeoutPeriod set the cleanupSessionsTimeoutPeriod.
     */
    public void setCleanupSessionsTimeoutPeriod(Integer  cleanupSessionsTimeoutPeriod) {
        this.cleanupSessionsTimeoutPeriod = cleanupSessionsTimeoutPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Clock-skew tolerance configuration for site to site communication with jwt authentication.
     * Field introduced in 32.1.4.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return clockSkewConfig
     */
    public ClockSkewToleranceConfig getClockSkewConfig() {
        return clockSkewConfig;
    }

    /**
     * This is the setter method to the attribute.
     * Clock-skew tolerance configuration for site to site communication with jwt authentication.
     * Field introduced in 32.1.4.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param clockSkewConfig set the clockSkewConfig.
     */
    public void setClockSkewConfig(ClockSkewToleranceConfig clockSkewConfig) {
        this.clockSkewConfig = clockSkewConfig;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Time in minutes to wait between consecutive cloud discovery cycles.
     * Allowed values are 1-1440.
     * Field introduced in 22.1.5, 30.1.2, 30.2.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @return cloudDiscoveryInterval
     */
    public Integer getCloudDiscoveryInterval() {
        return cloudDiscoveryInterval;
    }

    /**
     * This is the setter method to the attribute.
     * Time in minutes to wait between consecutive cloud discovery cycles.
     * Allowed values are 1-1440.
     * Field introduced in 22.1.5, 30.1.2, 30.2.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @param cloudDiscoveryInterval set the cloudDiscoveryInterval.
     */
    public void setCloudDiscoveryInterval(Integer  cloudDiscoveryInterval) {
        this.cloudDiscoveryInterval = cloudDiscoveryInterval;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Enable/disable periodic reconcile for all the clouds.
     * Field introduced in 17.2.14,18.1.5,18.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @return cloudReconcile
     */
    public Boolean getCloudReconcile() {
        return cloudReconcile;
    }

    /**
     * This is the setter method to the attribute.
     * Enable/disable periodic reconcile for all the clouds.
     * Field introduced in 17.2.14,18.1.5,18.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @param cloudReconcile set the cloudReconcile.
     */
    public void setCloudReconcile(Boolean  cloudReconcile) {
        this.cloudReconcile = cloudReconcile;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Time in minutes to wait between consecutive cloud reconcile cycles.
     * Allowed values are 1-1440.
     * Field introduced in 22.1.5, 30.1.2, 30.2.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @return cloudReconcileInterval
     */
    public Integer getCloudReconcileInterval() {
        return cloudReconcileInterval;
    }

    /**
     * This is the setter method to the attribute.
     * Time in minutes to wait between consecutive cloud reconcile cycles.
     * Allowed values are 1-1440.
     * Field introduced in 22.1.5, 30.1.2, 30.2.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @param cloudReconcileInterval set the cloudReconcileInterval.
     */
    public void setCloudReconcileInterval(Integer  cloudReconcileInterval) {
        this.cloudReconcileInterval = cloudReconcileInterval;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for cluster ip gratuitous arp job.
     * Allowed values are 1-1440.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return clusterIpGratuitousArpPeriod
     */
    public Integer getClusterIpGratuitousArpPeriod() {
        return clusterIpGratuitousArpPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for cluster ip gratuitous arp job.
     * Allowed values are 1-1440.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param clusterIpGratuitousArpPeriod set the clusterIpGratuitousArpPeriod.
     */
    public void setClusterIpGratuitousArpPeriod(Integer  clusterIpGratuitousArpPeriod) {
        this.clusterIpGratuitousArpPeriod = clusterIpGratuitousArpPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for consistency check job.
     * Field introduced in 18.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return consistencyCheckTimeoutPeriod
     */
    public Integer getConsistencyCheckTimeoutPeriod() {
        return consistencyCheckTimeoutPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for consistency check job.
     * Field introduced in 18.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param consistencyCheckTimeoutPeriod set the consistencyCheckTimeoutPeriod.
     */
    public void setConsistencyCheckTimeoutPeriod(Integer  consistencyCheckTimeoutPeriod) {
        this.consistencyCheckTimeoutPeriod = consistencyCheckTimeoutPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Periodically collect stats.
     * Field introduced in 20.1.3.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 525600.
     * @return controllerResourceInfoCollectionPeriod
     */
    public Integer getControllerResourceInfoCollectionPeriod() {
        return controllerResourceInfoCollectionPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Periodically collect stats.
     * Field introduced in 20.1.3.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 525600.
     * @param controllerResourceInfoCollectionPeriod set the controllerResourceInfoCollectionPeriod.
     */
    public void setControllerResourceInfoCollectionPeriod(Integer  controllerResourceInfoCollectionPeriod) {
        this.controllerResourceInfoCollectionPeriod = controllerResourceInfoCollectionPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 900.
     * @return crashedSeReboot
     */
    public Integer getCrashedSeReboot() {
        return crashedSeReboot;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 900.
     * @param crashedSeReboot set the crashedSeReboot.
     */
    public void setCrashedSeReboot(Integer  crashedSeReboot) {
        this.crashedSeReboot = crashedSeReboot;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 360.
     * @return deadSeDetectionTimer
     */
    public Integer getDeadSeDetectionTimer() {
        return deadSeDetectionTimer;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 360.
     * @param deadSeDetectionTimer set the deadSeDetectionTimer.
     */
    public void setDeadSeDetectionTimer(Integer  deadSeDetectionTimer) {
        this.deadSeDetectionTimer = deadSeDetectionTimer;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Minimum api timeout value.if this value is not 60, it will be the default timeout for all apis that do not have a specific timeout.if an api has
     * a specific timeout but is less than this value, this value will become the new timeout.
     * Allowed values are 60-3600.
     * Field introduced in 18.2.6.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return defaultMinimumApiTimeout
     */
    public Integer getDefaultMinimumApiTimeout() {
        return defaultMinimumApiTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Minimum api timeout value.if this value is not 60, it will be the default timeout for all apis that do not have a specific timeout.if an api has
     * a specific timeout but is less than this value, this value will become the new timeout.
     * Allowed values are 60-3600.
     * Field introduced in 18.2.6.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param defaultMinimumApiTimeout set the defaultMinimumApiTimeout.
     */
    public void setDefaultMinimumApiTimeout(Integer  defaultMinimumApiTimeout) {
        this.defaultMinimumApiTimeout = defaultMinimumApiTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * The amount of time the controller will wait before deleting an offline se after it has been rebooted.
     * For unresponsive ses, the total time will be  unresponsive_se_reboot + del_offline_se_after_reboot_delay.
     * For crashed ses, the total time will be crashed_se_reboot + del_offline_se_after_reboot_delay.
     * Field introduced in 20.1.5.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @return delOfflineSeAfterRebootDelay
     */
    public Integer getDelOfflineSeAfterRebootDelay() {
        return delOfflineSeAfterRebootDelay;
    }

    /**
     * This is the setter method to the attribute.
     * The amount of time the controller will wait before deleting an offline se after it has been rebooted.
     * For unresponsive ses, the total time will be  unresponsive_se_reboot + del_offline_se_after_reboot_delay.
     * For crashed ses, the total time will be crashed_se_reboot + del_offline_se_after_reboot_delay.
     * Field introduced in 20.1.5.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @param delOfflineSeAfterRebootDelay set the delOfflineSeAfterRebootDelay.
     */
    public void setDelOfflineSeAfterRebootDelay(Integer  delOfflineSeAfterRebootDelay) {
        this.delOfflineSeAfterRebootDelay = delOfflineSeAfterRebootDelay;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Amount of time to wait after last detach ip failure before attempting next detach ip retry.
     * Field introduced in 21.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return detachIpRetryInterval
     */
    public Integer getDetachIpRetryInterval() {
        return detachIpRetryInterval;
    }

    /**
     * This is the setter method to the attribute.
     * Amount of time to wait after last detach ip failure before attempting next detach ip retry.
     * Field introduced in 21.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param detachIpRetryInterval set the detachIpRetryInterval.
     */
    public void setDetachIpRetryInterval(Integer  detachIpRetryInterval) {
        this.detachIpRetryInterval = detachIpRetryInterval;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Maximum number of detach ip retries.
     * Field introduced in 21.1.3.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 4.
     * @return detachIpRetryLimit
     */
    public Integer getDetachIpRetryLimit() {
        return detachIpRetryLimit;
    }

    /**
     * This is the setter method to the attribute.
     * Maximum number of detach ip retries.
     * Field introduced in 21.1.3.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 4.
     * @param detachIpRetryLimit set the detachIpRetryLimit.
     */
    public void setDetachIpRetryLimit(Integer  detachIpRetryLimit) {
        this.detachIpRetryLimit = detachIpRetryLimit;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Time to wait before marking detach ip as failed.
     * Field introduced in 21.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @return detachIpTimeout
     */
    public Integer getDetachIpTimeout() {
        return detachIpTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Time to wait before marking detach ip as failed.
     * Field introduced in 21.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @param detachIpTimeout set the detachIpTimeout.
     */
    public void setDetachIpTimeout(Integer  detachIpTimeout) {
        this.detachIpTimeout = detachIpTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for refresh pool and gslb dns job.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return dnsRefreshPeriod
     */
    public Integer getDnsRefreshPeriod() {
        return dnsRefreshPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for refresh pool and gslb dns job.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param dnsRefreshPeriod set the dnsRefreshPeriod.
     */
    public void setDnsRefreshPeriod(Integer  dnsRefreshPeriod) {
        this.dnsRefreshPeriod = dnsRefreshPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return dummy
     */
    public Integer getDummy() {
        return dummy;
    }

    /**
     * This is the setter method to the attribute.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param dummy set the dummy.
     */
    public void setDummy(Integer  dummy) {
        this.dummy = dummy;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Allow editing of system limits.
     * Keep in mind that these system limits have been carefully selected based on rigorous testing in our testig environments.
     * Modifying these limits could destabilize your cluster.
     * Do this at your own risk!.
     * Field introduced in 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @return editSystemLimits
     */
    public Boolean getEditSystemLimits() {
        return editSystemLimits;
    }

    /**
     * This is the setter method to the attribute.
     * Allow editing of system limits.
     * Keep in mind that these system limits have been carefully selected based on rigorous testing in our testig environments.
     * Modifying these limits could destabilize your cluster.
     * Do this at your own risk!.
     * Field introduced in 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @param editSystemLimits set the editSystemLimits.
     */
    public void setEditSystemLimits(Boolean  editSystemLimits) {
        this.editSystemLimits = editSystemLimits;
    }

    /**
     * This is the getter method this will return the attribute value.
     * This setting enables the controller leader to shard api requests to the followers (if any).
     * Field introduced in 18.1.5, 18.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @return enableApiSharding
     */
    public Boolean getEnableApiSharding() {
        return enableApiSharding;
    }

    /**
     * This is the setter method to the attribute.
     * This setting enables the controller leader to shard api requests to the followers (if any).
     * Field introduced in 18.1.5, 18.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @param enableApiSharding set the enableApiSharding.
     */
    public void setEnableApiSharding(Boolean  enableApiSharding) {
        this.enableApiSharding = enableApiSharding;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Enable/disable memory balancer.
     * Field introduced in 17.2.8.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @return enableMemoryBalancer
     */
    public Boolean getEnableMemoryBalancer() {
        return enableMemoryBalancer;
    }

    /**
     * This is the setter method to the attribute.
     * Enable/disable memory balancer.
     * Field introduced in 17.2.8.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @param enableMemoryBalancer set the enableMemoryBalancer.
     */
    public void setEnableMemoryBalancer(Boolean  enableMemoryBalancer) {
        this.enableMemoryBalancer = enableMemoryBalancer;
    }

    /**
     * This is the getter method this will return the attribute value.
     * When set to true, avi controller will connect to dynamic config streaming agent on nsx manager to get live updates.
     * If it cannot connect, it will fallback to using rest apis based periodic polling.
     * Dynamic streaming is supported from nsx version 4.2.1 onwards.
     * Field introduced in 31.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @return enableNsxStreamingAgent
     */
    public Boolean getEnableNsxStreamingAgent() {
        return enableNsxStreamingAgent;
    }

    /**
     * This is the setter method to the attribute.
     * When set to true, avi controller will connect to dynamic config streaming agent on nsx manager to get live updates.
     * If it cannot connect, it will fallback to using rest apis based periodic polling.
     * Dynamic streaming is supported from nsx version 4.2.1 onwards.
     * Field introduced in 31.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @param enableNsxStreamingAgent set the enableNsxStreamingAgent.
     */
    public void setEnableNsxStreamingAgent(Boolean  enableNsxStreamingAgent) {
        this.enableNsxStreamingAgent = enableNsxStreamingAgent;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Enable stopping of individual processes if process cross the given threshold limit, even when the total controller memory usage is belowits
     * threshold limit.
     * Field introduced in 21.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @return enablePerProcessStop
     */
    public Boolean getEnablePerProcessStop() {
        return enablePerProcessStop;
    }

    /**
     * This is the setter method to the attribute.
     * Enable stopping of individual processes if process cross the given threshold limit, even when the total controller memory usage is belowits
     * threshold limit.
     * Field introduced in 21.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @param enablePerProcessStop set the enablePerProcessStop.
     */
    public void setEnablePerProcessStop(Boolean  enablePerProcessStop) {
        this.enablePerProcessStop = enablePerProcessStop;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Enable printing of cached logs inside resource manager.
     * Used for debugging purposes only.
     * Field introduced in 20.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @return enableResmgrLogCachePrint
     */
    public Boolean getEnableResmgrLogCachePrint() {
        return enableResmgrLogCachePrint;
    }

    /**
     * This is the setter method to the attribute.
     * Enable printing of cached logs inside resource manager.
     * Used for debugging purposes only.
     * Field introduced in 20.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @param enableResmgrLogCachePrint set the enableResmgrLogCachePrint.
     */
    public void setEnableResmgrLogCachePrint(Boolean  enableResmgrLogCachePrint) {
        this.enableResmgrLogCachePrint = enableResmgrLogCachePrint;
    }

    /**
     * This is the getter method this will return the attribute value.
     * When set to true, avi controller will attempt to automatically sync nsx groups with avi ip groups provided the ip group is configured with an nsx
     * group path and nsx dynamic streaming is enabled and active.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @return enableStreamingBasedNsxIpGroupSync
     */
    public Boolean getEnableStreamingBasedNsxIpGroupSync() {
        return enableStreamingBasedNsxIpGroupSync;
    }

    /**
     * This is the setter method to the attribute.
     * When set to true, avi controller will attempt to automatically sync nsx groups with avi ip groups provided the ip group is configured with an nsx
     * group path and nsx dynamic streaming is enabled and active.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @param enableStreamingBasedNsxIpGroupSync set the enableStreamingBasedNsxIpGroupSync.
     */
    public void setEnableStreamingBasedNsxIpGroupSync(Boolean  enableStreamingBasedNsxIpGroupSync) {
        this.enableStreamingBasedNsxIpGroupSync = enableStreamingBasedNsxIpGroupSync;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Maximum number of post /api/eventmanager/generateevent requests allowed per minute, across all event_id values.
     * A value of 0 blocks all requests to this api.
     * Allowed values are 1-1000.
     * Special values are 0- blocks all requests.
     * Field introduced in 32.1.3, 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return eventManagerApiRateLimitPerMin
     */
    public Integer getEventManagerApiRateLimitPerMin() {
        return eventManagerApiRateLimitPerMin;
    }

    /**
     * This is the setter method to the attribute.
     * Maximum number of post /api/eventmanager/generateevent requests allowed per minute, across all event_id values.
     * A value of 0 blocks all requests to this api.
     * Allowed values are 1-1000.
     * Special values are 0- blocks all requests.
     * Field introduced in 32.1.3, 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param eventManagerApiRateLimitPerMin set the eventManagerApiRateLimitPerMin.
     */
    public void setEventManagerApiRateLimitPerMin(Integer  eventManagerApiRateLimitPerMin) {
        this.eventManagerApiRateLimitPerMin = eventManagerApiRateLimitPerMin;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Stated time duration beyond which event manager disregards files whose modified timestamp from current time is later.
     * Allowed values are 1-1800.
     * Field introduced in 30.2.6, 31.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 180.
     * @return eventManagerFileModifiedTsFilter
     */
    public Integer getEventManagerFileModifiedTsFilter() {
        return eventManagerFileModifiedTsFilter;
    }

    /**
     * This is the setter method to the attribute.
     * Stated time duration beyond which event manager disregards files whose modified timestamp from current time is later.
     * Allowed values are 1-1800.
     * Field introduced in 30.2.6, 31.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 180.
     * @param eventManagerFileModifiedTsFilter set the eventManagerFileModifiedTsFilter.
     */
    public void setEventManagerFileModifiedTsFilter(Integer  eventManagerFileModifiedTsFilter) {
        this.eventManagerFileModifiedTsFilter = eventManagerFileModifiedTsFilter;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Maximum number of goroutines for event manager process.
     * Allowed values are 1-64.
     * Field introduced in 30.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 8.
     * @return eventManagerMaxGoroutines
     */
    public Integer getEventManagerMaxGoroutines() {
        return eventManagerMaxGoroutines;
    }

    /**
     * This is the setter method to the attribute.
     * Maximum number of goroutines for event manager process.
     * Allowed values are 1-64.
     * Field introduced in 30.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 8.
     * @param eventManagerMaxGoroutines set the eventManagerMaxGoroutines.
     */
    public void setEventManagerMaxGoroutines(Integer  eventManagerMaxGoroutines) {
        this.eventManagerMaxGoroutines = eventManagerMaxGoroutines;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Maximum number of subscribers for event manager process.
     * Allowed values are 1-6.
     * Special values are 0 - disabled.
     * Field introduced in 30.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @return eventManagerMaxSubscribers
     */
    public Integer getEventManagerMaxSubscribers() {
        return eventManagerMaxSubscribers;
    }

    /**
     * This is the setter method to the attribute.
     * Maximum number of subscribers for event manager process.
     * Allowed values are 1-6.
     * Special values are 0 - disabled.
     * Field introduced in 30.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @param eventManagerMaxSubscribers set the eventManagerMaxSubscribers.
     */
    public void setEventManagerMaxSubscribers(Integer  eventManagerMaxSubscribers) {
        this.eventManagerMaxSubscribers = eventManagerMaxSubscribers;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Log instances for event manager processing delay; recorded whenever event processing delay exceeds configured interval specified in seconds.
     * Allowed values are 1-5.
     * Special values are 0 - disabled.
     * Field introduced in 30.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 4.
     * @return eventManagerProcessingTimeThreshold
     */
    public Integer getEventManagerProcessingTimeThreshold() {
        return eventManagerProcessingTimeThreshold;
    }

    /**
     * This is the setter method to the attribute.
     * Log instances for event manager processing delay; recorded whenever event processing delay exceeds configured interval specified in seconds.
     * Allowed values are 1-5.
     * Special values are 0 - disabled.
     * Field introduced in 30.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 4.
     * @param eventManagerProcessingTimeThreshold set the eventManagerProcessingTimeThreshold.
     */
    public void setEventManagerProcessingTimeThreshold(Integer  eventManagerProcessingTimeThreshold) {
        this.eventManagerProcessingTimeThreshold = eventManagerProcessingTimeThreshold;
    }

    /**
     * This is the getter method this will return the attribute value.
     * False positive learning configuration.
     * Field introduced in 22.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return falsePositiveLearningConfig
     */
    public FalsePositiveLearningConfig getFalsePositiveLearningConfig() {
        return falsePositiveLearningConfig;
    }

    /**
     * This is the setter method to the attribute.
     * False positive learning configuration.
     * Field introduced in 22.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param falsePositiveLearningConfig set the falsePositiveLearningConfig.
     */
    public void setFalsePositiveLearningConfig(FalsePositiveLearningConfig falsePositiveLearningConfig) {
        this.falsePositiveLearningConfig = falsePositiveLearningConfig;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @return fatalErrorLeaseTime
     */
    public Integer getFatalErrorLeaseTime() {
        return fatalErrorLeaseTime;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @param fatalErrorLeaseTime set the fatalErrorLeaseTime.
     */
    public void setFatalErrorLeaseTime(Integer  fatalErrorLeaseTime) {
        this.fatalErrorLeaseTime = fatalErrorLeaseTime;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Federated datastore will not cleanup diffs unless they are at least this duration in the past.
     * Field introduced in 20.1.1.
     * Unit is hours.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @return federatedDatastoreCleanupDuration
     */
    public Integer getFederatedDatastoreCleanupDuration() {
        return federatedDatastoreCleanupDuration;
    }

    /**
     * This is the setter method to the attribute.
     * Federated datastore will not cleanup diffs unless they are at least this duration in the past.
     * Field introduced in 20.1.1.
     * Unit is hours.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @param federatedDatastoreCleanupDuration set the federatedDatastoreCleanupDuration.
     */
    public void setFederatedDatastoreCleanupDuration(Integer  federatedDatastoreCleanupDuration) {
        this.federatedDatastoreCleanupDuration = federatedDatastoreCleanupDuration;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for file object cleanup job.
     * Field introduced in 20.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1440.
     * @return fileObjectCleanupPeriod
     */
    public Integer getFileObjectCleanupPeriod() {
        return fileObjectCleanupPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for file object cleanup job.
     * Field introduced in 20.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1440.
     * @param fileObjectCleanupPeriod set the fileObjectCleanupPeriod.
     */
    public void setFileObjectCleanupPeriod(Integer  fileObjectCleanupPeriod) {
        this.fileObjectCleanupPeriod = fileObjectCleanupPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * This is the max number of file versions that will be retained for a file referenced by the local fileobject.
     * Subsequent uploads of file will result in the file rotation of the older version and the latest version retained.
     * Example  when a file upload is done for the first time, there will be a v1 version.
     * Subsequent uploads will get mapped to v1, v2 and v3 versions.
     * On the fourth upload of the file, the v1 will be file rotated and v2, v3 and v4 will be retained.
     * Allowed values are 1-5.
     * Field introduced in 30.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @return fileobjectMaxFileVersions
     */
    public Integer getFileobjectMaxFileVersions() {
        return fileobjectMaxFileVersions;
    }

    /**
     * This is the setter method to the attribute.
     * This is the max number of file versions that will be retained for a file referenced by the local fileobject.
     * Subsequent uploads of file will result in the file rotation of the older version and the latest version retained.
     * Example  when a file upload is done for the first time, there will be a v1 version.
     * Subsequent uploads will get mapped to v1, v2 and v3 versions.
     * On the fourth upload of the file, the v1 will be file rotated and v2, v3 and v4 will be retained.
     * Allowed values are 1-5.
     * Field introduced in 30.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @param fileobjectMaxFileVersions set the fileobjectMaxFileVersions.
     */
    public void setFileobjectMaxFileVersions(Integer  fileobjectMaxFileVersions) {
        this.fileobjectMaxFileVersions = fileobjectMaxFileVersions;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Number of version copies for a givenfile object of gslb_geo_db type.
     * Allowed values are 2-50000.
     * Field introduced in 31.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @return gslbFileobjectMaxVersionCount
     */
    public Integer getGslbFileobjectMaxVersionCount() {
        return gslbFileobjectMaxVersionCount;
    }

    /**
     * This is the setter method to the attribute.
     * Number of version copies for a givenfile object of gslb_geo_db type.
     * Allowed values are 2-50000.
     * Field introduced in 31.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @param gslbFileobjectMaxVersionCount set the gslbFileobjectMaxVersionCount.
     */
    public void setGslbFileobjectMaxVersionCount(Integer  gslbFileobjectMaxVersionCount) {
        this.gslbFileobjectMaxVersionCount = gslbFileobjectMaxVersionCount;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Batch size for the vs_mgr to perform datastrorecleanup during a gslb purge.
     * Allowed values are 50-1200.
     * Field introduced in 22.1.3.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1000.
     * @return gslbPurgeBatchSize
     */
    public Integer getGslbPurgeBatchSize() {
        return gslbPurgeBatchSize;
    }

    /**
     * This is the setter method to the attribute.
     * Batch size for the vs_mgr to perform datastrorecleanup during a gslb purge.
     * Allowed values are 50-1200.
     * Field introduced in 22.1.3.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1000.
     * @param gslbPurgeBatchSize set the gslbPurgeBatchSize.
     */
    public void setGslbPurgeBatchSize(Integer  gslbPurgeBatchSize) {
        this.gslbPurgeBatchSize = gslbPurgeBatchSize;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Sleep time in the vs_mgr during a federatedpurge rpc call.
     * Allowed values are 50-100.
     * Field introduced in 22.1.3.
     * Unit is milliseconds.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 50.
     * @return gslbPurgeSleepTimeMs
     */
    public Integer getGslbPurgeSleepTimeMs() {
        return gslbPurgeSleepTimeMs;
    }

    /**
     * This is the setter method to the attribute.
     * Sleep time in the vs_mgr during a federatedpurge rpc call.
     * Allowed values are 50-100.
     * Field introduced in 22.1.3.
     * Unit is milliseconds.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 50.
     * @param gslbPurgeSleepTimeMs set the gslbPurgeSleepTimeMs.
     */
    public void setGslbPurgeSleepTimeMs(Integer  gslbPurgeSleepTimeMs) {
        this.gslbPurgeSleepTimeMs = gslbPurgeSleepTimeMs;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Ignore the vrf_context filter for /networksubnetlist api.
     * Field introduced in 22.1.4.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @return ignoreVrfInNetworksubnetlist
     */
    public Boolean getIgnoreVrfInNetworksubnetlist() {
        return ignoreVrfInNetworksubnetlist;
    }

    /**
     * This is the setter method to the attribute.
     * Ignore the vrf_context filter for /networksubnetlist api.
     * Field introduced in 22.1.4.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @param ignoreVrfInNetworksubnetlist set the ignoreVrfInNetworksubnetlist.
     */
    public void setIgnoreVrfInNetworksubnetlist(Boolean  ignoreVrfInNetworksubnetlist) {
        this.ignoreVrfInNetworksubnetlist = ignoreVrfInNetworksubnetlist;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Size of the ipgls client cache.
     * This cache stores country code lookups for ip addresses to reduce grpc calls to the ipgls service.
     * Set to 0 to disable caching.
     * Allowed values are 0-1000000.
     * Field introduced in 32.1.4.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 10000.
     * @return ipglsClientCacheSize
     */
    public Integer getIpglsClientCacheSize() {
        return ipglsClientCacheSize;
    }

    /**
     * This is the setter method to the attribute.
     * Size of the ipgls client cache.
     * This cache stores country code lookups for ip addresses to reduce grpc calls to the ipgls service.
     * Set to 0 to disable caching.
     * Allowed values are 0-1000000.
     * Field introduced in 32.1.4.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 10000.
     * @param ipglsClientCacheSize set the ipglsClientCacheSize.
     */
    public void setIpglsClientCacheSize(Integer  ipglsClientCacheSize) {
        this.ipglsClientCacheSize = ipglsClientCacheSize;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Ttl for entries in the ipgls client cache.
     * After this duration, cached ip geolocation data will expire and require a fresh lookup.
     * Lower values provide fresher data but increase load on ipgls service.
     * Higher values reduce load but may serve stale geolocation data.
     * Allowed values are 1-1440.
     * Field introduced in 32.1.4.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @return ipglsClientCacheTtlMinutes
     */
    public Integer getIpglsClientCacheTtlMinutes() {
        return ipglsClientCacheTtlMinutes;
    }

    /**
     * This is the setter method to the attribute.
     * Ttl for entries in the ipgls client cache.
     * After this duration, cached ip geolocation data will expire and require a fresh lookup.
     * Lower values provide fresher data but increase load on ipgls service.
     * Higher values reduce load but may serve stale geolocation data.
     * Allowed values are 1-1440.
     * Field introduced in 32.1.4.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @param ipglsClientCacheTtlMinutes set the ipglsClientCacheTtlMinutes.
     */
    public void setIpglsClientCacheTtlMinutes(Integer  ipglsClientCacheTtlMinutes) {
        this.ipglsClientCacheTtlMinutes = ipglsClientCacheTtlMinutes;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Disk size to be allocated [1mb to 500gb] to store logs on a controller vm.
     * Allowed values are 1000-500000000.
     * Field introduced in 31.2.1.
     * Unit is kb.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return logRecordsAllocatedSize
     */
    public Integer getLogRecordsAllocatedSize() {
        return logRecordsAllocatedSize;
    }

    /**
     * This is the setter method to the attribute.
     * Disk size to be allocated [1mb to 500gb] to store logs on a controller vm.
     * Allowed values are 1000-500000000.
     * Field introduced in 31.2.1.
     * Unit is kb.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param logRecordsAllocatedSize set the logRecordsAllocatedSize.
     */
    public void setLogRecordsAllocatedSize(Integer  logRecordsAllocatedSize) {
        this.logRecordsAllocatedSize = logRecordsAllocatedSize;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Percentage of allocation (log_records_allocated_size)  for events on controller node.
     * Allowed values are 10-70.
     * Field introduced in 31.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 50.
     * @return logRecordsAllocationPercentageForEvents
     */
    public Integer getLogRecordsAllocationPercentageForEvents() {
        return logRecordsAllocationPercentageForEvents;
    }

    /**
     * This is the setter method to the attribute.
     * Percentage of allocation (log_records_allocated_size)  for events on controller node.
     * Allowed values are 10-70.
     * Field introduced in 31.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 50.
     * @param logRecordsAllocationPercentageForEvents set the logRecordsAllocationPercentageForEvents.
     */
    public void setLogRecordsAllocationPercentageForEvents(Integer  logRecordsAllocationPercentageForEvents) {
        this.logRecordsAllocationPercentageForEvents = logRecordsAllocationPercentageForEvents;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Target percentage of allocated disk quota to reduce log file consumption to when cleanup is triggered.
     * When disk usage exceeds 100% of the allocated quota, cleanup will reduce consumption to this percentage of the allocation.
     * Allowed values are 30-90.
     * Field introduced in 31.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 90.
     * @return logRecordsCleanupTargetPercentage
     */
    public Integer getLogRecordsCleanupTargetPercentage() {
        return logRecordsCleanupTargetPercentage;
    }

    /**
     * This is the setter method to the attribute.
     * Target percentage of allocated disk quota to reduce log file consumption to when cleanup is triggered.
     * When disk usage exceeds 100% of the allocated quota, cleanup will reduce consumption to this percentage of the allocation.
     * Allowed values are 30-90.
     * Field introduced in 31.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 90.
     * @param logRecordsCleanupTargetPercentage set the logRecordsCleanupTargetPercentage.
     */
    public void setLogRecordsCleanupTargetPercentage(Integer  logRecordsCleanupTargetPercentage) {
        this.logRecordsCleanupTargetPercentage = logRecordsCleanupTargetPercentage;
    }

    /**
     * This is the getter method this will return the attribute value.
     * The threshold for raising an event on frequent cleanup of logs system.
     * By default if two consecutive purger/ clean up runs find logs beyond allocated size then an event in raised.
     * Allowed values are 2-100.
     * Field introduced in 31.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 2.
     * @return logRecordsFrequentCleanupEventGenerationThreshold
     */
    public Integer getLogRecordsFrequentCleanupEventGenerationThreshold() {
        return logRecordsFrequentCleanupEventGenerationThreshold;
    }

    /**
     * This is the setter method to the attribute.
     * The threshold for raising an event on frequent cleanup of logs system.
     * By default if two consecutive purger/ clean up runs find logs beyond allocated size then an event in raised.
     * Allowed values are 2-100.
     * Field introduced in 31.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 2.
     * @param logRecordsFrequentCleanupEventGenerationThreshold set the logRecordsFrequentCleanupEventGenerationThreshold.
     */
    public void setLogRecordsFrequentCleanupEventGenerationThreshold(Integer  logRecordsFrequentCleanupEventGenerationThreshold) {
        this.logRecordsFrequentCleanupEventGenerationThreshold = logRecordsFrequentCleanupEventGenerationThreshold;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Frequency (in seconds) to clean up log files on controller node.
     * Allowed values are 10-100000.
     * Field introduced in 31.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @return logRecordsPurgeInterval
     */
    public Integer getLogRecordsPurgeInterval() {
        return logRecordsPurgeInterval;
    }

    /**
     * This is the setter method to the attribute.
     * Frequency (in seconds) to clean up log files on controller node.
     * Allowed values are 10-100000.
     * Field introduced in 31.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @param logRecordsPurgeInterval set the logRecordsPurgeInterval.
     */
    public void setLogRecordsPurgeInterval(Integer  logRecordsPurgeInterval) {
        this.logRecordsPurgeInterval = logRecordsPurgeInterval;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @return maxDeadSeInGrp
     */
    public Integer getMaxDeadSeInGrp() {
        return maxDeadSeInGrp;
    }

    /**
     * This is the setter method to the attribute.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @param maxDeadSeInGrp set the maxDeadSeInGrp.
     */
    public void setMaxDeadSeInGrp(Integer  maxDeadSeInGrp) {
        this.maxDeadSeInGrp = maxDeadSeInGrp;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Maximum number of pcap files stored per tenant.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 4.
     * @return maxPcapPerTenant
     */
    public Integer getMaxPcapPerTenant() {
        return maxPcapPerTenant;
    }

    /**
     * This is the setter method to the attribute.
     * Maximum number of pcap files stored per tenant.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 4.
     * @param maxPcapPerTenant set the maxPcapPerTenant.
     */
    public void setMaxPcapPerTenant(Integer  maxPcapPerTenant) {
        this.maxPcapPerTenant = maxPcapPerTenant;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Maximum delay possible to add to se_spawn_retry_interval after successive se spawn failure.
     * Field introduced in 20.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1800.
     * @return maxSeSpawnIntervalDelay
     */
    public Integer getMaxSeSpawnIntervalDelay() {
        return maxSeSpawnIntervalDelay;
    }

    /**
     * This is the setter method to the attribute.
     * Maximum delay possible to add to se_spawn_retry_interval after successive se spawn failure.
     * Field introduced in 20.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1800.
     * @param maxSeSpawnIntervalDelay set the maxSeSpawnIntervalDelay.
     */
    public void setMaxSeSpawnIntervalDelay(Integer  maxSeSpawnIntervalDelay) {
        this.maxSeSpawnIntervalDelay = maxSeSpawnIntervalDelay;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Maximum number of consecutive attach ip failures that halts vs placement.
     * Field introduced in 17.2.2.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @return maxSeqAttachIpFailures
     */
    public Integer getMaxSeqAttachIpFailures() {
        return maxSeqAttachIpFailures;
    }

    /**
     * This is the setter method to the attribute.
     * Maximum number of consecutive attach ip failures that halts vs placement.
     * Field introduced in 17.2.2.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @param maxSeqAttachIpFailures set the maxSeqAttachIpFailures.
     */
    public void setMaxSeqAttachIpFailures(Integer  maxSeqAttachIpFailures) {
        this.maxSeqAttachIpFailures = maxSeqAttachIpFailures;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @return maxSeqVnicFailures
     */
    public Integer getMaxSeqVnicFailures() {
        return maxSeqVnicFailures;
    }

    /**
     * This is the setter method to the attribute.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @param maxSeqVnicFailures set the maxSeqVnicFailures.
     */
    public void setMaxSeqVnicFailures(Integer  maxSeqVnicFailures) {
        this.maxSeqVnicFailures = maxSeqVnicFailures;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Maximum number of threads in threadpool used by cloud connector ccvipbgworker.
     * Allowed values are 1-100.
     * Field introduced in 20.1.3.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 20.
     * @return maxThreadsCcVipBgWorker
     */
    public Integer getMaxThreadsCcVipBgWorker() {
        return maxThreadsCcVipBgWorker;
    }

    /**
     * This is the setter method to the attribute.
     * Maximum number of threads in threadpool used by cloud connector ccvipbgworker.
     * Allowed values are 1-100.
     * Field introduced in 20.1.3.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 20.
     * @param maxThreadsCcVipBgWorker set the maxThreadsCcVipBgWorker.
     */
    public void setMaxThreadsCcVipBgWorker(Integer  maxThreadsCcVipBgWorker) {
        this.maxThreadsCcVipBgWorker = maxThreadsCcVipBgWorker;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Rotation policy of the registered client secrets.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return oauth2ClientSecretRotationPolicy
     */
    public OAuth2ClientSecretRotationPolicy getOauth2ClientSecretRotationPolicy() {
        return oauth2ClientSecretRotationPolicy;
    }

    /**
     * This is the setter method to the attribute.
     * Rotation policy of the registered client secrets.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param oauth2ClientSecretRotationPolicy set the oauth2ClientSecretRotationPolicy.
     */
    public void setOauth2ClientSecretRotationPolicy(OAuth2ClientSecretRotationPolicy oauth2ClientSecretRotationPolicy) {
        this.oauth2ClientSecretRotationPolicy = oauth2ClientSecretRotationPolicy;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period in hours of the job that checks oidc client secret expiry and rotates secrets with secret_rotation.
     * Allowed values are 1-24.
     * Field introduced in 32.1.6.
     * Unit is hours.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 24.
     * @return oidcControllerClientSecretJobPeriod
     */
    public Integer getOidcControllerClientSecretJobPeriod() {
        return oidcControllerClientSecretJobPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period in hours of the job that checks oidc client secret expiry and rotates secrets with secret_rotation.
     * Allowed values are 1-24.
     * Field introduced in 32.1.6.
     * Unit is hours.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 24.
     * @param oidcControllerClientSecretJobPeriod set the oidcControllerClientSecretJobPeriod.
     */
    public void setOidcControllerClientSecretJobPeriod(Integer  oidcControllerClientSecretJobPeriod) {
        this.oidcControllerClientSecretJobPeriod = oidcControllerClientSecretJobPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Network and vrfcontext objects from the admin tenant will not be shared to non-admin tenants unless admin permissions are granted.
     * Field introduced in 18.2.7, 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @return permissionScopedSharedAdminNetworks
     */
    public Boolean getPermissionScopedSharedAdminNetworks() {
        return permissionScopedSharedAdminNetworks;
    }

    /**
     * This is the setter method to the attribute.
     * Network and vrfcontext objects from the admin tenant will not be shared to non-admin tenants unless admin permissions are granted.
     * Field introduced in 18.2.7, 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @param permissionScopedSharedAdminNetworks set the permissionScopedSharedAdminNetworks.
     */
    public void setPermissionScopedSharedAdminNetworks(Boolean  permissionScopedSharedAdminNetworks) {
        this.permissionScopedSharedAdminNetworks = permissionScopedSharedAdminNetworks;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for rotate app persistence keys job.
     * Allowed values are 1-1051200.
     * Special values are 0 - disabled.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 0.
     * @return persistenceKeyRotatePeriod
     */
    public Integer getPersistenceKeyRotatePeriod() {
        return persistenceKeyRotatePeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for rotate app persistence keys job.
     * Allowed values are 1-1051200.
     * Special values are 0 - disabled.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 0.
     * @param persistenceKeyRotatePeriod set the persistenceKeyRotatePeriod.
     */
    public void setPersistenceKeyRotatePeriod(Integer  persistenceKeyRotatePeriod) {
        this.persistenceKeyRotatePeriod = persistenceKeyRotatePeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Burst limit on number of incoming requests.
     * 0 to disable.
     * Field introduced in 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 0.
     * @return portalRequestBurstLimit
     */
    public Integer getPortalRequestBurstLimit() {
        return portalRequestBurstLimit;
    }

    /**
     * This is the setter method to the attribute.
     * Burst limit on number of incoming requests.
     * 0 to disable.
     * Field introduced in 20.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 0.
     * @param portalRequestBurstLimit set the portalRequestBurstLimit.
     */
    public void setPortalRequestBurstLimit(Integer  portalRequestBurstLimit) {
        this.portalRequestBurstLimit = portalRequestBurstLimit;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Maximum average number of requests allowed per second.
     * 0 to disable.
     * Field introduced in 20.1.1.
     * Unit is per_second.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 0.
     * @return portalRequestRateLimit
     */
    public Integer getPortalRequestRateLimit() {
        return portalRequestRateLimit;
    }

    /**
     * This is the setter method to the attribute.
     * Maximum average number of requests allowed per second.
     * 0 to disable.
     * Field introduced in 20.1.1.
     * Unit is per_second.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 0.
     * @param portalRequestRateLimit set the portalRequestRateLimit.
     */
    public void setPortalRequestRateLimit(Integer  portalRequestRateLimit) {
        this.portalRequestRateLimit = portalRequestRateLimit;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Token used for uploading tech-support to portal.
     * Field introduced in 16.4.6,17.1.2.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return portalToken
     */
    public String getPortalToken() {
        return portalToken;
    }

    /**
     * This is the setter method to the attribute.
     * Token used for uploading tech-support to portal.
     * Field introduced in 16.4.6,17.1.2.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param portalToken set the portalToken.
     */
    public void setPortalToken(String  portalToken) {
        this.portalToken = portalToken;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for which postgres vacuum are executed.
     * Allowed values are 30-40320.
     * Special values are 0 - deactivated.
     * Field introduced in 22.1.3.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 20160.
     * @return postgresVacuumPeriod
     */
    public Integer getPostgresVacuumPeriod() {
        return postgresVacuumPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for which postgres vacuum are executed.
     * Allowed values are 30-40320.
     * Special values are 0 - deactivated.
     * Field introduced in 22.1.3.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 20160.
     * @param postgresVacuumPeriod set the postgresVacuumPeriod.
     */
    public void setPostgresVacuumPeriod(Integer  postgresVacuumPeriod) {
        this.postgresVacuumPeriod = postgresVacuumPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for process locked user accounts job.
     * Field introduced in 18.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @return processLockedUseraccountsTimeoutPeriod
     */
    public Integer getProcessLockedUseraccountsTimeoutPeriod() {
        return processLockedUseraccountsTimeoutPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for process locked user accounts job.
     * Field introduced in 18.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @param processLockedUseraccountsTimeoutPeriod set the processLockedUseraccountsTimeoutPeriod.
     */
    public void setProcessLockedUseraccountsTimeoutPeriod(Integer  processLockedUseraccountsTimeoutPeriod) {
        this.processLockedUseraccountsTimeoutPeriod = processLockedUseraccountsTimeoutPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for process pki profile job.
     * Field introduced in 18.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1440.
     * @return processPkiProfileTimeoutPeriod
     */
    public Integer getProcessPkiProfileTimeoutPeriod() {
        return processPkiProfileTimeoutPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for process pki profile job.
     * Field introduced in 18.1.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1440.
     * @param processPkiProfileTimeoutPeriod set the processPkiProfileTimeoutPeriod.
     */
    public void setProcessPkiProfileTimeoutPeriod(Integer  processPkiProfileTimeoutPeriod) {
        this.processPkiProfileTimeoutPeriod = processPkiProfileTimeoutPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Fields to promote from extended to necessary tier for log indexing.
     * Promoted fields are indexed in opensearch and included in default api responses.
     * Supports dot-notation for nested fields (e.g., 'waf_log.status').
     * Changes require log subsystem restart to take effect.
     * Field introduced in 32.1.4.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return promotedLogFields
     */
    public PromotedLogFields getPromotedLogFields() {
        return promotedLogFields;
    }

    /**
     * This is the setter method to the attribute.
     * Fields to promote from extended to necessary tier for log indexing.
     * Promoted fields are indexed in opensearch and included in default api responses.
     * Supports dot-notation for nested fields (e.g., 'waf_log.status').
     * Changes require log subsystem restart to take effect.
     * Field introduced in 32.1.4.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param promotedLogFields set the promotedLogFields.
     */
    public void setPromotedLogFields(PromotedLogFields promotedLogFields) {
        this.promotedLogFields = promotedLogFields;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 180.
     * @return queryHostFail
     */
    public Integer getQueryHostFail() {
        return queryHostFail;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 180.
     * @param queryHostFail set the queryHostFail.
     */
    public void setQueryHostFail(Integer  queryHostFail) {
        this.queryHostFail = queryHostFail;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for each cycle of log caching in resource manager.
     * At the end of each cycle, the in memory cached log history will be cleared.
     * Field introduced in 20.1.5.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 21600.
     * @return resmgrLogCachingPeriod
     */
    public Integer getResmgrLogCachingPeriod() {
        return resmgrLogCachingPeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for each cycle of log caching in resource manager.
     * At the end of each cycle, the in memory cached log history will be cleared.
     * Field introduced in 20.1.5.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 21600.
     * @param resmgrLogCachingPeriod set the resmgrLogCachingPeriod.
     */
    public void setResmgrLogCachingPeriod(Integer  resmgrLogCachingPeriod) {
        this.resmgrLogCachingPeriod = resmgrLogCachingPeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Restrict read access to cloud.
     * Field introduced in 22.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @return restrictCloudReadAccess
     */
    public Boolean getRestrictCloudReadAccess() {
        return restrictCloudReadAccess;
    }

    /**
     * This is the setter method to the attribute.
     * Restrict read access to cloud.
     * Field introduced in 22.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @param restrictCloudReadAccess set the restrictCloudReadAccess.
     */
    public void setRestrictCloudReadAccess(Boolean  restrictCloudReadAccess) {
        this.restrictCloudReadAccess = restrictCloudReadAccess;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Version of the safenet package installed on the controller.
     * Field introduced in 16.5.2,17.2.3.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return safenetHsmVersion
     */
    public String getSafenetHsmVersion() {
        return safenetHsmVersion;
    }

    /**
     * This is the setter method to the attribute.
     * Version of the safenet package installed on the controller.
     * Field introduced in 16.5.2,17.2.3.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param safenetHsmVersion set the safenetHsmVersion.
     */
    public void setSafenetHsmVersion(String  safenetHsmVersion) {
        this.safenetHsmVersion = safenetHsmVersion;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 900.
     * @return seCreateTimeout
     */
    public Integer getSeCreateTimeout() {
        return seCreateTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 900.
     * @param seCreateTimeout set the seCreateTimeout.
     */
    public void setSeCreateTimeout(Integer  seCreateTimeout) {
        this.seCreateTimeout = seCreateTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Interval between attempting failovers to an se.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @return seFailoverAttemptInterval
     */
    public Integer getSeFailoverAttemptInterval() {
        return seFailoverAttemptInterval;
    }

    /**
     * This is the setter method to the attribute.
     * Interval between attempting failovers to an se.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @param seFailoverAttemptInterval set the seFailoverAttemptInterval.
     */
    public void setSeFailoverAttemptInterval(Integer  seFailoverAttemptInterval) {
        this.seFailoverAttemptInterval = seFailoverAttemptInterval;
    }

    /**
     * This is the getter method this will return the attribute value.
     * This setting decides whether se is to be deployed from the cloud marketplace or to be created by the controller.
     * The setting is applicable only when byol license is selected.
     * Enum options - MARKETPLACE, IMAGE_SE.
     * Field introduced in 18.1.4, 18.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as "IMAGE_SE".
     * @return seFromMarketplace
     */
    public String getSeFromMarketplace() {
        return seFromMarketplace;
    }

    /**
     * This is the setter method to the attribute.
     * This setting decides whether se is to be deployed from the cloud marketplace or to be created by the controller.
     * The setting is applicable only when byol license is selected.
     * Enum options - MARKETPLACE, IMAGE_SE.
     * Field introduced in 18.1.4, 18.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as "IMAGE_SE".
     * @param seFromMarketplace set the seFromMarketplace.
     */
    public void setSeFromMarketplace(String  seFromMarketplace) {
        this.seFromMarketplace = seFromMarketplace;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 172000.
     * @return seOfflineDel
     */
    public Integer getSeOfflineDel() {
        return seOfflineDel;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 172000.
     * @param seOfflineDel set the seOfflineDel.
     */
    public void setSeOfflineDel(Integer  seOfflineDel) {
        this.seOfflineDel = seOfflineDel;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Default retry period before attempting another service engine spawn in se group.
     * Field introduced in 20.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @return seSpawnRetryInterval
     */
    public Integer getSeSpawnRetryInterval() {
        return seSpawnRetryInterval;
    }

    /**
     * This is the setter method to the attribute.
     * Default retry period before attempting another service engine spawn in se group.
     * Field introduced in 20.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @param seSpawnRetryInterval set the seSpawnRetryInterval.
     */
    public void setSeSpawnRetryInterval(Integer  seSpawnRetryInterval) {
        this.seSpawnRetryInterval = seSpawnRetryInterval;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Timeout for flows cleanup by serviceengine during upgrade.internal knob  to be exercised under the surveillance of vmware avi support team.
     * Field introduced in 22.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 90.
     * @return seUpgradeFlowCleanupTimeout
     */
    public Integer getSeUpgradeFlowCleanupTimeout() {
        return seUpgradeFlowCleanupTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Timeout for flows cleanup by serviceengine during upgrade.internal knob  to be exercised under the surveillance of vmware avi support team.
     * Field introduced in 22.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 90.
     * @param seUpgradeFlowCleanupTimeout set the seUpgradeFlowCleanupTimeout.
     */
    public void setSeUpgradeFlowCleanupTimeout(Integer  seUpgradeFlowCleanupTimeout) {
        this.seUpgradeFlowCleanupTimeout = seUpgradeFlowCleanupTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @return seVnicCooldown
     */
    public Integer getSeVnicCooldown() {
        return seVnicCooldown;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @param seVnicCooldown set the seVnicCooldown.
     */
    public void setSeVnicCooldown(Integer  seVnicCooldown) {
        this.seVnicCooldown = seVnicCooldown;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Duration to wait after last vnic addition before proceeding with vnic garbage collection.
     * Used for testing purposes.
     * Field introduced in 20.1.4.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @return seVnicGcWaitTime
     */
    public Integer getSeVnicGcWaitTime() {
        return seVnicGcWaitTime;
    }

    /**
     * This is the setter method to the attribute.
     * Duration to wait after last vnic addition before proceeding with vnic garbage collection.
     * Used for testing purposes.
     * Field introduced in 20.1.4.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @param seVnicGcWaitTime set the seVnicGcWaitTime.
     */
    public void setSeVnicGcWaitTime(Integer  seVnicGcWaitTime) {
        this.seVnicGcWaitTime = seVnicGcWaitTime;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for secure channel cleanup job.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return secureChannelCleanupTimeout
     */
    public Integer getSecureChannelCleanupTimeout() {
        return secureChannelCleanupTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Period for secure channel cleanup job.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param secureChannelCleanupTimeout set the secureChannelCleanupTimeout.
     */
    public void setSecureChannelCleanupTimeout(Integer  secureChannelCleanupTimeout) {
        this.secureChannelCleanupTimeout = secureChannelCleanupTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return secureChannelControllerTokenTimeout
     */
    public Integer getSecureChannelControllerTokenTimeout() {
        return secureChannelControllerTokenTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param secureChannelControllerTokenTimeout set the secureChannelControllerTokenTimeout.
     */
    public void setSecureChannelControllerTokenTimeout(Integer  secureChannelControllerTokenTimeout) {
        this.secureChannelControllerTokenTimeout = secureChannelControllerTokenTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return secureChannelSeTokenTimeout
     */
    public Integer getSecureChannelSeTokenTimeout() {
        return secureChannelSeTokenTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param secureChannelSeTokenTimeout set the secureChannelSeTokenTimeout.
     */
    public void setSecureChannelSeTokenTimeout(Integer  secureChannelSeTokenTimeout) {
        this.secureChannelSeTokenTimeout = secureChannelSeTokenTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Ssl certificates in the admin tenant can be used in non-admin tenants.
     * Field introduced in 18.2.5.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @return sharedSslCertificates
     */
    public Boolean getSharedSslCertificates() {
        return sharedSslCertificates;
    }

    /**
     * This is the setter method to the attribute.
     * Ssl certificates in the admin tenant can be used in non-admin tenants.
     * Field introduced in 18.2.5.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as false.
     * @param sharedSslCertificates set the sharedSslCertificates.
     */
    public void setSharedSslCertificates(Boolean  sharedSslCertificates) {
        this.sharedSslCertificates = sharedSslCertificates;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Skip api performance collection for requests going through the apiserver.
     * Field introduced in 31.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @return skipBeegoPerfCollection
     */
    public Boolean getSkipBeegoPerfCollection() {
        return skipBeegoPerfCollection;
    }

    /**
     * This is the setter method to the attribute.
     * Skip api performance collection for requests going through the apiserver.
     * Field introduced in 31.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as true.
     * @param skipBeegoPerfCollection set the skipBeegoPerfCollection.
     */
    public void setSkipBeegoPerfCollection(Boolean  skipBeegoPerfCollection) {
        this.skipBeegoPerfCollection = skipBeegoPerfCollection;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Soft limit on the minimum se memory that an se needs to have on se register.
     * Field introduced in 30.1.1.
     * Unit is mb.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1900.
     * @return softMinMemPerSeLimit
     */
    public Integer getSoftMinMemPerSeLimit() {
        return softMinMemPerSeLimit;
    }

    /**
     * This is the setter method to the attribute.
     * Soft limit on the minimum se memory that an se needs to have on se register.
     * Field introduced in 30.1.1.
     * Unit is mb.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1900.
     * @param softMinMemPerSeLimit set the softMinMemPerSeLimit.
     */
    public void setSoftMinMemPerSeLimit(Integer  softMinMemPerSeLimit) {
        this.softMinMemPerSeLimit = softMinMemPerSeLimit;
    }
    /**
     * This is the getter method this will return the attribute value.
     * Number of days for ssl certificate expiry warning.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return sslCertificateExpiryWarningDays
     */
    public List<Integer> getSslCertificateExpiryWarningDays() {
        return sslCertificateExpiryWarningDays;
    }

    /**
     * This is the setter method. this will set the sslCertificateExpiryWarningDays
     * Number of days for ssl certificate expiry warning.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return sslCertificateExpiryWarningDays
     */
    public void setSslCertificateExpiryWarningDays(List<Integer>  sslCertificateExpiryWarningDays) {
        this.sslCertificateExpiryWarningDays = sslCertificateExpiryWarningDays;
    }

    /**
     * This is the setter method this will set the sslCertificateExpiryWarningDays
     * Number of days for ssl certificate expiry warning.
     * Unit is days.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return sslCertificateExpiryWarningDays
     */
    public ControllerProperties addSslCertificateExpiryWarningDaysItem(Integer sslCertificateExpiryWarningDaysItem) {
      if (this.sslCertificateExpiryWarningDays == null) {
        this.sslCertificateExpiryWarningDays = new ArrayList<Integer>();
      }
      this.sslCertificateExpiryWarningDays.add(sslCertificateExpiryWarningDaysItem);
      return this;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Configure statecache behavior for config, se, resmgr.
     * Field introduced in 31.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return statecacheProperties
     */
    public SCProperties getStatecacheProperties() {
        return statecacheProperties;
    }

    /**
     * This is the setter method to the attribute.
     * Configure statecache behavior for config, se, resmgr.
     * Field introduced in 31.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param statecacheProperties set the statecacheProperties.
     */
    public void setStatecacheProperties(SCProperties statecacheProperties) {
        this.statecacheProperties = statecacheProperties;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for telemetry job.
     * Allowed values are 1-1440.
     * Field introduced in 31.2.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1440.
     * @return telemetryInterval
     */
    public Integer getTelemetryInterval() {
        return telemetryInterval;
    }

    /**
     * This is the setter method to the attribute.
     * Period for telemetry job.
     * Allowed values are 1-1440.
     * Field introduced in 31.2.1.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1440.
     * @param telemetryInterval set the telemetryInterval.
     */
    public void setTelemetryInterval(Integer  telemetryInterval) {
        this.telemetryInterval = telemetryInterval;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @return unresponsiveSeReboot
     */
    public Integer getUnresponsiveSeReboot() {
        return unresponsiveSeReboot;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @param unresponsiveSeReboot set the unresponsiveSeReboot.
     */
    public void setUnresponsiveSeReboot(Integer  unresponsiveSeReboot) {
        this.unresponsiveSeReboot = unresponsiveSeReboot;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Number of times to retry a dns entry update/delete operation.
     * Field introduced in 21.1.4.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @return updateDnsEntryRetryLimit
     */
    public Integer getUpdateDnsEntryRetryLimit() {
        return updateDnsEntryRetryLimit;
    }

    /**
     * This is the setter method to the attribute.
     * Number of times to retry a dns entry update/delete operation.
     * Field introduced in 21.1.4.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @param updateDnsEntryRetryLimit set the updateDnsEntryRetryLimit.
     */
    public void setUpdateDnsEntryRetryLimit(Integer  updateDnsEntryRetryLimit) {
        this.updateDnsEntryRetryLimit = updateDnsEntryRetryLimit;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Timeout period for a dns entry update/delete operation.
     * Field introduced in 21.1.4.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @return updateDnsEntryTimeout
     */
    public Integer getUpdateDnsEntryTimeout() {
        return updateDnsEntryTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Timeout period for a dns entry update/delete operation.
     * Field introduced in 21.1.4.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @param updateDnsEntryTimeout set the updateDnsEntryTimeout.
     */
    public void setUpdateDnsEntryTimeout(Integer  updateDnsEntryTimeout) {
        this.updateDnsEntryTimeout = updateDnsEntryTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Time to account for dns ttl during upgrade.
     * This is in addition to vs_scalein_timeout_for_upgrade in se_group.
     * Field introduced in 17.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @return upgradeDnsTtl
     */
    public Integer getUpgradeDnsTtl() {
        return upgradeDnsTtl;
    }

    /**
     * This is the setter method to the attribute.
     * Time to account for dns ttl during upgrade.
     * This is in addition to vs_scalein_timeout_for_upgrade in se_group.
     * Field introduced in 17.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @param upgradeDnsTtl set the upgradeDnsTtl.
     */
    public void setUpgradeDnsTtl(Integer  upgradeDnsTtl) {
        this.upgradeDnsTtl = upgradeDnsTtl;
    }

    /**
     * This is the getter method this will return the attribute value.
     * This parameter defines the upper-bound value of the vs scale-in or vs scale-out operation executed in the sescalein and sescale context.
     * User can tweak this parameter to a higher value if the segroup gets suspended due to sescalein or sescaleout timeout failure typically associated
     * with high number of vs(es) scaled out.
     * Field introduced in 18.2.10, 20.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @return upgradeSePerVsScaleOpsTxnTime
     */
    public Integer getUpgradeSePerVsScaleOpsTxnTime() {
        return upgradeSePerVsScaleOpsTxnTime;
    }

    /**
     * This is the setter method to the attribute.
     * This parameter defines the upper-bound value of the vs scale-in or vs scale-out operation executed in the sescalein and sescale context.
     * User can tweak this parameter to a higher value if the segroup gets suspended due to sescalein or sescaleout timeout failure typically associated
     * with high number of vs(es) scaled out.
     * Field introduced in 18.2.10, 20.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 3.
     * @param upgradeSePerVsScaleOpsTxnTime set the upgradeSePerVsScaleOpsTxnTime.
     */
    public void setUpgradeSePerVsScaleOpsTxnTime(Integer  upgradeSePerVsScaleOpsTxnTime) {
        this.upgradeSePerVsScaleOpsTxnTime = upgradeSePerVsScaleOpsTxnTime;
    }
    /**
     * This is the getter method this will return the attribute value.
     * Avi controller URL of the object.
     * @return url
     */
    public String getUrl() {
        return url;
    }

   /**
    * This is the setter method. this will set the url
    * Avi controller URL of the object.
    * @return url
    */
   public void setUrl(String  url) {
     this.url = url;
   }

    /**
     * This is the getter method this will return the attribute value.
     * Configuration for user-agent cache used in bot management.
     * Field introduced in 21.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return userAgentCacheConfig
     */
    public UserAgentCacheConfig getUserAgentCacheConfig() {
        return userAgentCacheConfig;
    }

    /**
     * This is the setter method to the attribute.
     * Configuration for user-agent cache used in bot management.
     * Field introduced in 21.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param userAgentCacheConfig set the userAgentCacheConfig.
     */
    public void setUserAgentCacheConfig(UserAgentCacheConfig userAgentCacheConfig) {
        this.userAgentCacheConfig = userAgentCacheConfig;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return uuid
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * This is the setter method to the attribute.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param uuid set the uuid.
     */
    public void setUuid(String  uuid) {
        this.uuid = uuid;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 180.
     * @return vnicOpFailTime
     */
    public Integer getVnicOpFailTime() {
        return vnicOpFailTime;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 180.
     * @param vnicOpFailTime set the vnicOpFailTime.
     */
    public void setVnicOpFailTime(Integer  vnicOpFailTime) {
        this.vnicOpFailTime = vnicOpFailTime;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return vsAwaitingSeTimeout
     */
    public Integer getVsAwaitingSeTimeout() {
        return vsAwaitingSeTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param vsAwaitingSeTimeout set the vsAwaitingSeTimeout.
     */
    public void setVsAwaitingSeTimeout(Integer  vsAwaitingSeTimeout) {
        this.vsAwaitingSeTimeout = vsAwaitingSeTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Period for rotate vs keys job.
     * Allowed values are 1-1051200.
     * Special values are 0 - disabled.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 360.
     * @return vsKeyRotatePeriod
     */
    public Integer getVsKeyRotatePeriod() {
        return vsKeyRotatePeriod;
    }

    /**
     * This is the setter method to the attribute.
     * Period for rotate vs keys job.
     * Allowed values are 1-1051200.
     * Special values are 0 - disabled.
     * Unit is min.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 360.
     * @param vsKeyRotatePeriod set the vsKeyRotatePeriod.
     */
    public void setVsKeyRotatePeriod(Integer  vsKeyRotatePeriod) {
        this.vsKeyRotatePeriod = vsKeyRotatePeriod;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Interval for checking scaleout_ready status while controller is waiting for scaleoutready rpc from the service engine.
     * Field introduced in 18.2.2.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return vsScaleoutReadyCheckInterval
     */
    public Integer getVsScaleoutReadyCheckInterval() {
        return vsScaleoutReadyCheckInterval;
    }

    /**
     * This is the setter method to the attribute.
     * Interval for checking scaleout_ready status while controller is waiting for scaleoutready rpc from the service engine.
     * Field introduced in 18.2.2.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param vsScaleoutReadyCheckInterval set the vsScaleoutReadyCheckInterval.
     */
    public void setVsScaleoutReadyCheckInterval(Integer  vsScaleoutReadyCheckInterval) {
        this.vsScaleoutReadyCheckInterval = vsScaleoutReadyCheckInterval;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Time to wait before marking attach ip operation on an se as failed.
     * Field introduced in 17.2.2.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 600.
     * @return vsSeAttachIpFail
     */
    public Integer getVsSeAttachIpFail() {
        return vsSeAttachIpFail;
    }

    /**
     * This is the setter method to the attribute.
     * Time to wait before marking attach ip operation on an se as failed.
     * Field introduced in 17.2.2.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 600.
     * @param vsSeAttachIpFail set the vsSeAttachIpFail.
     */
    public void setVsSeAttachIpFail(Integer  vsSeAttachIpFail) {
        this.vsSeAttachIpFail = vsSeAttachIpFail;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 480.
     * @return vsSeBootupFail
     */
    public Integer getVsSeBootupFail() {
        return vsSeBootupFail;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 480.
     * @param vsSeBootupFail set the vsSeBootupFail.
     */
    public void setVsSeBootupFail(Integer  vsSeBootupFail) {
        this.vsSeBootupFail = vsSeBootupFail;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Wait for longer for patch ses to boot up.
     * Field introduced in 30.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 600.
     * @return vsSeBootupFailPatch
     */
    public Integer getVsSeBootupFailPatch() {
        return vsSeBootupFailPatch;
    }

    /**
     * This is the setter method to the attribute.
     * Wait for longer for patch ses to boot up.
     * Field introduced in 30.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 600.
     * @param vsSeBootupFailPatch set the vsSeBootupFailPatch.
     */
    public void setVsSeBootupFailPatch(Integer  vsSeBootupFailPatch) {
        this.vsSeBootupFailPatch = vsSeBootupFailPatch;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1500.
     * @return vsSeCreateFail
     */
    public Integer getVsSeCreateFail() {
        return vsSeCreateFail;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1500.
     * @param vsSeCreateFail set the vsSeCreateFail.
     */
    public void setVsSeCreateFail(Integer  vsSeCreateFail) {
        this.vsSeCreateFail = vsSeCreateFail;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Time to wait before marking license reservation operation for an se as failed.
     * Field introduced in 32.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 30.
     * @return vsSeLicenseReservationFail
     */
    public Integer getVsSeLicenseReservationFail() {
        return vsSeLicenseReservationFail;
    }

    /**
     * This is the setter method to the attribute.
     * Time to wait before marking license reservation operation for an se as failed.
     * Field introduced in 32.1.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 30.
     * @param vsSeLicenseReservationFail set the vsSeLicenseReservationFail.
     */
    public void setVsSeLicenseReservationFail(Integer  vsSeLicenseReservationFail) {
        this.vsSeLicenseReservationFail = vsSeLicenseReservationFail;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @return vsSePingFail
     */
    public Integer getVsSePingFail() {
        return vsSePingFail;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 60.
     * @param vsSePingFail set the vsSePingFail.
     */
    public void setVsSePingFail(Integer  vsSePingFail) {
        this.vsSePingFail = vsSePingFail;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @return vsSeVnicFail
     */
    public Integer getVsSeVnicFail() {
        return vsSeVnicFail;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @param vsSeVnicFail set the vsSeVnicFail.
     */
    public void setVsSeVnicFail(Integer  vsSeVnicFail) {
        this.vsSeVnicFail = vsSeVnicFail;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @return vsSeVnicIpFail
     */
    public Integer getVsSeVnicIpFail() {
        return vsSeVnicIpFail;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @param vsSeVnicIpFail set the vsSeVnicIpFail.
     */
    public void setVsSeVnicIpFail(Integer  vsSeVnicIpFail) {
        this.vsSeVnicIpFail = vsSeVnicIpFail;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Vsphere ha monitor detection timeout.
     * If vsphere_ha_enabled is true and the controller is not able to reach the se, placement will wait for this duration for vsphere_ha_inprogress to
     * be marked true before taking corrective action.
     * Field introduced in 20.1.7, 21.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @return vsphereHaDetectionTimeout
     */
    public Integer getVsphereHaDetectionTimeout() {
        return vsphereHaDetectionTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Vsphere ha monitor detection timeout.
     * If vsphere_ha_enabled is true and the controller is not able to reach the se, placement will wait for this duration for vsphere_ha_inprogress to
     * be marked true before taking corrective action.
     * Field introduced in 20.1.7, 21.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 120.
     * @param vsphereHaDetectionTimeout set the vsphereHaDetectionTimeout.
     */
    public void setVsphereHaDetectionTimeout(Integer  vsphereHaDetectionTimeout) {
        this.vsphereHaDetectionTimeout = vsphereHaDetectionTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Vsphere ha monitor recovery timeout.
     * Once vsphere_ha_inprogress is set to true (meaning host failure detected and vsphere ha will recover the service engine), placement will wait for
     * at least this duration for the se to reconnect to the controller before taking corrective action.
     * Field introduced in 20.1.7, 21.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 480.
     * @return vsphereHaRecoveryTimeout
     */
    public Integer getVsphereHaRecoveryTimeout() {
        return vsphereHaRecoveryTimeout;
    }

    /**
     * This is the setter method to the attribute.
     * Vsphere ha monitor recovery timeout.
     * Once vsphere_ha_inprogress is set to true (meaning host failure detected and vsphere ha will recover the service engine), placement will wait for
     * at least this duration for the se to reconnect to the controller before taking corrective action.
     * Field introduced in 20.1.7, 21.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 480.
     * @param vsphereHaRecoveryTimeout set the vsphereHaRecoveryTimeout.
     */
    public void setVsphereHaRecoveryTimeout(Integer  vsphereHaRecoveryTimeout) {
        this.vsphereHaRecoveryTimeout = vsphereHaRecoveryTimeout;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Vsphere ha monitor timer interval for sending cc_check_se_status to cloud connector.
     * Field introduced in 20.1.7, 21.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 20.
     * @return vsphereHaTimerInterval
     */
    public Integer getVsphereHaTimerInterval() {
        return vsphereHaTimerInterval;
    }

    /**
     * This is the setter method to the attribute.
     * Vsphere ha monitor timer interval for sending cc_check_se_status to cloud connector.
     * Field introduced in 20.1.7, 21.1.3.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 20.
     * @param vsphereHaTimerInterval set the vsphereHaTimerInterval.
     */
    public void setVsphereHaTimerInterval(Integer  vsphereHaTimerInterval) {
        this.vsphereHaTimerInterval = vsphereHaTimerInterval;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 480.
     * @return warmstartSeReconnectWaitTime
     */
    public Integer getWarmstartSeReconnectWaitTime() {
        return warmstartSeReconnectWaitTime;
    }

    /**
     * This is the setter method to the attribute.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 480.
     * @param warmstartSeReconnectWaitTime set the warmstartSeReconnectWaitTime.
     */
    public void setWarmstartSeReconnectWaitTime(Integer  warmstartSeReconnectWaitTime) {
        this.warmstartSeReconnectWaitTime = warmstartSeReconnectWaitTime;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Timeout for warmstart vs resync.
     * Field introduced in 18.1.4, 18.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @return warmstartVsResyncWaitTime
     */
    public Integer getWarmstartVsResyncWaitTime() {
        return warmstartVsResyncWaitTime;
    }

    /**
     * This is the setter method to the attribute.
     * Timeout for warmstart vs resync.
     * Field introduced in 18.1.4, 18.2.1.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 300.
     * @param warmstartVsResyncWaitTime set the warmstartVsResyncWaitTime.
     */
    public void setWarmstartVsResyncWaitTime(Integer  warmstartVsResyncWaitTime) {
        this.warmstartVsResyncWaitTime = warmstartVsResyncWaitTime;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      ControllerProperties objControllerProperties = (ControllerProperties) o;
      return   Objects.equals(this.uuid, objControllerProperties.uuid)&&
  Objects.equals(this.dummy, objControllerProperties.dummy)&&
  Objects.equals(this.unresponsiveSeReboot, objControllerProperties.unresponsiveSeReboot)&&
  Objects.equals(this.crashedSeReboot, objControllerProperties.crashedSeReboot)&&
  Objects.equals(this.seOfflineDel, objControllerProperties.seOfflineDel)&&
  Objects.equals(this.vsSeCreateFail, objControllerProperties.vsSeCreateFail)&&
  Objects.equals(this.vsSeVnicFail, objControllerProperties.vsSeVnicFail)&&
  Objects.equals(this.vsSeBootupFail, objControllerProperties.vsSeBootupFail)&&
  Objects.equals(this.seVnicCooldown, objControllerProperties.seVnicCooldown)&&
  Objects.equals(this.vsSeVnicIpFail, objControllerProperties.vsSeVnicIpFail)&&
  Objects.equals(this.fatalErrorLeaseTime, objControllerProperties.fatalErrorLeaseTime)&&
  Objects.equals(this.queryHostFail, objControllerProperties.queryHostFail)&&
  Objects.equals(this.vnicOpFailTime, objControllerProperties.vnicOpFailTime)&&
  Objects.equals(this.dnsRefreshPeriod, objControllerProperties.dnsRefreshPeriod)&&
  Objects.equals(this.seCreateTimeout, objControllerProperties.seCreateTimeout)&&
  Objects.equals(this.maxDeadSeInGrp, objControllerProperties.maxDeadSeInGrp)&&
  Objects.equals(this.deadSeDetectionTimer, objControllerProperties.deadSeDetectionTimer)&&
  Objects.equals(this.apiIdleTimeout, objControllerProperties.apiIdleTimeout)&&
  Objects.equals(this.clusterIpGratuitousArpPeriod, objControllerProperties.clusterIpGratuitousArpPeriod)&&
  Objects.equals(this.vsKeyRotatePeriod, objControllerProperties.vsKeyRotatePeriod)&&
  Objects.equals(this.secureChannelControllerTokenTimeout, objControllerProperties.secureChannelControllerTokenTimeout)&&
  Objects.equals(this.secureChannelSeTokenTimeout, objControllerProperties.secureChannelSeTokenTimeout)&&
  Objects.equals(this.maxSeqVnicFailures, objControllerProperties.maxSeqVnicFailures)&&
  Objects.equals(this.vsAwaitingSeTimeout, objControllerProperties.vsAwaitingSeTimeout)&&
  Objects.equals(this.secureChannelCleanupTimeout, objControllerProperties.secureChannelCleanupTimeout)&&
  Objects.equals(this.attachIpRetryInterval, objControllerProperties.attachIpRetryInterval)&&
  Objects.equals(this.attachIpRetryLimit, objControllerProperties.attachIpRetryLimit)&&
  Objects.equals(this.persistenceKeyRotatePeriod, objControllerProperties.persistenceKeyRotatePeriod)&&
  Objects.equals(this.allowUnauthenticatedApis, objControllerProperties.allowUnauthenticatedApis)&&
  Objects.equals(this.warmstartSeReconnectWaitTime, objControllerProperties.warmstartSeReconnectWaitTime)&&
  Objects.equals(this.vsSePingFail, objControllerProperties.vsSePingFail)&&
  Objects.equals(this.seFailoverAttemptInterval, objControllerProperties.seFailoverAttemptInterval)&&
  Objects.equals(this.maxPcapPerTenant, objControllerProperties.maxPcapPerTenant)&&
  Objects.equals(this.sslCertificateExpiryWarningDays, objControllerProperties.sslCertificateExpiryWarningDays)&&
  Objects.equals(this.allowIpForwarding, objControllerProperties.allowIpForwarding)&&
  Objects.equals(this.appviewxCompatMode, objControllerProperties.appviewxCompatMode)&&
  Objects.equals(this.upgradeDnsTtl, objControllerProperties.upgradeDnsTtl)&&
  Objects.equals(this.portalToken, objControllerProperties.portalToken)&&
  Objects.equals(this.vsSeAttachIpFail, objControllerProperties.vsSeAttachIpFail)&&
  Objects.equals(this.maxSeqAttachIpFailures, objControllerProperties.maxSeqAttachIpFailures)&&
  Objects.equals(this.safenetHsmVersion, objControllerProperties.safenetHsmVersion)&&
  Objects.equals(this.cleanupExpiredAuthtokenTimeoutPeriod, objControllerProperties.cleanupExpiredAuthtokenTimeoutPeriod)&&
  Objects.equals(this.cleanupSessionsTimeoutPeriod, objControllerProperties.cleanupSessionsTimeoutPeriod)&&
  Objects.equals(this.consistencyCheckTimeoutPeriod, objControllerProperties.consistencyCheckTimeoutPeriod)&&
  Objects.equals(this.processLockedUseraccountsTimeoutPeriod, objControllerProperties.processLockedUseraccountsTimeoutPeriod)&&
  Objects.equals(this.processPkiProfileTimeoutPeriod, objControllerProperties.processPkiProfileTimeoutPeriod)&&
  Objects.equals(this.enableMemoryBalancer, objControllerProperties.enableMemoryBalancer)&&
  Objects.equals(this.warmstartVsResyncWaitTime, objControllerProperties.warmstartVsResyncWaitTime)&&
  Objects.equals(this.apiPerfLoggingThreshold, objControllerProperties.apiPerfLoggingThreshold)&&
  Objects.equals(this.seFromMarketplace, objControllerProperties.seFromMarketplace)&&
  Objects.equals(this.cloudReconcile, objControllerProperties.cloudReconcile)&&
  Objects.equals(this.enableApiSharding, objControllerProperties.enableApiSharding)&&
  Objects.equals(this.vsScaleoutReadyCheckInterval, objControllerProperties.vsScaleoutReadyCheckInterval)&&
  Objects.equals(this.sharedSslCertificates, objControllerProperties.sharedSslCertificates)&&
  Objects.equals(this.defaultMinimumApiTimeout, objControllerProperties.defaultMinimumApiTimeout)&&
  Objects.equals(this.permissionScopedSharedAdminNetworks, objControllerProperties.permissionScopedSharedAdminNetworks)&&
  Objects.equals(this.allowAdminNetworkUpdates, objControllerProperties.allowAdminNetworkUpdates)&&
  Objects.equals(this.seSpawnRetryInterval, objControllerProperties.seSpawnRetryInterval)&&
  Objects.equals(this.maxSeSpawnIntervalDelay, objControllerProperties.maxSeSpawnIntervalDelay)&&
  Objects.equals(this.portalRequestRateLimit, objControllerProperties.portalRequestRateLimit)&&
  Objects.equals(this.portalRequestBurstLimit, objControllerProperties.portalRequestBurstLimit)&&
  Objects.equals(this.federatedDatastoreCleanupDuration, objControllerProperties.federatedDatastoreCleanupDuration)&&
  Objects.equals(this.editSystemLimits, objControllerProperties.editSystemLimits)&&
  Objects.equals(this.fileObjectCleanupPeriod, objControllerProperties.fileObjectCleanupPeriod)&&
  Objects.equals(this.upgradeSePerVsScaleOpsTxnTime, objControllerProperties.upgradeSePerVsScaleOpsTxnTime)&&
  Objects.equals(this.maxThreadsCcVipBgWorker, objControllerProperties.maxThreadsCcVipBgWorker)&&
  Objects.equals(this.asyncPatchMergePeriod, objControllerProperties.asyncPatchMergePeriod)&&
  Objects.equals(this.asyncPatchRequestCleanupDuration, objControllerProperties.asyncPatchRequestCleanupDuration)&&
  Objects.equals(this.controllerResourceInfoCollectionPeriod, objControllerProperties.controllerResourceInfoCollectionPeriod)&&
  Objects.equals(this.seVnicGcWaitTime, objControllerProperties.seVnicGcWaitTime)&&
  Objects.equals(this.resmgrLogCachingPeriod, objControllerProperties.resmgrLogCachingPeriod)&&
  Objects.equals(this.userAgentCacheConfig, objControllerProperties.userAgentCacheConfig)&&
  Objects.equals(this.delOfflineSeAfterRebootDelay, objControllerProperties.delOfflineSeAfterRebootDelay)&&
  Objects.equals(this.enableResmgrLogCachePrint, objControllerProperties.enableResmgrLogCachePrint)&&
  Objects.equals(this.enablePerProcessStop, objControllerProperties.enablePerProcessStop)&&
  Objects.equals(this.checkVsvipFqdnSyntax, objControllerProperties.checkVsvipFqdnSyntax)&&
  Objects.equals(this.vsphereHaTimerInterval, objControllerProperties.vsphereHaTimerInterval)&&
  Objects.equals(this.vsphereHaDetectionTimeout, objControllerProperties.vsphereHaDetectionTimeout)&&
  Objects.equals(this.vsphereHaRecoveryTimeout, objControllerProperties.vsphereHaRecoveryTimeout)&&
  Objects.equals(this.detachIpRetryInterval, objControllerProperties.detachIpRetryInterval)&&
  Objects.equals(this.detachIpRetryLimit, objControllerProperties.detachIpRetryLimit)&&
  Objects.equals(this.detachIpTimeout, objControllerProperties.detachIpTimeout)&&
  Objects.equals(this.restrictCloudReadAccess, objControllerProperties.restrictCloudReadAccess)&&
  Objects.equals(this.updateDnsEntryTimeout, objControllerProperties.updateDnsEntryTimeout)&&
  Objects.equals(this.updateDnsEntryRetryLimit, objControllerProperties.updateDnsEntryRetryLimit)&&
  Objects.equals(this.seUpgradeFlowCleanupTimeout, objControllerProperties.seUpgradeFlowCleanupTimeout)&&
  Objects.equals(this.falsePositiveLearningConfig, objControllerProperties.falsePositiveLearningConfig)&&
  Objects.equals(this.gslbPurgeBatchSize, objControllerProperties.gslbPurgeBatchSize)&&
  Objects.equals(this.gslbPurgeSleepTimeMs, objControllerProperties.gslbPurgeSleepTimeMs)&&
  Objects.equals(this.postgresVacuumPeriod, objControllerProperties.postgresVacuumPeriod)&&
  Objects.equals(this.ignoreVrfInNetworksubnetlist, objControllerProperties.ignoreVrfInNetworksubnetlist)&&
  Objects.equals(this.vsSeBootupFailPatch, objControllerProperties.vsSeBootupFailPatch)&&
  Objects.equals(this.softMinMemPerSeLimit, objControllerProperties.softMinMemPerSeLimit)&&
  Objects.equals(this.cloudReconcileInterval, objControllerProperties.cloudReconcileInterval)&&
  Objects.equals(this.cloudDiscoveryInterval, objControllerProperties.cloudDiscoveryInterval)&&
  Objects.equals(this.fileobjectMaxFileVersions, objControllerProperties.fileobjectMaxFileVersions)&&
  Objects.equals(this.eventManagerProcessingTimeThreshold, objControllerProperties.eventManagerProcessingTimeThreshold)&&
  Objects.equals(this.eventManagerMaxSubscribers, objControllerProperties.eventManagerMaxSubscribers)&&
  Objects.equals(this.eventManagerMaxGoroutines, objControllerProperties.eventManagerMaxGoroutines)&&
  Objects.equals(this.alertManagerUseEvms, objControllerProperties.alertManagerUseEvms)&&
  Objects.equals(this.enableNsxStreamingAgent, objControllerProperties.enableNsxStreamingAgent)&&
  Objects.equals(this.statecacheProperties, objControllerProperties.statecacheProperties)&&
  Objects.equals(this.skipBeegoPerfCollection, objControllerProperties.skipBeegoPerfCollection)&&
  Objects.equals(this.archiveRetentionFrameworkPeriod, objControllerProperties.archiveRetentionFrameworkPeriod)&&
  Objects.equals(this.gslbFileobjectMaxVersionCount, objControllerProperties.gslbFileobjectMaxVersionCount)&&
  Objects.equals(this.telemetryInterval, objControllerProperties.telemetryInterval)&&
  Objects.equals(this.logRecordsAllocatedSize, objControllerProperties.logRecordsAllocatedSize)&&
  Objects.equals(this.logRecordsPurgeInterval, objControllerProperties.logRecordsPurgeInterval)&&
  Objects.equals(this.asyncCertChainingInterval, objControllerProperties.asyncCertChainingInterval)&&
  Objects.equals(this.logRecordsFrequentCleanupEventGenerationThreshold, objControllerProperties.logRecordsFrequentCleanupEventGenerationThreshold)&&
  Objects.equals(this.logRecordsCleanupTargetPercentage, objControllerProperties.logRecordsCleanupTargetPercentage)&&
  Objects.equals(this.logRecordsAllocationPercentageForEvents, objControllerProperties.logRecordsAllocationPercentageForEvents)&&
  Objects.equals(this.eventManagerFileModifiedTsFilter, objControllerProperties.eventManagerFileModifiedTsFilter)&&
  Objects.equals(this.certRotationJwtRetentionDays, objControllerProperties.certRotationJwtRetentionDays)&&
  Objects.equals(this.ccUserPasswordRotationJobPeriod, objControllerProperties.ccUserPasswordRotationJobPeriod)&&
  Objects.equals(this.ccUserPasswordExpiryDays, objControllerProperties.ccUserPasswordExpiryDays)&&
  Objects.equals(this.enableStreamingBasedNsxIpGroupSync, objControllerProperties.enableStreamingBasedNsxIpGroupSync)&&
  Objects.equals(this.vsSeLicenseReservationFail, objControllerProperties.vsSeLicenseReservationFail)&&
  Objects.equals(this.promotedLogFields, objControllerProperties.promotedLogFields)&&
  Objects.equals(this.ipglsClientCacheSize, objControllerProperties.ipglsClientCacheSize)&&
  Objects.equals(this.ipglsClientCacheTtlMinutes, objControllerProperties.ipglsClientCacheTtlMinutes)&&
  Objects.equals(this.eventManagerApiRateLimitPerMin, objControllerProperties.eventManagerApiRateLimitPerMin)&&
  Objects.equals(this.clockSkewConfig, objControllerProperties.clockSkewConfig)&&
  Objects.equals(this.oidcControllerClientSecretJobPeriod, objControllerProperties.oidcControllerClientSecretJobPeriod)&&
  Objects.equals(this.oauth2ClientSecretRotationPolicy, objControllerProperties.oauth2ClientSecretRotationPolicy);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class ControllerProperties {\n");
                  sb.append("    alertManagerUseEvms: ").append(toIndentedString(alertManagerUseEvms)).append("\n");
                        sb.append("    allowAdminNetworkUpdates: ").append(toIndentedString(allowAdminNetworkUpdates)).append("\n");
                        sb.append("    allowIpForwarding: ").append(toIndentedString(allowIpForwarding)).append("\n");
                        sb.append("    allowUnauthenticatedApis: ").append(toIndentedString(allowUnauthenticatedApis)).append("\n");
                        sb.append("    apiIdleTimeout: ").append(toIndentedString(apiIdleTimeout)).append("\n");
                        sb.append("    apiPerfLoggingThreshold: ").append(toIndentedString(apiPerfLoggingThreshold)).append("\n");
                        sb.append("    appviewxCompatMode: ").append(toIndentedString(appviewxCompatMode)).append("\n");
                        sb.append("    archiveRetentionFrameworkPeriod: ").append(toIndentedString(archiveRetentionFrameworkPeriod)).append("\n");
                        sb.append("    asyncCertChainingInterval: ").append(toIndentedString(asyncCertChainingInterval)).append("\n");
                        sb.append("    asyncPatchMergePeriod: ").append(toIndentedString(asyncPatchMergePeriod)).append("\n");
                        sb.append("    asyncPatchRequestCleanupDuration: ").append(toIndentedString(asyncPatchRequestCleanupDuration)).append("\n");
                        sb.append("    attachIpRetryInterval: ").append(toIndentedString(attachIpRetryInterval)).append("\n");
                        sb.append("    attachIpRetryLimit: ").append(toIndentedString(attachIpRetryLimit)).append("\n");
                        sb.append("    ccUserPasswordExpiryDays: ").append(toIndentedString(ccUserPasswordExpiryDays)).append("\n");
                        sb.append("    ccUserPasswordRotationJobPeriod: ").append(toIndentedString(ccUserPasswordRotationJobPeriod)).append("\n");
                        sb.append("    certRotationJwtRetentionDays: ").append(toIndentedString(certRotationJwtRetentionDays)).append("\n");
                        sb.append("    checkVsvipFqdnSyntax: ").append(toIndentedString(checkVsvipFqdnSyntax)).append("\n");
                        sb.append("    cleanupExpiredAuthtokenTimeoutPeriod: ").append(toIndentedString(cleanupExpiredAuthtokenTimeoutPeriod)).append("\n");
                        sb.append("    cleanupSessionsTimeoutPeriod: ").append(toIndentedString(cleanupSessionsTimeoutPeriod)).append("\n");
                        sb.append("    clockSkewConfig: ").append(toIndentedString(clockSkewConfig)).append("\n");
                        sb.append("    cloudDiscoveryInterval: ").append(toIndentedString(cloudDiscoveryInterval)).append("\n");
                        sb.append("    cloudReconcile: ").append(toIndentedString(cloudReconcile)).append("\n");
                        sb.append("    cloudReconcileInterval: ").append(toIndentedString(cloudReconcileInterval)).append("\n");
                        sb.append("    clusterIpGratuitousArpPeriod: ").append(toIndentedString(clusterIpGratuitousArpPeriod)).append("\n");
                        sb.append("    consistencyCheckTimeoutPeriod: ").append(toIndentedString(consistencyCheckTimeoutPeriod)).append("\n");
                        sb.append("    controllerResourceInfoCollectionPeriod: ").append(toIndentedString(controllerResourceInfoCollectionPeriod)).append("\n");
                        sb.append("    crashedSeReboot: ").append(toIndentedString(crashedSeReboot)).append("\n");
                        sb.append("    deadSeDetectionTimer: ").append(toIndentedString(deadSeDetectionTimer)).append("\n");
                        sb.append("    defaultMinimumApiTimeout: ").append(toIndentedString(defaultMinimumApiTimeout)).append("\n");
                        sb.append("    delOfflineSeAfterRebootDelay: ").append(toIndentedString(delOfflineSeAfterRebootDelay)).append("\n");
                        sb.append("    detachIpRetryInterval: ").append(toIndentedString(detachIpRetryInterval)).append("\n");
                        sb.append("    detachIpRetryLimit: ").append(toIndentedString(detachIpRetryLimit)).append("\n");
                        sb.append("    detachIpTimeout: ").append(toIndentedString(detachIpTimeout)).append("\n");
                        sb.append("    dnsRefreshPeriod: ").append(toIndentedString(dnsRefreshPeriod)).append("\n");
                        sb.append("    dummy: ").append(toIndentedString(dummy)).append("\n");
                        sb.append("    editSystemLimits: ").append(toIndentedString(editSystemLimits)).append("\n");
                        sb.append("    enableApiSharding: ").append(toIndentedString(enableApiSharding)).append("\n");
                        sb.append("    enableMemoryBalancer: ").append(toIndentedString(enableMemoryBalancer)).append("\n");
                        sb.append("    enableNsxStreamingAgent: ").append(toIndentedString(enableNsxStreamingAgent)).append("\n");
                        sb.append("    enablePerProcessStop: ").append(toIndentedString(enablePerProcessStop)).append("\n");
                        sb.append("    enableResmgrLogCachePrint: ").append(toIndentedString(enableResmgrLogCachePrint)).append("\n");
                        sb.append("    enableStreamingBasedNsxIpGroupSync: ").append(toIndentedString(enableStreamingBasedNsxIpGroupSync)).append("\n");
                        sb.append("    eventManagerApiRateLimitPerMin: ").append(toIndentedString(eventManagerApiRateLimitPerMin)).append("\n");
                        sb.append("    eventManagerFileModifiedTsFilter: ").append(toIndentedString(eventManagerFileModifiedTsFilter)).append("\n");
                        sb.append("    eventManagerMaxGoroutines: ").append(toIndentedString(eventManagerMaxGoroutines)).append("\n");
                        sb.append("    eventManagerMaxSubscribers: ").append(toIndentedString(eventManagerMaxSubscribers)).append("\n");
                        sb.append("    eventManagerProcessingTimeThreshold: ").append(toIndentedString(eventManagerProcessingTimeThreshold)).append("\n");
                        sb.append("    falsePositiveLearningConfig: ").append(toIndentedString(falsePositiveLearningConfig)).append("\n");
                        sb.append("    fatalErrorLeaseTime: ").append(toIndentedString(fatalErrorLeaseTime)).append("\n");
                        sb.append("    federatedDatastoreCleanupDuration: ").append(toIndentedString(federatedDatastoreCleanupDuration)).append("\n");
                        sb.append("    fileObjectCleanupPeriod: ").append(toIndentedString(fileObjectCleanupPeriod)).append("\n");
                        sb.append("    fileobjectMaxFileVersions: ").append(toIndentedString(fileobjectMaxFileVersions)).append("\n");
                        sb.append("    gslbFileobjectMaxVersionCount: ").append(toIndentedString(gslbFileobjectMaxVersionCount)).append("\n");
                        sb.append("    gslbPurgeBatchSize: ").append(toIndentedString(gslbPurgeBatchSize)).append("\n");
                        sb.append("    gslbPurgeSleepTimeMs: ").append(toIndentedString(gslbPurgeSleepTimeMs)).append("\n");
                        sb.append("    ignoreVrfInNetworksubnetlist: ").append(toIndentedString(ignoreVrfInNetworksubnetlist)).append("\n");
                        sb.append("    ipglsClientCacheSize: ").append(toIndentedString(ipglsClientCacheSize)).append("\n");
                        sb.append("    ipglsClientCacheTtlMinutes: ").append(toIndentedString(ipglsClientCacheTtlMinutes)).append("\n");
                        sb.append("    logRecordsAllocatedSize: ").append(toIndentedString(logRecordsAllocatedSize)).append("\n");
                        sb.append("    logRecordsAllocationPercentageForEvents: ").append(toIndentedString(logRecordsAllocationPercentageForEvents)).append("\n");
                        sb.append("    logRecordsCleanupTargetPercentage: ").append(toIndentedString(logRecordsCleanupTargetPercentage)).append("\n");
                        sb.append("    logRecordsFrequentCleanupEventGenerationThreshold: ").append(toIndentedString(logRecordsFrequentCleanupEventGenerationThreshold)).append("\n");
                        sb.append("    logRecordsPurgeInterval: ").append(toIndentedString(logRecordsPurgeInterval)).append("\n");
                        sb.append("    maxDeadSeInGrp: ").append(toIndentedString(maxDeadSeInGrp)).append("\n");
                        sb.append("    maxPcapPerTenant: ").append(toIndentedString(maxPcapPerTenant)).append("\n");
                        sb.append("    maxSeSpawnIntervalDelay: ").append(toIndentedString(maxSeSpawnIntervalDelay)).append("\n");
                        sb.append("    maxSeqAttachIpFailures: ").append(toIndentedString(maxSeqAttachIpFailures)).append("\n");
                        sb.append("    maxSeqVnicFailures: ").append(toIndentedString(maxSeqVnicFailures)).append("\n");
                        sb.append("    maxThreadsCcVipBgWorker: ").append(toIndentedString(maxThreadsCcVipBgWorker)).append("\n");
                        sb.append("    oauth2ClientSecretRotationPolicy: ").append(toIndentedString(oauth2ClientSecretRotationPolicy)).append("\n");
                        sb.append("    oidcControllerClientSecretJobPeriod: ").append(toIndentedString(oidcControllerClientSecretJobPeriod)).append("\n");
                        sb.append("    permissionScopedSharedAdminNetworks: ").append(toIndentedString(permissionScopedSharedAdminNetworks)).append("\n");
                        sb.append("    persistenceKeyRotatePeriod: ").append(toIndentedString(persistenceKeyRotatePeriod)).append("\n");
                        sb.append("    portalRequestBurstLimit: ").append(toIndentedString(portalRequestBurstLimit)).append("\n");
                        sb.append("    portalRequestRateLimit: ").append(toIndentedString(portalRequestRateLimit)).append("\n");
                        sb.append("    portalToken: ").append(toIndentedString(portalToken)).append("\n");
                        sb.append("    postgresVacuumPeriod: ").append(toIndentedString(postgresVacuumPeriod)).append("\n");
                        sb.append("    processLockedUseraccountsTimeoutPeriod: ").append(toIndentedString(processLockedUseraccountsTimeoutPeriod)).append("\n");
                        sb.append("    processPkiProfileTimeoutPeriod: ").append(toIndentedString(processPkiProfileTimeoutPeriod)).append("\n");
                        sb.append("    promotedLogFields: ").append(toIndentedString(promotedLogFields)).append("\n");
                        sb.append("    queryHostFail: ").append(toIndentedString(queryHostFail)).append("\n");
                        sb.append("    resmgrLogCachingPeriod: ").append(toIndentedString(resmgrLogCachingPeriod)).append("\n");
                        sb.append("    restrictCloudReadAccess: ").append(toIndentedString(restrictCloudReadAccess)).append("\n");
                        sb.append("    safenetHsmVersion: ").append(toIndentedString(safenetHsmVersion)).append("\n");
                        sb.append("    seCreateTimeout: ").append(toIndentedString(seCreateTimeout)).append("\n");
                        sb.append("    seFailoverAttemptInterval: ").append(toIndentedString(seFailoverAttemptInterval)).append("\n");
                        sb.append("    seFromMarketplace: ").append(toIndentedString(seFromMarketplace)).append("\n");
                        sb.append("    seOfflineDel: ").append(toIndentedString(seOfflineDel)).append("\n");
                        sb.append("    seSpawnRetryInterval: ").append(toIndentedString(seSpawnRetryInterval)).append("\n");
                        sb.append("    seUpgradeFlowCleanupTimeout: ").append(toIndentedString(seUpgradeFlowCleanupTimeout)).append("\n");
                        sb.append("    seVnicCooldown: ").append(toIndentedString(seVnicCooldown)).append("\n");
                        sb.append("    seVnicGcWaitTime: ").append(toIndentedString(seVnicGcWaitTime)).append("\n");
                        sb.append("    secureChannelCleanupTimeout: ").append(toIndentedString(secureChannelCleanupTimeout)).append("\n");
                        sb.append("    secureChannelControllerTokenTimeout: ").append(toIndentedString(secureChannelControllerTokenTimeout)).append("\n");
                        sb.append("    secureChannelSeTokenTimeout: ").append(toIndentedString(secureChannelSeTokenTimeout)).append("\n");
                        sb.append("    sharedSslCertificates: ").append(toIndentedString(sharedSslCertificates)).append("\n");
                        sb.append("    skipBeegoPerfCollection: ").append(toIndentedString(skipBeegoPerfCollection)).append("\n");
                        sb.append("    softMinMemPerSeLimit: ").append(toIndentedString(softMinMemPerSeLimit)).append("\n");
                        sb.append("    sslCertificateExpiryWarningDays: ").append(toIndentedString(sslCertificateExpiryWarningDays)).append("\n");
                        sb.append("    statecacheProperties: ").append(toIndentedString(statecacheProperties)).append("\n");
                        sb.append("    telemetryInterval: ").append(toIndentedString(telemetryInterval)).append("\n");
                        sb.append("    unresponsiveSeReboot: ").append(toIndentedString(unresponsiveSeReboot)).append("\n");
                        sb.append("    updateDnsEntryRetryLimit: ").append(toIndentedString(updateDnsEntryRetryLimit)).append("\n");
                        sb.append("    updateDnsEntryTimeout: ").append(toIndentedString(updateDnsEntryTimeout)).append("\n");
                        sb.append("    upgradeDnsTtl: ").append(toIndentedString(upgradeDnsTtl)).append("\n");
                        sb.append("    upgradeSePerVsScaleOpsTxnTime: ").append(toIndentedString(upgradeSePerVsScaleOpsTxnTime)).append("\n");
                                    sb.append("    userAgentCacheConfig: ").append(toIndentedString(userAgentCacheConfig)).append("\n");
                        sb.append("    uuid: ").append(toIndentedString(uuid)).append("\n");
                        sb.append("    vnicOpFailTime: ").append(toIndentedString(vnicOpFailTime)).append("\n");
                        sb.append("    vsAwaitingSeTimeout: ").append(toIndentedString(vsAwaitingSeTimeout)).append("\n");
                        sb.append("    vsKeyRotatePeriod: ").append(toIndentedString(vsKeyRotatePeriod)).append("\n");
                        sb.append("    vsScaleoutReadyCheckInterval: ").append(toIndentedString(vsScaleoutReadyCheckInterval)).append("\n");
                        sb.append("    vsSeAttachIpFail: ").append(toIndentedString(vsSeAttachIpFail)).append("\n");
                        sb.append("    vsSeBootupFail: ").append(toIndentedString(vsSeBootupFail)).append("\n");
                        sb.append("    vsSeBootupFailPatch: ").append(toIndentedString(vsSeBootupFailPatch)).append("\n");
                        sb.append("    vsSeCreateFail: ").append(toIndentedString(vsSeCreateFail)).append("\n");
                        sb.append("    vsSeLicenseReservationFail: ").append(toIndentedString(vsSeLicenseReservationFail)).append("\n");
                        sb.append("    vsSePingFail: ").append(toIndentedString(vsSePingFail)).append("\n");
                        sb.append("    vsSeVnicFail: ").append(toIndentedString(vsSeVnicFail)).append("\n");
                        sb.append("    vsSeVnicIpFail: ").append(toIndentedString(vsSeVnicIpFail)).append("\n");
                        sb.append("    vsphereHaDetectionTimeout: ").append(toIndentedString(vsphereHaDetectionTimeout)).append("\n");
                        sb.append("    vsphereHaRecoveryTimeout: ").append(toIndentedString(vsphereHaRecoveryTimeout)).append("\n");
                        sb.append("    vsphereHaTimerInterval: ").append(toIndentedString(vsphereHaTimerInterval)).append("\n");
                        sb.append("    warmstartSeReconnectWaitTime: ").append(toIndentedString(warmstartSeReconnectWaitTime)).append("\n");
                        sb.append("    warmstartVsResyncWaitTime: ").append(toIndentedString(warmstartVsResyncWaitTime)).append("\n");
                  sb.append("}");
      return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(java.lang.Object o) {
      if (o == null) {
          return "null";
      }
      return o.toString().replace("\n", "\n    ");
    }
}
