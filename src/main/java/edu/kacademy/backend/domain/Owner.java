package edu.kacademy.backend.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import java.util.List;

@Entity
public class Owner {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long ownerid;
	
	private String firstname, lastname;
	
	@ManyToMany(cascade=CascadeType.PERSIST)
	@JoinTable(name="car_owner",joinColumns = 
	        {
	        @JoinColumn(name="ownerid") },
	        inverseJoinColumns = 
	        {
	        @JoinColumn(name="id") }
	)
	private Set<Car> cars = new HashSet<Car>();
	public Set<Car> getCars() {
	    return cars;
	}
	public void setCars(Set<Car> cars) {
	    this.cars = cars;
	}

	//gitgit uploads
	
	private Set<Car> cars = new HashSet<Car>();
	/*public Set<Car> getCars() {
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
	
	public List<Car> getCars() {
		return cars;
	}
	public void setCars(List<Car> cars) {
		this.cars = cars;
	}
	
}
