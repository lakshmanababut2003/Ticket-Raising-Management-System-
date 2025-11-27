package dto.req;



import model.enums.Prority;
import model.enums.Status;

public class TicketReq {

    private String cusName;
    private String issuse;
    private Prority prority;
    private Status status;

    public TicketReq( String cusName , String issuse , Prority prority , Status status ){

        this.cusName = cusName;
        this.issuse = issuse;
        this.prority = prority;
        this.status = status;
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

    public Status getStatus() {
        return status;
    }



    
}
