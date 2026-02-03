package com.bracits.payrollmybrac.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DayWiseLvVisitWfaId implements Serializable {
    private String pin;
    private LocalDateTime generateDate;

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        DayWiseLvVisitWfaId that = (DayWiseLvVisitWfaId) o;
        return Objects.equals(pin, that.pin) && Objects.equals(generateDate, that.generateDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pin, generateDate);
    }
}
