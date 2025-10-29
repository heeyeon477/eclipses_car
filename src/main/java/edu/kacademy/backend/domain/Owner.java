package edu.kacademy.backend.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.CascadeType;
import java.util.Set;
import java.util.HashSet;

@Entity
public class Owner {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long ownerid;
	
	private String firstname, lastname;
	/*
	@ManyToMany(cascade=CascadeType.PERSIST)
	@JoinTable(name="car_owner",joinColumns = 
	        {
	        @JoinColumn(name="ownerid") },
	        inverseJoinColumns = 
	        {
	        @JoinColumn(name="id") }
	)
	*/
	@ManyToMany(cascade = CascadeType.PERSIST)
	@JoinTable (
		name = "car_owner",
		joinColumns = @JoinColumn(name = "ownerid"),
		inverseJoinColumns = @JoinColumn(name = "carid")
	)
		
	private Set<Car> cars = new HashSet<Car>();
	
	/*
	public Set<Car> getCars() {
	    return cars;
	}
	public void setCars(Set<Car> cars) {
	    this.cars = cars;
	}
	
	public Set<Car> getCars() {
		return cars;
	}
	public void setCars(Set<Car> cars) {
		this.cars = cars;
	}

	
	@OneToMany(cascade=CascadeType.ALL, mappedBy="owner")
	private List<Car> cars;
	*/
	

	public Owner() {
	}
	public Owner(String firstname, String lastname) {
		super();
		this.firstname = firstname;
		this.lastname = lastname;
	}
	public Long getOwnerid() {
		return ownerid;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	
	public Set<Car> getCars() {
		return cars;
	}
	public void setCars(Set<Car> cars) {
		this.cars = cars;
	}
	
}
