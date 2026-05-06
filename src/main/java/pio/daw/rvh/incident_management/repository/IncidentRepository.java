package pio.daw.rvh.incident_management.repository;

import pio.daw.rvh.incident_management.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Long> {
}