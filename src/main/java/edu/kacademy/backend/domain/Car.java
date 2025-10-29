package edu.kacademy.backend.domain;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import java.util.Set;
import java.util.HashSet;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;
    private String brand;
    private String model;
    private String color;
   	private String registrationNumber;
    private int modelYear, price;
 
   
    @ManyToMany(mappedBy="cars")
    private Set<Owner> owners = new HashSet<Owner>();
    
    public Set<Owner> getOwners() {
    	return owners;
    }
    public void setOwners(Set<Owner> owners) {
    	this.owners = owners;
    }
   
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="owner")
    private Owner owner;
    
    public Owner getOwner() {
    	return owner;
    }
    public void setOwner(Owner owner) {
    	this.owner = owner;
    }
    public Car (String brand, String model, String color, 
    		String registrationNumber, int modelYear, int price,
    		Owner owner) {
	super();
	this.brand = brand;
	this.model = model;
	this.color = color;
	this.registrationNumber = registrationNumber;
	this.modelYear = modelYear;
	this.price = price;
	this.owner= owner;
}

    /*
    @Column(name="explanation", nullable=false, length=512)
    private String description;
    */

    // Car.java constructors
    public Car() {}

    public Car(String brand, String model, String color,
    		String registrationNumber, int modelYear, int price) {
        	super();
	        this.brand = brand;
	        this.model = model;
	        this.color = color;
	        this.registrationNumber = registrationNumber;
	        this.modelYear = modelYear;
	        this.price = price;
	}	
	public Long getId() {
		return id;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	 public String getColor() {
			return color;
		}

		public void setColor(String color) {
			this.color = color;
		}

		public String getRegistrationNumber() {
			return registrationNumber;
		}

		public void setRegistrationNumber(String registrationNumber) {
			this.registrationNumber = registrationNumber;
		}

		public int getModelYear() {
			return modelYear;
		}

		public void setModelYear(int modelYear) {
			this.modelYear = modelYear;
		}

		public int getPrice() {
			return price;
		}

		public void setPrice(int price) {
			this.price = price;
		}
	}
