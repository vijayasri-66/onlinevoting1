package com.example.onlinevoting1;



	import jakarta.persistence.*;

	@Entity
	public class Nomination {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String firstName;
	    private String lastName;
	    private String email;
	    private String password;
	    private String phoneNumber;
	    private String universityId;
	    private String electionSymbol;
	    private String department;
	    private String year;

	    private String status = "PENDING";

	    public Nomination() {}

	    // getters & setters
	}