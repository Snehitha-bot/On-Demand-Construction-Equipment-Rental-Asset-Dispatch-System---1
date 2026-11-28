package com.example.EquipmentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EquipmentController {

    @Autowired
    EquipmentRepository er;

    @PostMapping("/equipment")
    public String addEquipment(@RequestBody EquipmentEntity equipment) {
        er.save(equipment);
        return "Equipment Saved";
    }

    @GetMapping("/equipments")
    public List<EquipmentEntity> getAllEquipment() {
        return er.findAll();
    }

    @GetMapping("/equipment/{id}")
    public Object getEquipment(@PathVariable int id) {
        if (!er.existsById(id)) {
            return "Equipment Not Found";
        }
        return er.findById(id).get();
    }

    @PutMapping("/equipment/{id}")
    public String updateEquipment(@PathVariable int id,
                                  @RequestBody EquipmentEntity equipment) {
        if (!er.existsById(id)) {
            return "Equipment Not Found";
        }

        equipment.setEquipmentId(id);
        er.save(equipment);
        return "Equipment Updated";
    }

    @DeleteMapping("/equipment/{id}")
    public String deleteEquipment(@PathVariable int id) {
        if (!er.existsById(id)) {
            return "Equipment Not Found";
        }

        er.deleteById(id);
        return "Equipment Deleted";
    }
}