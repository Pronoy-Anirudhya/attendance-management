package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
// No @Table, implicit Single Table inheritance from EmplProfile
// (MDG_EMPL_PROFILE)
public class EmployeeProfile extends EmplProfile {

    @Column(name = "ATTEND_CARD_ID")
    private String attendCardId;

    @Column(name = "SPOUSE")
    private String spouse;

    @Column(name = "PHONE_MOBILE")
    private String phoneMobile;

    @Column(name = "NATIONAL_ID")
    private String nationalId;

    @Column(name = "BLOOD_GROUP")
    private Integer bloodGroup; // Enum ID

    @Column(name = "MARITAL_STATUS")
    private String maritalStatus;

    @Column(name = "GENDER")
    private String gender;
}
