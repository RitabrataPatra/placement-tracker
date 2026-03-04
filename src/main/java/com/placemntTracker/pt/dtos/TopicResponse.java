package com.placemntTracker.pt.dtos;

import lombok.Builder;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Builder
public class TopicResponse {
    String topicName;
    @CreationTimestamp
    LocalDateTime createdAt;
}
