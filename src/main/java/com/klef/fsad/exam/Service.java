package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;

@org.springframework.stereotype.Service
public class Service 
{
    @Autowired
    Repository repo;

    public Booking addBooking(Booking b)
    {
        return repo.save(b);
    }

    public void deleteBooking(int id)
    {
        repo.deleteById(id);
    }
}