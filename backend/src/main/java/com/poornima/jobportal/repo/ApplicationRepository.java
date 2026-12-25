package com.poornima.jobportal.repo;
import com.poornima.jobportal.model.Application; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface ApplicationRepository extends JpaRepository<Application,Long>{List<Application> findByCandidateId(Long id); boolean existsByCandidateIdAndJobId(Long candidateId,Long jobId);}
