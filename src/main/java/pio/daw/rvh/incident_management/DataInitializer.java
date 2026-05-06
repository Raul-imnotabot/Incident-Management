package pio.daw.rvh.incident_management;

import pio.daw.rvh.incident_management.model.Incident;
import pio.daw.rvh.incident_management.model.Technician;
import pio.daw.rvh.incident_management.service.IncidentService;
import pio.daw.rvh.incident_management.service.TechnicianService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private TechnicianService technicianService;
    
    @Autowired
    private IncidentService incidentService;
    
    @Override
    public void run(String... args) throws Exception {
        // Only initialize if database is empty
        if (technicianService.getAllTechnicians().isEmpty()) {
            // Create technicians
            Technician tech1 = new Technician();
            tech1.setName("John Smith");
            tech1.setEmail("john.smith@company.com");
            tech1.setSpecialization("Network");
            tech1.setPhone("555-0101");
            technicianService.saveTechnician(tech1);
            
            Technician tech2 = new Technician();
            tech2.setName("Maria Garcia");
            tech2.setEmail("maria.garcia@company.com");
            tech2.setSpecialization("Software");
            tech2.setPhone("555-0102");
            technicianService.saveTechnician(tech2);
            
            Technician tech3 = new Technician();
            tech3.setName("Robert Johnson");
            tech3.setEmail("robert.johnson@company.com");
            tech3.setSpecialization("Hardware");
            tech3.setPhone("555-0103");
            technicianService.saveTechnician(tech3);
            
            Technician tech4 = new Technician();
            tech4.setName("Emily Wilson");
            tech4.setEmail("emily.wilson@company.com");
            tech4.setSpecialization("Security");
            tech4.setPhone("555-0104");
            technicianService.saveTechnician(tech4);
            
            Technician tech5 = new Technician();
            tech5.setName("Michael Brown");
            tech5.setEmail("michael.brown@company.com");
            tech5.setSpecialization("Database");
            tech5.setPhone("555-0105");
            technicianService.saveTechnician(tech5);
            
            Technician tech6 = new Technician();
            tech6.setName("Sarah Davis");
            tech6.setEmail("sarah.davis@company.com");
            tech6.setSpecialization("Network");
            tech6.setPhone("555-0106");
            technicianService.saveTechnician(tech6);
            
            Technician tech7 = new Technician();
            tech7.setName("David Miller");
            tech7.setEmail("david.miller@company.com");
            tech7.setSpecialization("Software");
            tech7.setPhone("555-0107");
            technicianService.saveTechnician(tech7);
            
            Technician tech8 = new Technician();
            tech8.setName("Jennifer Taylor");
            tech8.setEmail("jennifer.taylor@company.com");
            tech8.setSpecialization("Hardware");
            tech8.setPhone("555-0108");
            technicianService.saveTechnician(tech8);
            
            Technician tech9 = new Technician();
            tech9.setName("James Anderson");
            tech9.setEmail("james.anderson@company.com");
            tech9.setSpecialization("Security");
            tech9.setPhone("555-0109");
            technicianService.saveTechnician(tech9);
            
            Technician tech10 = new Technician();
            tech10.setName("Lisa Thomas");
            tech10.setEmail("lisa.thomas@company.com");
            tech10.setSpecialization("Database");
            tech10.setPhone("555-0110");
            technicianService.saveTechnician(tech10);
            
            // Create incidents
            Incident inc1 = new Incident();
            inc1.setTitle("Email server not responding");
            inc1.setDescription("The email server is not responding to ping requests and users cannot send or receive emails.");
            inc1.setPriority("High");
            inc1.setStatus("In Progress");
            inc1.setTechnician(tech1);
            incidentService.saveIncident(inc1);
            
            Incident inc2 = new Incident();
            inc2.setTitle("Database connection timeout");
            inc2.setDescription("Applications are experiencing timeout errors when connecting to the main database.");
            inc2.setPriority("Critical");
            inc2.setStatus("Open");
            inc2.setTechnician(tech5);
            incidentService.saveIncident(inc2);
            
            Incident inc3 = new Incident();
            inc3.setTitle("Printer not working on 3rd floor");
            inc3.setDescription("The main printer on the 3rd floor is not printing and shows a paper jam error that cannot be cleared.");
            inc3.setPriority("Low");
            inc3.setStatus("Resolved");
            inc3.setTechnician(tech3);
            incidentService.saveIncident(inc3);
            
            Incident inc4 = new Incident();
            inc4.setTitle("Suspicious login attempts");
            inc4.setDescription("Multiple failed login attempts detected from an unknown IP address for several user accounts.");
            inc4.setPriority("High");
            inc4.setStatus("In Progress");
            inc4.setTechnician(tech4);
            incidentService.saveIncident(inc4);
            
            Incident inc5 = new Incident();
            inc5.setTitle("VPN connection issues");
            inc5.setDescription("Remote workers are reporting issues connecting to the company VPN. Connection drops after a few minutes.");
            inc5.setPriority("Medium");
            inc5.setStatus("Open");
            inc5.setTechnician(tech6);
            incidentService.saveIncident(inc5);
            
            Incident inc6 = new Incident();
            inc6.setTitle("Software update failure");
            inc6.setDescription("The latest security update failed to install on several workstations, showing error code 0x80070002.");
            inc6.setPriority("Medium");
            inc6.setStatus("In Progress");
            inc6.setTechnician(tech2);
            incidentService.saveIncident(inc6);
            
            Incident inc7 = new Incident();
            inc7.setTitle("Website loading slowly");
            inc7.setDescription("The company website is taking more than 30 seconds to load, causing poor user experience.");
            inc7.setPriority("Medium");
            inc7.setStatus("Open");
            inc7.setTechnician(tech7);
            incidentService.saveIncident(inc7);
            
            Incident inc8 = new Incident();
            inc8.setTitle("Monitor display issues");
            inc8.setDescription("Multiple monitors on the 2nd floor are showing flickering and color distortion.");
            inc8.setPriority("Low");
            inc8.setStatus("Resolved");
            inc8.setTechnician(tech8);
            incidentService.saveIncident(inc8);
            
            Incident inc9 = new Incident();
            inc9.setTitle("Firewall blocking legitimate traffic");
            inc9.setDescription("The new firewall rules are blocking legitimate traffic to the CRM system.");
            inc9.setPriority("High");
            inc9.setStatus("Open");
            inc9.setTechnician(tech9);
            incidentService.saveIncident(inc9);
            
            Incident inc10 = new Incident();
            inc10.setTitle("Backup job failed");
            inc10.setDescription("The nightly backup job failed to complete, showing insufficient storage space error.");
            inc10.setPriority("Critical");
            inc10.setStatus("In Progress");
            inc10.setTechnician(tech10);
            incidentService.saveIncident(inc10);
        }
    }
}