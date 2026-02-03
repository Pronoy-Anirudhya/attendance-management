package com.bracits.payrollmybrac.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "get_day_wise_lv_visit_wfa", schema = "payroll_leave_attend_data")
@IdClass(DayWiseLvVisitWfaId.class)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DayWiseLvVisitWfa {

    @Id
    @Column(name = "pin")
    private String pin;

    @Column(name = "flag")
    private String flag;

    @Column(name = "application_type")
    private String applicationType;

    @Id
    @Column(name = "generate_date")
    private LocalDateTime generateDate;
}
