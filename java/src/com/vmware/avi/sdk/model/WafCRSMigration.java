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
 * The WafCRSMigration is a POJO class extends AviRestResource that used for creating
 * WafCRSMigration.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WafCRSMigration  {
    @JsonProperty("rules")
    private List<WafCRSRuleMapping> rules;

    @JsonProperty("source_train")
    private String sourceTrain;


    /**
     * This is the getter method this will return the attribute value.
     * Source rules that are renumbered, split, removed or changed in this crs.
     * A source rule that is not listed and keeps its id is compared by its rule text.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return rules
     */
    public List<WafCRSRuleMapping> getRules() {
        return rules;
    }

    /**
     * This is the setter method. this will set the rules
     * Source rules that are renumbered, split, removed or changed in this crs.
     * A source rule that is not listed and keeps its id is compared by its rule text.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return rules
     */
    public void setRules(List<WafCRSRuleMapping>  rules) {
        this.rules = rules;
    }

    /**
     * This is the setter method this will set the rules
     * Source rules that are renumbered, split, removed or changed in this crs.
     * A source rule that is not listed and keeps its id is compared by its rule text.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return rules
     */
    public WafCRSMigration addRulesItem(WafCRSRuleMapping rulesItem) {
      if (this.rules == null) {
        this.rules = new ArrayList<WafCRSRuleMapping>();
      }
      this.rules.add(rulesItem);
      return this;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Train of the crs the rules are migrated from.
     * Enum options - WAF_CRS_TRAIN_3, WAF_CRS_TRAIN_4.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @return sourceTrain
     */
    public String getSourceTrain() {
        return sourceTrain;
    }

    /**
     * This is the setter method to the attribute.
     * Train of the crs the rules are migrated from.
     * Enum options - WAF_CRS_TRAIN_3, WAF_CRS_TRAIN_4.
     * Field introduced in 32.1.6.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as null.
     * @param sourceTrain set the sourceTrain.
     */
    public void setSourceTrain(String  sourceTrain) {
        this.sourceTrain = sourceTrain;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      WafCRSMigration objWafCRSMigration = (WafCRSMigration) o;
      return   Objects.equals(this.sourceTrain, objWafCRSMigration.sourceTrain)&&
  Objects.equals(this.rules, objWafCRSMigration.rules);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class WafCRSMigration {\n");
                  sb.append("    rules: ").append(toIndentedString(rules)).append("\n");
                        sb.append("    sourceTrain: ").append(toIndentedString(sourceTrain)).append("\n");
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
