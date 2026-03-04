package com.placemntTracker.pt.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
    @NotNull
    String fullName;

    @NotNull
    @Email
    String email;

    @NotNull
    String password;
}
