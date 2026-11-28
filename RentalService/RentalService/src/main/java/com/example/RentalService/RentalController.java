package com.example.RentalService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RentalController {

    @Autowired
    RentalRepository rr;

    @PostMapping("/rental")
    public String addRental(@RequestBody RentalEntity rental) {
        rr.save(rental);
        return "Rental Saved";
    }

    @GetMapping("/rentals")
    public List<RentalEntity> getAllRentals() {
        return rr.findAll();
    }

    @GetMapping("/rental/{id}")
    public Object getRental(@PathVariable int id) {
        if (!rr.existsById(id)) {
            return "Rental Not Found";
        }
        return rr.findById(id).get();
    }

    @PutMapping("/rental/{id}")
    public String updateRental(@PathVariable int id,
                               @RequestBody RentalEntity rental) {
        if (!rr.existsById(id)) {
            return "Rental Not Found";
        }

        rental.setRentalId(id);
        rr.save(rental);
        return "Rental Updated";
    }

    @DeleteMapping("/rental/{id}")
    public String deleteRental(@PathVariable int id) {
        if (!rr.existsById(id)) {
            return "Rental Not Found";
        }

        rr.deleteById(id);
        return "Rental Deleted";
    }
}