//// ClientRequest.java
//package com.example.demo.entity;
//
//import jakarta.persistence.*;
//import java.time.LocalDate;
//
//@Entity
//public class ClientRequest {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    private String clientName;
//    public Long getId() {
//		return id;
//	}
//	public void setId(Long id) {
//		this.id = id;
//	}
//	public String getClientName() {
//		return clientName;
//	}
//	public void setClientName(String clientName) {
//		this.clientName = clientName;
//	}
//	public String getCaseType() {
//		return caseType;
//	}
//	public void setCaseType(String caseType) {
//		this.caseType = caseType;
//	}
//	public String getUrgency() {
//		return urgency;
//	}
//	public void setUrgency(String urgency) {
//		this.urgency = urgency;
//	}
//	public String getDescription() {
//		return description;
//	}
//	public void setDescription(String description) {
//		this.description = description;
//	}
//	public LocalDate getSubmittedDate() {
//		return submittedDate;
//	}
//	public void setSubmittedDate(LocalDate submittedDate) {
//		this.submittedDate = submittedDate;
//	}
//	public String getEmail() {
//		return email;
//	}
//	public void setEmail(String email) {
//		this.email = email;
//	}
//	public String getPhone() {
//		return phone;
//	}
//	public void setPhone(String phone) {
//		this.phone = phone;
//	}
//	public boolean isRead() {
//		return read;
//	}
//	public void setRead(boolean read) {
//		this.read = read;
//	}
//	private String caseType;
//    private String urgency;
//    private String description;
//    private LocalDate submittedDate;
//    private String email;
//    private String phone;
//    private boolean read = false;
//
//    // Getters and Setters
//}


// ClientRequest.java
package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class ClientRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String clientName;
    public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getClientName() {
		return clientName;
	}
	public void setClientName(String clientName) {
		this.clientName = clientName;
	}
	public String getCaseType() {
		return caseType;
	}
	public void setCaseType(String caseType) {
		this.caseType = caseType;
	}
	public String getUrgency() {
		return urgency;
	}
	public void setUrgency(String urgency) {
		this.urgency = urgency;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDate getSubmittedDate() {
		return submittedDate;
	}
	public void setSubmittedDate(LocalDate submittedDate) {
		this.submittedDate = submittedDate;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public boolean isRead() {
		return read;
	}
	public void setRead(boolean read) {
		this.read = read;
	}
	private String caseType;
    private String urgency;
    private String description;
    private LocalDate submittedDate;
    private String email;
    private String phone;
    @ManyToOne
    @JoinColumn(name = "lawyer_id")
    private Users lawyer;

    public Users getLawyer() {
        return lawyer;
    }

    public void setLawyer(Users lawyer) {
        this.lawyer = lawyer;
    }

    private boolean read = false;
    private String requestTitle;
    private String requestDescription;
    
    private LocalDateTime submittedTime;
    private String nidFilePath;
    private String caseFilePath;

    public String getRequestTitle() {
        return requestTitle;
    }

    public void setRequestTitle(String requestTitle) {
        this.requestTitle = requestTitle;
    }

    public String getRequestDescription() {
        return requestDescription;
    }

    public void setRequestDescription(String requestDescription) {
        this.requestDescription = requestDescription;
    }

    public LocalDateTime getSubmittedTime() {
        return submittedTime;
    }

    public void setSubmittedTime(LocalDateTime submittedTime) {
        this.submittedTime = submittedTime;
    }

    public String getNidFilePath() {
        return nidFilePath;
    }

    public void setNidFilePath(String nidFilePath) {
        this.nidFilePath = nidFilePath;
    }

    public String getCaseFilePath() {
        return caseFilePath;
    }

    public void setCaseFilePath(String caseFilePath) {
        this.caseFilePath = caseFilePath;
    }

    @Enumerated(EnumType.STRING)
    private LawyerStatus status;
  
    // getters and setters
    public LawyerStatus getStatus() {
        return status;
    }

    public void setStatus(LawyerStatus status) {
        this.status = status;
    }
}

