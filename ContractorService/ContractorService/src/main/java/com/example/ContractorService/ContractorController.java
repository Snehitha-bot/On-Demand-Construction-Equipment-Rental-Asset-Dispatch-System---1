package com.example.ContractorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ContractorController {

    @Autowired
    ContractorRepository cr;

    @PostMapping("/contractor")
    public String addContractor(@RequestBody ContractorEntity contractor) {
        cr.save(contractor);
        return "Contractor Saved";
    }

    @GetMapping("/contractors")
    public List<ContractorEntity> getAllContractors() {
        return cr.findAll();
    }

    @GetMapping("/contractor/{id}")
    public Object getContractor(@PathVariable int id) {

        if (cr.existsById(id)) {
            return cr.findById(id).get();
        }

        return "Contractor Not Found";
    }

    @PutMapping("/contractor/{id}")
    public String updateContractor(@PathVariable int id,
                                   @RequestBody ContractorEntity contractor) {

        if (!cr.existsById(id)) {
            return "Contractor Not Found";
        }

        contractor.setContractorId(id);
        cr.save(contractor);

        return "Contractor Updated";
    }

    @DeleteMapping("/contractor/{id}")
    public String deleteContractor(@PathVariable int id) {

        if (!cr.existsById(id)) {
            return "Contractor Not Found";
        }

        cr.deleteById(id);

        return "Contractor Deleted";
    }
}