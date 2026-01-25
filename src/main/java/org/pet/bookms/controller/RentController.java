package org.pet.bookms.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.pet.bookms.dto.RentRequestDto;
import org.pet.bookms.dto.RentResponseDto;
import org.pet.bookms.mapper.RentMapper;
import org.pet.bookms.security.UserDetailsImpl;
import org.pet.bookms.service.RentService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Rents", description = "Book renting operation")
@RestController
@RequestMapping("api/rents")
@RequiredArgsConstructor
public class RentController {

    private final RentService rentService;
    private final RentMapper rentMapper;

    @Operation(
            summary = "Rent a book",
            description = "User rents a book"
    )
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RentResponseDto rentBook(
            @RequestBody RentRequestDto request,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return rentMapper.toDto(
                rentService.rentBook(
                        userDetails.getId(),
                        request.bookId(),
                        request.rentalDays()
                )
        );
    }

    @Operation(
            summary = "Return a book",
            description = "Employee or admin returns a book"
    )
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    @PostMapping("/{rentId}/return")
    @ResponseStatus(HttpStatus.OK)
    public RentResponseDto returnBook(@PathVariable Long rentId) {
        return rentMapper.toDto(
                rentService.returnBook(rentId)
        );
    }

    @Operation(
            summary = "Get rents for user",
            description = "Get rents for current user"
    )
    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    @ResponseStatus(HttpStatus.OK)
    public List<RentResponseDto> getMyRents(@AuthenticationPrincipal UserDetailsImpl user) {
        return rentService.getUserRents(user.getId())
                .stream()
                .map(rentMapper::toDto)
                .toList();
    }

    @Operation(
            summary = "Get user rents",
            description = "Accessible only for ADMIN"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/user/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public List<RentResponseDto> getUserRents(@PathVariable Long userId) {
        return rentService.getUserRents(userId)
                .stream()
                .map(rentMapper::toDto)
                .toList();
    }

    @Operation(
            summary = "Get all overdue rents",
            description = "Accessible for EMPLOYEE and ADMIN"
    )
    @PreAuthorize("hasAnyRole('EMPLOYEE', 'ADMIN')")
    @GetMapping("/overdue")
    @ResponseStatus(HttpStatus.OK)
    public List<RentResponseDto> getOverdueRents() {
        return rentService.getOverdueRents()
                .stream()
                .map(rentMapper::toDto)
                .toList();
    }
}
