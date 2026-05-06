package pio.daw.rvh.incident_management.controller;

import pio.daw.rvh.incident_management.model.Incident;
import pio.daw.rvh.incident_management.model.Technician;
import pio.daw.rvh.incident_management.service.IncidentService;
import pio.daw.rvh.incident_management.service.TechnicianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class IncidentController {
    
    @Autowired
    private IncidentService incidentService;
    
    @Autowired
    private TechnicianService technicianService;
    
    @GetMapping("/home")
    public String home() {
        return "home";
    }
    
    @GetMapping("/listIncidents")
    public String listIncidents(Model model) {
        model.addAttribute("incidents", incidentService.getAllIncidents());
        return "list-incidents";
    }
    
    @GetMapping("/listTechnicians")
    public String listTechnicians(Model model) {
        model.addAttribute("technicians", technicianService.getAllTechnicians());
        return "list-technicians";
    }
    
    @GetMapping("/createIncident")
    public String showIncidentForm(Model model) {
        model.addAttribute("incident", new Incident());
        model.addAttribute("technicians", technicianService.getAllTechnicians());
        return "create-incident";
    }
    
    @PostMapping("/createIncident")
    public String saveIncident(@ModelAttribute("incident") Incident incident) {
        incidentService.saveIncident(incident);
        return "redirect:/listIncidents";
    }
    
    @GetMapping("/createTechnician")
    public String showTechnicianForm(Model model) {
        model.addAttribute("technician", new Technician());
        return "create-technician";
    }
    
    @PostMapping("/createTechnician")
    public String saveTechnician(@ModelAttribute("technician") Technician technician) {
        technicianService.saveTechnician(technician);
        return "redirect:/listTechnicians";
    }
}