package com.placemntTracker.pt.models;

import com.placemntTracker.pt.Enums.Difficulty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Data

@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Dsa-tracker")
public class DsaTracker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String problemName;

    @Enumerated(EnumType.STRING)
    private Difficulty difficulty;

    private int revisionCount;
    private String platformLink;
    private String notes;

    @ManyToOne
    @JoinColumn(name = "topic_id")
    private Topic topics;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user ;

}
