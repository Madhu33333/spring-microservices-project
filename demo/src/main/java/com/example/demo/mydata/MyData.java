package com.example.demo.mydata;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "my_data")
@Data
public class MyData {
	
	 @Id
	 private Long id;
	    private String name;
	    private Long createdAt;

	    public MyData() {}
	    public MyData(Long id, String name, Long createdAt) {
	        this.id = id;
	        this.name = name;
	        this.createdAt = createdAt;
	    }
	    public Long getId() { return id; }
	    public String getName() { return name; }
	    public Long getCreatedAt() { return createdAt; }
	    public void setId(Long id) { this.id = id; }
	    public void setName(String name) { this.name = name; }
	    public void setCreatedAt(Long createdAt) { this.createdAt = createdAt; }
	}


