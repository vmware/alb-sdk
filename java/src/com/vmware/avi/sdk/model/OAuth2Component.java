/*
 * Copyright 2021 VMware, Inc.
 * SPDX-License-Identifier: Apache License 2.0
 */

package com.vmware.avi.sdk.model;

import java.util.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * The OAuth2Component is a POJO class extends AviRestResource that used for creating
 * OAuth2Component.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OAuth2Component  {
    @JsonProperty("component_id")
    private String componentId;

    @JsonProperty("component_type")
    private String componentType;

    @JsonProperty("fqdn")
    private String fqdn;

    @JsonProperty("last_updated_at")
    private Integer lastUpdatedAt;



    /**
     * This is the getter method this will return the attribute value.
     * Component id of the component.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return componentId
     */
    public String getComponentId() {
        return componentId;
    }

    /**
     * This is the setter method to the attribute.
     * Component id of the component.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param componentId set the componentId.
     */
    public void setComponentId(String  componentId) {
        this.componentId = componentId;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Type of the component.
     * Enum options - OAUTH2_COMPONENT_TYPE_VCENTER, OAUTH2_COMPONENT_TYPE_NSX_MANAGER.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return componentType
     */
    public String getComponentType() {
        return componentType;
    }

    /**
     * This is the setter method to the attribute.
     * Type of the component.
     * Enum options - OAUTH2_COMPONENT_TYPE_VCENTER, OAUTH2_COMPONENT_TYPE_NSX_MANAGER.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param componentType set the componentType.
     */
    public void setComponentType(String  componentType) {
        this.componentType = componentType;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Fqdn of the component.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return fqdn
     */
    public String getFqdn() {
        return fqdn;
    }

    /**
     * This is the setter method to the attribute.
     * Fqdn of the component.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param fqdn set the fqdn.
     */
    public void setFqdn(String  fqdn) {
        this.fqdn = fqdn;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Time the component was last enabled or updated, in seconds since epoch.
     * Field introduced in 32.1.6.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return lastUpdatedAt
     */
    public Integer getLastUpdatedAt() {
        return lastUpdatedAt;
    }

    /**
     * This is the setter method to the attribute.
     * Time the component was last enabled or updated, in seconds since epoch.
     * Field introduced in 32.1.6.
     * Unit is sec.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param lastUpdatedAt set the lastUpdatedAt.
     */
    public void setLastUpdatedAt(Integer  lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      OAuth2Component objOAuth2Component = (OAuth2Component) o;
      return   Objects.equals(this.componentType, objOAuth2Component.componentType)&&
  Objects.equals(this.componentId, objOAuth2Component.componentId)&&
  Objects.equals(this.fqdn, objOAuth2Component.fqdn)&&
  Objects.equals(this.lastUpdatedAt, objOAuth2Component.lastUpdatedAt);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class OAuth2Component {\n");
                  sb.append("    componentId: ").append(toIndentedString(componentId)).append("\n");
                        sb.append("    componentType: ").append(toIndentedString(componentType)).append("\n");
                        sb.append("    fqdn: ").append(toIndentedString(fqdn)).append("\n");
                        sb.append("    lastUpdatedAt: ").append(toIndentedString(lastUpdatedAt)).append("\n");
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
