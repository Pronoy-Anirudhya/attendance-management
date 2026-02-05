package com.bracits.payrollmybrac.service;

import com.bracits.payrollmybrac.dto.response.WorkAwayOfficeResponse;
import com.bracits.payrollmybrac.dto.response.WorkAwayOfficeLineResponse;
import com.bracits.payrollmybrac.entity.ProcessState;
import com.bracits.payrollmybrac.entity.WorkAwayOffice;
import com.bracits.payrollmybrac.entity.WorkAwayType;
import com.bracits.payrollmybrac.repository.WorkAwayOfficeRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WorkAwayOfficeService {

    private final WorkAwayOfficeRepository workAwayOfficeRepository;

    @Transactional(readOnly = true)
    public Page<WorkAwayOfficeResponse> getWorkAwayApplications(UUID metadataUserId, LocalDate fromDate,
            LocalDate toDate, Integer workAwayType, Integer processState, Pageable pageable) {
        Specification<WorkAwayOffice> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Filter by User (Metadata User ID / Employee Profile ID)
            // Assuming the passed userId corresponds to the EmployeeProfile ID
            if (metadataUserId != null) {
                predicates.add(cb.equal(root.get("employeeProfile").get("id"), metadataUserId));
            }

            // Date Range Filter (on docDate)
            if (fromDate != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("docDate"), fromDate));
            }
            if (toDate != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("docDate"), toDate));
            }

            // Status Filter
            if (processState != null) {
                predicates.add(cb.equal(root.get("processState"), processState));
            }

            // Type Filter
            if (workAwayType != null) {
                predicates.add(cb.equal(root.get("workAwayType"), workAwayType));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return workAwayOfficeRepository.findAll(spec, pageable).map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public Page<WorkAwayOfficeResponse> getRecentWorkAwayApplications(UUID userId) {
        // Fetch top 20, sorted by docDate descending (or createdDate if preferred, but
        // docDate is business relevant)
        Pageable pageable = org.springframework.data.domain.PageRequest.of(0, 20,
                org.springframework.data.domain.Sort.by("docDate").descending());
        return getWorkAwayApplications(userId, null, null, null, null, pageable);
    }

    private WorkAwayOfficeResponse mapToResponse(WorkAwayOffice entity) {
        WorkAwayOfficeResponse response = new WorkAwayOfficeResponse();
        response.setId(entity.getId());
        response.setDocNo(entity.getDocNo());
        response.setDocDate(entity.getDocDate());

        response.setWorkAwayType(entity.getWorkAwayType());
        if (entity.getWorkAwayType() != null) {
            WorkAwayType type = WorkAwayType.fromId(entity.getWorkAwayType());
            if (type != null) {
                response.setWorkAwayTypeName(type.name());
            }
        }

        response.setDestinationType(entity.getDestinationType());

        response.setProcessState(entity.getProcessState());
        if (entity.getProcessState() != null) {
            ProcessState state = ProcessState.fromId(entity.getProcessState());
            if (state != null) {
                response.setProcessStateName(state.name());
            }
        }

        response.setWorkAddress(entity.getWorkAddress());
        response.setDeliverables(entity.getDeliverables());
        response.setTotalDays(entity.getTotalDays());
        response.setRecallDate(entity.getRecallDate());
        response.setVisitStartTime(entity.getVisitStartTime());
        response.setVisitEndTime(entity.getVisitEndTime());
        response.setCreatedBy(entity.getCreatedBy());

        if (entity.getOperatingLocation() != null) {
            response.setOperatingLocationName(entity.getOperatingLocation().getName());
        }

        response.setMigratedApplHistory(entity.getMigratedApplHistory());
        response.setFileRefItinerary(entity.getFileRefItinerary());

        if (entity.getWorkAwayOfficeLine() != null) {
            List<WorkAwayOfficeLineResponse> lines = entity.getWorkAwayOfficeLine().stream()
                    .map(this::mapLineToResponse)
                    .collect(java.util.stream.Collectors.toList());
            response.setLines(lines);
        }

        return response;
    }

    private com.bracits.payrollmybrac.dto.response.WorkAwayOfficeLineResponse mapLineToResponse(
            com.bracits.payrollmybrac.entity.WorkAwayOfficeLine line) {
        com.bracits.payrollmybrac.dto.response.WorkAwayOfficeLineResponse response = new com.bracits.payrollmybrac.dto.response.WorkAwayOfficeLineResponse();
        response.setId(line.getId());
        response.setAttendDate(line.getAttendDate());
        response.setWorkingDay(line.getWorkingDay());
        response.setVisitLocation(line.getVisitLocation());
        response.setWeekendOrHoliday(line.getWeekendOrHoliday());
        return response;
    }
}
