package pio.daw.rvh.incident_management.service;

import pio.daw.rvh.incident_management.model.Incident;
import pio.daw.rvh.incident_management.repository.IncidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncidentService {
    
    @Autowired
    private IncidentRepository incidentRepository;
    
    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }
    
    public Incident saveIncident(Incident incident) {
        return incidentRepository.save(incident);
    }
}