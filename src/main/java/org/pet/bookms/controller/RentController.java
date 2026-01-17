package org.pet.bookms.controller;

import lombok.RequiredArgsConstructor;
import org.pet.bookms.dto.RentRequestDto;
import org.pet.bookms.dto.RentResponseDto;
import org.pet.bookms.mapper.RentMapper;
import org.pet.bookms.service.RentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/rents")
@RequiredArgsConstructor
public class RentController {

    private final RentService rentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RentResponseDto rentBook(@RequestBody RentRequestDto request) {

        return RentMapper.toDto(
                rentService.rentBook(
                        request.userId(),
                        request.bookId(),
                        request.rentalDays()
                )
        );
    }

    @PostMapping("/{rentId}/return")
    public RentResponseDto returnBook(@PathVariable Long rentId) {
        return RentMapper.toDto(
                rentService.returnBook(rentId)
        );
    }

    @GetMapping("/user/{userId}")
    public List<RentResponseDto> getUserRents(@PathVariable Long userId) {
        return rentService.getUserRents(userId)
                .stream()
                .map(RentMapper::toDto)
                .toList();
    }

    @GetMapping("/overdue")
    public List<RentResponseDto> getOverdueRents() {
        return rentService.getOverdueRents()
                .stream()
                .map(RentMapper::toDto)
                .toList();
    }
}
