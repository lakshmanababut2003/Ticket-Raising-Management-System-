package dto.res;

import java.time.LocalDate;

import model.enums.Prority;
import model.enums.Status;

public class TicketRes {

    private String id;
    private String cusName;
    private String issuse;
    private Prority prority;
    private Status status;
    private String technicianName;
    private LocalDate createdAt;
    private LocalDate closeAt;
    private String resolveMsg;

    public TicketRes(String id , String cusName , String issuse , Prority prority , Status status , LocalDate cretaedAt){

        this.id = id;
        this.cusName = cusName;
        this.issuse = issuse;
        this.prority = prority;
        this.status = status;
        this.createdAt = cretaedAt;
    }

    public TicketRes(String id , String cusName , String issuse , Prority prority , Status status , LocalDate cretaedAt ,
        String technicianName ){

            this(id, cusName, issuse, prority, status, cretaedAt);
            this.technicianName = technicianName;
    }

    public TicketRes(String id , String cusName , String issuse , Prority prority , Status status , LocalDate cretaedAt ,
        String technicianName , String resolveMsg ){

            this(id, cusName, issuse, prority, status, cretaedAt , technicianName);
            this.resolveMsg = resolveMsg;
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

    public String getTechnician() {
        return technicianName;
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

    public void setResolveMsg(String msg){
        this.resolveMsg = msg;
    }

    
}
