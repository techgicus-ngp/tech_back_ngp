package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.AdvanceDto.AdvanceRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.AdvanceDto.AdvanceRequestResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.AdvanceDto.AdvanceRequestReviewDto;
import com.nagpurproperty.NagpurProperty.DTO.EngineerLeaveDto.PaginatedResponse;
import com.nagpurproperty.NagpurProperty.Entity.Admin;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAdvanceRequest;
import com.nagpurproperty.NagpurProperty.Entity.SuperEnginner;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Exception.UnauthorizedException;
import com.nagpurproperty.NagpurProperty.Repository.AdminRepository;
import com.nagpurproperty.NagpurProperty.Repository.EngineerAdvanceRequestRepository;
import com.nagpurproperty.NagpurProperty.Repository.EngineerRepository;
import com.nagpurproperty.NagpurProperty.Repository.SuperEnginnerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class EngineerAdvanceRequestService {

    private final EngineerRepository engineerRepository;
    private final EngineerAdvanceRequestRepository advanceRequestRepository;
    private final AdminRepository adminRepository;
    private final SuperEnginnerRepository superEnginnerRepository;


    @Transactional
    public AdvanceRequestResponseDto submitAdvanceRequest(AdvanceRequestDto dto,Long engineerId){

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(()-> new ResourceNotFoundException("Engineer not found with id : "+engineerId));

        LocalDate date = LocalDate.now(ZoneId.of("Asia/Kolkata"));

        EngineerAdvanceRequest advanceRequest = new EngineerAdvanceRequest();
        advanceRequest.setEngineer(engineer);
        advanceRequest.setRequestDate(date);
        advanceRequest.setReasonType(dto.getReasonType());
        advanceRequest.setAdditionalReason(dto.getAdditionalReason());
        advanceRequest.setRequestedAmount(dto.getRequestedAmount());

        advanceRequestRepository.save(advanceRequest);

        return toResponse(advanceRequest,"Advance Request Created successfully.");
    }



    public PaginatedResponse<AdvanceRequestResponseDto> getMyAdvanceRequests(Long engineerId, int page, int size){
        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(()-> new ResourceNotFoundException("Engineer not found with id : "+engineerId));


        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        Page<EngineerAdvanceRequest> advanceRequestPage = advanceRequestRepository.findAllByEngineerOrderByCreatedAtDesc(engineer,pageable);

      return buildPaginationResponse(advanceRequestPage);

    }

    public AdvanceRequestResponseDto getAdvanceRequestById(Long advanceRequestId){
        EngineerAdvanceRequest advanceRequest = advanceRequestRepository.findById(advanceRequestId)
                .orElseThrow(()-> new ResourceNotFoundException("Advance Request not found with id : "+advanceRequestId));

        return toResponse(advanceRequest,"Advance request view successfully.");
    }

    public PaginatedResponse<AdvanceRequestResponseDto> getAdvancePendingRequest(int page,int size){

        Pageable pageable = PageRequest.of(page,size);

        Page<EngineerAdvanceRequest> advanceRequestResponseDtoPage = advanceRequestRepository.findAllByAdvanceStatusOrderByCreatedAtDesc(EngineerAdvanceRequest.AdvanceStatus.PENDING,pageable);

        return buildPaginationResponse(advanceRequestResponseDtoPage);
    }


    public AdvanceRequestResponseDto updateAdvanceById(Long advanceId,AdvanceRequestDto dto,Long currentUserId){
        EngineerAdvanceRequest advance = advanceRequestRepository.findById(advanceId)
                .orElseThrow(()-> new ResourceNotFoundException("Advance not found with id : "+advanceId));

        if (advance.getAdvanceStatus() != EngineerAdvanceRequest.AdvanceStatus.PENDING) {
            throw new IllegalArgumentException(
                    "Only pending advance requests can be updated");
        }
        if (!advance.getEngineer().getId().equals(currentUserId)) {
            throw new UnauthorizedException("Access denied");
        }

        advance.setReasonType(dto.getReasonType());
        advance.setAdditionalReason(dto.getAdditionalReason());
        advance.setRequestedAmount(dto.getRequestedAmount());

        advanceRequestRepository.save(advance);

        return toResponse(advance,"Advance amount updated successfully.");
    }

    public String deleteAdvanceById(Long advanceId,Long currentUserId){
        EngineerAdvanceRequest advance = advanceRequestRepository.findById(advanceId)
                .orElseThrow(()-> new ResourceNotFoundException("Advance not found with id : "+advanceId));

        if (advance.getAdvanceStatus() != EngineerAdvanceRequest.AdvanceStatus.PENDING) {
            throw new IllegalArgumentException(
                    "Only pending advance requests can be updated");
        }
        if (!advance.getEngineer().getId().equals(currentUserId)) {
            throw new UnauthorizedException("Access denied");
        }

        advanceRequestRepository.delete(advance);

        return "Advance deleted successfully";
    }


    public PaginatedResponse<AdvanceRequestResponseDto> getAllAdvanceRequest(EngineerAdvanceRequest.AdvanceStatus advanceStatus,
                                                                             Long engineerId,
                                                                             LocalDate fromDate,
                                                                             LocalDate toDate,int page,int size){
        Pageable pageable = PageRequest.of(page,size);

        Page<EngineerAdvanceRequest> advanceRequestPage = advanceRequestRepository.findAllWithFilter(engineerId,advanceStatus,fromDate,toDate,pageable);

        return buildPaginationResponse(advanceRequestPage);
    }

    public AdvanceRequestResponseDto reviewAdvanceRequest(Long advanceRequestId, AdvanceRequestReviewDto dto,Long reviewerId,String reviewerRole){

        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Kolkata"));

        EngineerAdvanceRequest advance = advanceRequestRepository.findById(advanceRequestId)
                .orElseThrow(()-> new ResourceNotFoundException("Advance Request not found with id : "+advanceRequestId));

        Admin admin = null;
        SuperEnginner superEnginner = null;
        if (reviewerRole.toLowerCase().equals("admin")){
             admin = adminRepository.findById(reviewerId)
                    .orElseThrow(()-> new ResourceNotFoundException("Admin not found with id : "+reviewerId));
        } else if (reviewerRole.toLowerCase().equals("superengineer")) {
            superEnginner = superEnginnerRepository.findById(reviewerId)
                    .orElseThrow(()-> new ResourceNotFoundException("Super Engineer not found with id : "+reviewerId));
        }

        if (advance.getAdvanceStatus() != EngineerAdvanceRequest.AdvanceStatus.PENDING) {
            throw new IllegalArgumentException(
                    "Advance request already reviewed");
        }

        if (dto.getAdvanceStatus() == EngineerAdvanceRequest.AdvanceStatus.APPROVED) {

            if (dto.getApproveAmount() == null) {
                throw new IllegalArgumentException(
                        "Approved amount is required");
            }

            if (dto.getApproveAmount()
                    .compareTo(advance.getRequestedAmount()) > 0) {

                throw new IllegalArgumentException(
                        "Approved amount cannot exceed requested amount");
            }

            advance.setApprovedAmount(dto.getApproveAmount());
            advance.setPendingRecoveryAmount(dto.getApproveAmount());
        }

        advance.setAdvanceStatus(dto.getAdvanceStatus());
        advance.setPaymentRemark(dto.getPaymentRemark());
        advance.setPaidDate(now.toLocalDate());
        advance.setPaymentType(dto.getPaymentType());
        advance.setReviewedByAdmin(admin);
        advance.setReviewedBySuperEngineer(superEnginner);

        advanceRequestRepository.save(advance);

        return toResponse(advance,"Advance Request Review successfully.");

    }


    private PaginatedResponse<AdvanceRequestResponseDto> buildPaginationResponse(Page<EngineerAdvanceRequest> advanceRequestPage){

        List<AdvanceRequestResponseDto> responseDtos = advanceRequestPage.stream()
                .map(r-> toResponse(r,null))
                .toList();

        return PaginatedResponse.<AdvanceRequestResponseDto>builder()
                .content(responseDtos)
                .currentPage(advanceRequestPage.getNumber())
                .totalPages(advanceRequestPage.getTotalPages())
                .totalElements(advanceRequestPage.getTotalElements())
                .pageSize(advanceRequestPage.getSize())
                .isFirst(advanceRequestPage.isFirst())
                .isLast(advanceRequestPage.isLast())
                .hasNext(advanceRequestPage.hasNext())
                .hasPrevious(advanceRequestPage.hasPrevious())
                .build();
    }


    private AdvanceRequestResponseDto toResponse(EngineerAdvanceRequest advanceRequest,String message){

        Engineer engineer = advanceRequest.getEngineer();

        String reviewedByName = null;
        String reviewByRole = null;
        if(advanceRequest.getReviewedByAdmin() !=null){
            reviewedByName = advanceRequest.getReviewedByAdmin().getName();
            reviewByRole = "Admin";
        } else if (advanceRequest.getReviewedBySuperEngineer() !=null) {
            reviewedByName = advanceRequest.getReviewedBySuperEngineer().getName();
            reviewByRole = "Super Engineer";
        }

        return AdvanceRequestResponseDto.builder()
                .id(advanceRequest.getId())
                .engineerId(engineer.getId())
                .engineerName(engineer.getName())
                .phoneNo(engineer.getPhoneNumber())
                .requestedAmount(advanceRequest.getRequestedAmount())
                .approvedAmount(advanceRequest.getApprovedAmount())
                .remainingAmount(advanceRequest.getPendingRecoveryAmount())
                .requestedDate(advanceRequest.getRequestDate())
                .reasonType(advanceRequest.getReasonType())
                .advanceStatus(advanceRequest.getAdvanceStatus())
                .additionalReason(advanceRequest.getAdditionalReason())
                .reviewedByName(reviewedByName)
                .reviewerRole(reviewByRole)
                .paidDate(advanceRequest.getPaidDate())
                .paymentRemark(advanceRequest.getPaymentRemark())
                .paymentType(advanceRequest.getPaymentType())
                .paymentReferenceNo(advanceRequest.getPaymentReferenceNo())
                .createdAt(advanceRequest.getCreatedAt())
                .message(message)
                .build();
    }
}
