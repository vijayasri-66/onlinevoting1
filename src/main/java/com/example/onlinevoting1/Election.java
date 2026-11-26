package com.example.onlinevoting1;
   import jakarta.persistence.*;

	@Entity
	public class Election {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;
	    private String startDate;
	    private String endDate;
	    private String status;

	    // getters and setters
	    public Long getId() { return id; }

	    public void setId(Long id) { this.id = id; }

	    public String getName() { return name; }

	    public void setName(String name) { this.name = name; }

	    public String getStartDate() { return startDate; }

	    public void setStartDate(String startDate) { this.startDate = startDate; }

	    public String getEndDate() { return endDate; }

	    public void setEndDate(String endDate) { this.endDate = endDate; }

	    public String getStatus() { return status; }

	    public void setStatus(String status) { this.status = status; }
	}

