package com.example.mobile_inventory_system.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Mobile {
	@Id
	@Column(length = 50)
private int id;
	@Column(length = 50)
private String name;
	@Column(length = 50)
private String model;
	@Column(length = 50)
private long price;
}
