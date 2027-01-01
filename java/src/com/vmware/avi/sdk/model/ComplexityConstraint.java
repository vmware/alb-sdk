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
 * The ComplexityConstraint is a POJO class extends AviRestResource that used for creating
 * ComplexityConstraint.
 *
 * @version 1.0
 * @since 
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ComplexityConstraint  {
    @JsonProperty("max_length")
    private Integer maxLength = 128;

    @JsonProperty("min_length")
    private Integer minLength = 15;

    @JsonProperty("min_lowercase")
    private Integer minLowercase = 1;

    @JsonProperty("min_numeric")
    private Integer minNumeric = 1;

    @JsonProperty("min_special")
    private Integer minSpecial = 1;

    @JsonProperty("min_uppercase")
    private Integer minUppercase = 1;

    @JsonProperty("password_history")
    private Integer passwordHistory = 5;

    @JsonProperty("special_chars")
    private String specialChars = "!@#$%^&*()~";



    /**
     * This is the getter method this will return the attribute value.
     * Maximum password length.
     * Allowed values are 64-128.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 128.
     * @return maxLength
     */
    public Integer getMaxLength() {
        return maxLength;
    }

    /**
     * This is the setter method to the attribute.
     * Maximum password length.
     * Allowed values are 64-128.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 128.
     * @param maxLength set the maxLength.
     */
    public void setMaxLength(Integer  maxLength) {
        this.maxLength = maxLength;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Minimum password length.
     * Defaults to 15 characters.
     * Allowed values are 8-64.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 15.
     * @return minLength
     */
    public Integer getMinLength() {
        return minLength;
    }

    /**
     * This is the setter method to the attribute.
     * Minimum password length.
     * Defaults to 15 characters.
     * Allowed values are 8-64.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 15.
     * @param minLength set the minLength.
     */
    public void setMinLength(Integer  minLength) {
        this.minLength = minLength;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Minimum number of lowercase characters required.
     * Allowed values are 0-10.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @return minLowercase
     */
    public Integer getMinLowercase() {
        return minLowercase;
    }

    /**
     * This is the setter method to the attribute.
     * Minimum number of lowercase characters required.
     * Allowed values are 0-10.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @param minLowercase set the minLowercase.
     */
    public void setMinLowercase(Integer  minLowercase) {
        this.minLowercase = minLowercase;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Minimum number of numeric characters required.
     * Allowed values are 0-10.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @return minNumeric
     */
    public Integer getMinNumeric() {
        return minNumeric;
    }

    /**
     * This is the setter method to the attribute.
     * Minimum number of numeric characters required.
     * Allowed values are 0-10.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @param minNumeric set the minNumeric.
     */
    public void setMinNumeric(Integer  minNumeric) {
        this.minNumeric = minNumeric;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Minimum number of special characters required.
     * Allowed values are 0-10.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @return minSpecial
     */
    public Integer getMinSpecial() {
        return minSpecial;
    }

    /**
     * This is the setter method to the attribute.
     * Minimum number of special characters required.
     * Allowed values are 0-10.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @param minSpecial set the minSpecial.
     */
    public void setMinSpecial(Integer  minSpecial) {
        this.minSpecial = minSpecial;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Minimum number of uppercase characters required.
     * Allowed values are 0-10.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @return minUppercase
     */
    public Integer getMinUppercase() {
        return minUppercase;
    }

    /**
     * This is the setter method to the attribute.
     * Minimum number of uppercase characters required.
     * Allowed values are 0-10.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 1.
     * @param minUppercase set the minUppercase.
     */
    public void setMinUppercase(Integer  minUppercase) {
        this.minUppercase = minUppercase;
    }

    /**
     * This is the getter method this will return the attribute value.
     * Number of previous passwords to remember.
     * Defaults to 5.
     * Allowed values are 1-10.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @return passwordHistory
     */
    public Integer getPasswordHistory() {
        return passwordHistory;
    }

    /**
     * This is the setter method to the attribute.
     * Number of previous passwords to remember.
     * Defaults to 5.
     * Allowed values are 1-10.
     * Field introduced in 32.1.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as 5.
     * @param passwordHistory set the passwordHistory.
     */
    public void setPasswordHistory(Integer  passwordHistory) {
        this.passwordHistory = passwordHistory;
    }

    /**
     * This is the getter method this will return the attribute value.
     * The special characters a password may contain.
     * Must be a non-empty subset of `~!@#$%^&*()_-+={}[]|\ ;''<>,.?/.
     * This set is authoritative  a special character outside it is rejected, and only characters listed here satisfy min_special.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as "!@#$%^&*()~".
     * @return specialChars
     */
    public String getSpecialChars() {
        return specialChars;
    }

    /**
     * This is the setter method to the attribute.
     * The special characters a password may contain.
     * Must be a non-empty subset of `~!@#$%^&*()_-+={}[]|\ ;''<>,.?/.
     * This set is authoritative  a special character outside it is rejected, and only characters listed here satisfy min_special.
     * Field introduced in 32.2.1.
     * Allowed with any value in enterprise, essentials, basic, enterprise with cloud services edition.
     * Default value when not specified in API or module is interpreted by Avi Controller as "!@#$%^&*()~".
     * @param specialChars set the specialChars.
     */
    public void setSpecialChars(String  specialChars) {
        this.specialChars = specialChars;
    }


    @Override
    public boolean equals(java.lang.Object o) {
      if (this == o) {
          return true;
      }
      if (o == null || getClass() != o.getClass()) {
          return false;
      }
      ComplexityConstraint objComplexityConstraint = (ComplexityConstraint) o;
      return   Objects.equals(this.minLength, objComplexityConstraint.minLength)&&
  Objects.equals(this.minUppercase, objComplexityConstraint.minUppercase)&&
  Objects.equals(this.minLowercase, objComplexityConstraint.minLowercase)&&
  Objects.equals(this.minSpecial, objComplexityConstraint.minSpecial)&&
  Objects.equals(this.minNumeric, objComplexityConstraint.minNumeric)&&
  Objects.equals(this.passwordHistory, objComplexityConstraint.passwordHistory)&&
  Objects.equals(this.maxLength, objComplexityConstraint.maxLength)&&
  Objects.equals(this.specialChars, objComplexityConstraint.specialChars);
    }

    @Override
    public String toString() {
      StringBuilder sb = new StringBuilder();
      sb.append("class ComplexityConstraint {\n");
                  sb.append("    maxLength: ").append(toIndentedString(maxLength)).append("\n");
                        sb.append("    minLength: ").append(toIndentedString(minLength)).append("\n");
                        sb.append("    minLowercase: ").append(toIndentedString(minLowercase)).append("\n");
                        sb.append("    minNumeric: ").append(toIndentedString(minNumeric)).append("\n");
                        sb.append("    minSpecial: ").append(toIndentedString(minSpecial)).append("\n");
                        sb.append("    minUppercase: ").append(toIndentedString(minUppercase)).append("\n");
                        sb.append("    passwordHistory: ").append(toIndentedString(passwordHistory)).append("\n");
                        sb.append("    specialChars: ").append(toIndentedString(specialChars)).append("\n");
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
