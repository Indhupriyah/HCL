
package com.campusloop.dto;

import com.campusloop.enums.Role;

public record LoginResponse(
        Long studentId,
        String name,
        String email,
        Role role,
        boolean emailVerified,
        String message
) {
}
