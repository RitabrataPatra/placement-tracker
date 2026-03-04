package com.placemntTracker.pt.repositories;

import com.placemntTracker.pt.models.DsaTracker;
import com.placemntTracker.pt.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DsaTrackerRepository extends JpaRepository<DsaTracker ,  Long> {
    List<DsaTracker> findByUser(User user);
    List<DsaTracker> findByUserEmail(String email);
    List<DsaTracker> findByUserId(Long userId);


}
