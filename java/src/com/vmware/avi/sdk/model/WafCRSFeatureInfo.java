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
 * The WafCRSFeatureInfo is a POJO class extends AviRestResource that used for creating
 * WafCRSFeatureInfo.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WafCRSFeatureInfo  {
    @JsonProperty("description")
    private String description;

    @JsonProperty("min_avi_releases")
    private List<String> minAviReleases;

    @JsonProperty("name")
    private String name;



    /**
     * This is the getter method this will return the attribute value.
     * What is missing on systems without this feature.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return description
     */
    public String getDescription() {
        return description;
    }

    /**
     * This is the setter method to the attribute.
     * What is missing on systems without this feature.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param description set the description.
     */
    public void setDescription(String  description) {
        this.description = description;
    }
    /**
     * This is the getter method this will return the attribute value.
     * Minimum avi release per release line that supports this feature, e.g.
     * ['31.2.4', '32.1.3', '32.2.1'].
     * Field introduced in 32.1.6.
     * Maximum of 8 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return minAviReleases
     */
    public List<String> getMinAviReleases() {
        return minAviReleases;
    }

    /**
     * This is the setter method. this will set the minAviReleases
     * Minimum avi release per release line that supports this feature, e.g.
     * ['31.2.4', '32.1.3', '32.2.1'].
     * Field introduced in 32.1.6.
     * Maximum of 8 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return minAviReleases
     */
    public void setMinAviReleases(List<String>  minAviReleases) {
        this.minAviReleases = minAviReleases;
    }

    /**
     * This is the setter method this will set the minAviReleases
     * Minimum avi release per release line that supports this feature, e.g.
     * ['31.2.4', '32.1.3', '32.2.1'].
     * Field introduced in 32.1.6.
     * Maximum of 8 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return minAviReleases
     */
    public WafCRSFeatureInfo addMinAviReleasesItem(String minAviReleasesItem) {
      if (this.minAviReleases == null) {
        this.minAviReleases = new ArrayList<String>();
      }
      this.minAviReleases.add(minAviReleasesItem);
      return this;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Name of the wafcrsfeature enum value.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * This is the setter method to the attribute.
     * Name of the wafcrsfeature enum value.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param name set the name.
     */
    public void setName(String  name) {
        this.name = name;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      WafCRSFeatureInfo objWafCRSFeatureInfo = (WafCRSFeatureInfo) o;
      return   Objects.equals(this.name, objWafCRSFeatureInfo.name)&&
  Objects.equals(this.minAviReleases, objWafCRSFeatureInfo.minAviReleases)&&
  Objects.equals(this.description, objWafCRSFeatureInfo.description);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class WafCRSFeatureInfo {\n");
                  sb.append("    description: ").append(toIndentedString(description)).append("\n");
                        sb.append("    minAviReleases: ").append(toIndentedString(minAviReleases)).append("\n");
                        sb.append("    name: ").append(toIndentedString(name)).append("\n");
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
