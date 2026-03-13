package com.klef.fsad.exam;


import jakarta.persistence.Id;
public class Entity {

	public class Booking {

	    @Id
	    private int id;
	    private String name;
	    private String status;
	    private String date;

	    public Booking() {}

	    public Booking(int id, String name, String status, String date) {
	        this.id = id;
	        this.name = name;
	        this.status = status;
	        this.date = date;
	    }

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

	    public String getDate() {
	        return date;
	    }

	    public void setDate(String date) {
	        this.date = date;
	    }
	}

}
