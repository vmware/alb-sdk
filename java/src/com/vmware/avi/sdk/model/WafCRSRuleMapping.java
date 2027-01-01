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
 * The WafCRSRuleMapping is a POJO class extends AviRestResource that used for creating
 * WafCRSRuleMapping.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WafCRSRuleMapping  {
    @JsonProperty("description")
    private String description;

    @JsonProperty("evaluate_as_new")
    private Boolean evaluateAsNew;

    @JsonProperty("source_rule_id")
    private String sourceRuleId;

    @JsonProperty("target_rule_ids")
    private List<String> targetRuleIds;



    /**
     * This is the getter method this will return the attribute value.
     * Explanation shown to the user when the exclusions of the source rule are migrated.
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
     * Explanation shown to the user when the exclusions of the source rule are migrated.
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
     * The source rule keeps its id, but changed as much as a new rule, e.g.
     * It blocks on its own instead of adding to an anomaly score.
     * A crs update with use_evaluation_mode_on_crs_update puts it into waf_mode_evaluation like a new rule, unless its override sets a mode.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return evaluateAsNew
     */
    public Boolean getEvaluateAsNew() {
        return evaluateAsNew;
    }

    /**
     * This is the setter method to the attribute.
     * The source rule keeps its id, but changed as much as a new rule, e.g.
     * It blocks on its own instead of adding to an anomaly score.
     * A crs update with use_evaluation_mode_on_crs_update puts it into waf_mode_evaluation like a new rule, unless its override sets a mode.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param evaluateAsNew set the evaluateAsNew.
     */
    public void setEvaluateAsNew(Boolean  evaluateAsNew) {
        this.evaluateAsNew = evaluateAsNew;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Rule id in the source train.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return sourceRuleId
     */
    public String getSourceRuleId() {
        return sourceRuleId;
    }

    /**
     * This is the setter method to the attribute.
     * Rule id in the source train.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param sourceRuleId set the sourceRuleId.
     */
    public void setSourceRuleId(String  sourceRuleId) {
        this.sourceRuleId = sourceRuleId;
    }
    /**
     * This is the getter method this will return the attribute value.
     * Rule ids in this crs that replace the source rule.
     * Empty if the source rule was deleted.
     * If the source rule is in this crs, the list starts with its id  the rule keeps its id but changed.
     * The other rules in that list get the disable and the exclusions of the source rule, not its mode.
     * Field introduced in 32.1.6.
     * Maximum of 32 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return targetRuleIds
     */
    public List<String> getTargetRuleIds() {
        return targetRuleIds;
    }

    /**
     * This is the setter method. this will set the targetRuleIds
     * Rule ids in this crs that replace the source rule.
     * Empty if the source rule was deleted.
     * If the source rule is in this crs, the list starts with its id  the rule keeps its id but changed.
     * The other rules in that list get the disable and the exclusions of the source rule, not its mode.
     * Field introduced in 32.1.6.
     * Maximum of 32 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return targetRuleIds
     */
    public void setTargetRuleIds(List<String>  targetRuleIds) {
        this.targetRuleIds = targetRuleIds;
    }

    /**
     * This is the setter method this will set the targetRuleIds
     * Rule ids in this crs that replace the source rule.
     * Empty if the source rule was deleted.
     * If the source rule is in this crs, the list starts with its id  the rule keeps its id but changed.
     * The other rules in that list get the disable and the exclusions of the source rule, not its mode.
     * Field introduced in 32.1.6.
     * Maximum of 32 items allowed.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return targetRuleIds
     */
    public WafCRSRuleMapping addTargetRuleIdsItem(String targetRuleIdsItem) {
      if (this.targetRuleIds == null) {
        this.targetRuleIds = new ArrayList<String>();
      }
      this.targetRuleIds.add(targetRuleIdsItem);
      return this;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      WafCRSRuleMapping objWafCRSRuleMapping = (WafCRSRuleMapping) o;
      return   Objects.equals(this.sourceRuleId, objWafCRSRuleMapping.sourceRuleId)&&
  Objects.equals(this.targetRuleIds, objWafCRSRuleMapping.targetRuleIds)&&
  Objects.equals(this.description, objWafCRSRuleMapping.description)&&
  Objects.equals(this.evaluateAsNew, objWafCRSRuleMapping.evaluateAsNew);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class WafCRSRuleMapping {\n");
                  sb.append("    description: ").append(toIndentedString(description)).append("\n");
                        sb.append("    evaluateAsNew: ").append(toIndentedString(evaluateAsNew)).append("\n");
                        sb.append("    sourceRuleId: ").append(toIndentedString(sourceRuleId)).append("\n");
                        sb.append("    targetRuleIds: ").append(toIndentedString(targetRuleIds)).append("\n");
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
