package entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

/**
 * --------------------------------------------
 * Author: Shamodha Sahan
 * GitHub: https://github.com/shamodhas
 * Website: https://shamodha.com
 * --------------------------------------------
 * Created: 8/4/2025 12:03 PM
 * Project: hibernate-start
 * --------------------------------------------
 **/

@Entity
@Table(name = "customer_table")
public class Customer {
    @Id // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment
    // IDENTITY - auto increment
    // AUTO - JPA picks best strategy based on database dialect
    // SEQUENCE - using database SEQUENCE
    private int id;

    @Column(name = "customer_name", nullable = false)
    private String name;

    @Embedded
    private FullName fullName;
    // first name, last name

    @Transient // non persistent, not save in database
    private String debitCardNumber;

    // text
    // large data (text or binary data)
    // binary data - BASE64 (image like any file can save on db)
    @Lob
    private String address;

    private BigDecimal price; // 0000.00

    public Customer() {
    }

    public Customer(int id, String name, FullName fullName, String debitCardNumber, String address, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.fullName = fullName;
        this.debitCardNumber = debitCardNumber;
        this.address = address;
        this.price = price;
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

    public FullName getFullName() {
        return fullName;
    }

    public void setFullName(FullName fullName) {
        this.fullName = fullName;
    }

    public String getDebitCardNumber() {
        return debitCardNumber;
    }

    public void setDebitCardNumber(String debitCardNumber) {
        this.debitCardNumber = debitCardNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
