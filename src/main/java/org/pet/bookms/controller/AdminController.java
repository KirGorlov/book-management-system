package org.pet.bookms.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.pet.bookms.dto.UserResponseDto;
import org.pet.bookms.mapper.UserMapper;
import org.pet.bookms.security.UserDetailsImpl;
import org.pet.bookms.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Admin", description = "Admin's operations on users")
@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserService userService;
    private final UserMapper userMapper;

    @Operation(
            summary = "Get all users",
            description = "Get all users (ADMIN only)"
    )
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponseDto> getAllUsers() {
        return userService.getAllUsers()
                .stream()
                .map(userMapper::toDto)
                .toList();
    }

    @Operation(
            summary = "Get user",
            description = "Get user by id (ADMIN only)"
    )
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponseDto getUserById(@PathVariable Long id) {
        return userMapper.toDto(userService.getUserById(id));
    }

    @Operation(
            summary = "Block user",
            description = "Block a user by id (ADMIN only)"
    )
    @PatchMapping("/{id}/block")
    @ResponseStatus(HttpStatus.OK)
    public void blockUser(@PathVariable Long id,
                          @AuthenticationPrincipal UserDetailsImpl admin) {
        userService.blockUser(id, admin.getId());
    }

    @Operation(
            summary = "Unblock user",
            description = "Unblock user by id (ADMIN only)"
    )
    @PatchMapping("/{id}/unblock")
    @ResponseStatus(HttpStatus.OK)
    public void unblockUser(@PathVariable Long id) {
        userService.unblockUser(id);
    }

    @Operation(
            summary = "Delete user",
            description = "Delete user by id (ADMIN only)"
    )
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable Long id,
                           @AuthenticationPrincipal UserDetailsImpl admin) {
        userService.deleteUserById(id, admin.getId());
    }

}
