package com.placemntTracker.pt.dtos;

import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.Locale;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {
    String fullName;
    String email;
    LocalDateTime createdAt;
}
