package com.bracits.payrollmybrac.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "HMD_LEAVE_PROFILE")
public class LeaveProfile extends StandardTenantEntity {

    @Column(name = "LEAVE_PROF_CODE")
    private String leaveProfCode;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "AUTO_SELECT_LEAVE_WOP")
    private Boolean autoSelectLeaveWop;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DEFAULT_EARNED_LEAVE_ID")
    private LeaveProfileLine defaultEarnedLeave;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DEFAULT_LEAVE_WITHOUT_PAY_ID")
    private LeaveProfileLine defaultLeaveWithoutPay;

    @OneToMany(mappedBy = "leaveProfile", cascade = CascadeType.ALL)
    @OrderBy("leaveType") // Assuming LeaveProfileLine has leaveType field which is Sortable or join
    private List<LeaveProfileLine> leaveProfileLine;
}
