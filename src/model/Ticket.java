package model;


import java.time.LocalDate;

import model.enums.Prority;
import model.enums.Status;

public class Ticket{

    private String id;
    private String cusName;
    private String issuse;
    private Prority prority;
    private Status status;
    private int technicianId;
    private LocalDate createdAt;
    private LocalDate closeAt;
    private String resolveMsg;

    public Ticket(String id , String cusName , String issuse , Prority prority , Status status , LocalDate cretaedAt){

        this.id = id;
        this.cusName = cusName;
        this.issuse = issuse;
        this.prority = prority;
        this.status = status;
        this.createdAt = cretaedAt;
    }

    public Ticket(String id , String cusName , String issuse , Prority prority , Status status , LocalDate cretaedAt ,
        int technicianId ){

            this(id, cusName, issuse, prority, status, cretaedAt);
            this.technicianId = technicianId;
            
    }

    public String getId() {
        return id;
    }

    public String getCusName() {
        return cusName;
    }

    public String getIssuse() {
        return issuse;
    }

    public Prority getPrority() {
        return prority;
    }

    public void setStatus(Status status){
        this.status = status;
    }

    public Status getStatus() {
        return status;
    }

    public void setTechnicanId(int techId){
        this.technicianId = techId;
    }

    public int getTechnicianId() {
        return technicianId;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCloseAt(LocalDate date){
        this.closeAt = date;
    }

    public LocalDate getCloseAt() {
        return closeAt;
    }

    public String getResolveMsg(){
        return resolveMsg;
    }

    public void setResolveMsg(String resolveMsg){
        this.resolveMsg = resolveMsg;
    }

    


    
}