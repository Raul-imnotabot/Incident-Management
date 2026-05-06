package pio.daw.rvh.incident_management.service;

import pio.daw.rvh.incident_management.model.Technician;
import pio.daw.rvh.incident_management.repository.TechnicianRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TechnicianService {
    
    @Autowired
    private TechnicianRepository technicianRepository;
    
    public List<Technician> getAllTechnicians() {
        return technicianRepository.findAll();
    }
    
    public Technician saveTechnician(Technician technician) {
        return technicianRepository.save(technician);
    }
}