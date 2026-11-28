package com.example.DispatchService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DispatchController {

    @Autowired
    DispatchRepository dr;

    @PostMapping("/dispatch")
    public String addDispatch(@RequestBody DispatchEntity dispatch) {
        dr.save(dispatch);
        return "Dispatch Saved";
    }

    @GetMapping("/dispatches")
    public List<DispatchEntity> getAllDispatches() {
        return dr.findAll();
    }

    @GetMapping("/dispatch/{id}")
    public Object getDispatch(@PathVariable int id) {
        if (!dr.existsById(id)) {
            return "Dispatch Not Found";
        }
        return dr.findById(id).get();
    }

    @PutMapping("/dispatch/{id}")
    public String updateDispatch(@PathVariable int id,
                                 @RequestBody DispatchEntity dispatch) {
        if (!dr.existsById(id)) {
            return "Dispatch Not Found";
        }

        dispatch.setDispatchId(id);
        dr.save(dispatch);
        return "Dispatch Updated";
    }

    @DeleteMapping("/dispatch/{id}")
    public String deleteDispatch(@PathVariable int id) {
        if (!dr.existsById(id)) {
            return "Dispatch Not Found";
        }

        dr.deleteById(id);
        return "Dispatch Deleted";
    }
}