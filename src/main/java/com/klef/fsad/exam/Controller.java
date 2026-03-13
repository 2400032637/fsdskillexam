package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class Controller 
{
    @Autowired
    Service service;

    @PostMapping("/booking")
    public Booking addBooking(@RequestBody Booking b)
    {
        return service.addBooking(b);
    }

    @DeleteMapping("/booking/{id}")
    public String deleteBooking(@PathVariable int id)
    {
        service.deleteBooking(id);
        return "Booking Deleted";
    }
}