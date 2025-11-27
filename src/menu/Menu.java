package menu;

public class Menu {

    public static void EntryMenu(){

        System.out.println();
        System.out.println("=============== Welcome to TMS =================");
        System.out.println("1.Customer Area");
        System.out.println("2.Admin / Technician ");
        System.out.println("3.Exit");
        System.out.println();
    }

    public static void adminMenu(){

        System.out.println();
        System.out.println("=============== Welcome to Admin Dashboard =================");
        System.out.println("1.Add Users ");
        System.out.println("2.View All Users");
        System.out.println("3.View All Tickets");
        System.out.println("4.View Ticket By Status");
        System.out.println("5.View Ticket By Technicans");
        System.out.println("6.Logout");
        System.out.println();
        
    }

    public static void customerMenu(){

        System.out.println();
        System.out.println("=============== Welcome to Customer Dashboard  =================");
        System.out.println("1.Raise a Ticket");
        System.out.println("2.View Ticket Status");
        System.out.println("3.Exit");
        System.out.println();

    }

    public static void techncianMenu(){

        System.out.println();
        System.out.println("=============== Welcome to Technician Dashboard  =================");
        System.out.println("1.View Open Ticket");
        System.out.println("2.Pick a Ticket ");
        System.out.println("3.Update Ticket");
        System.out.println("4.Logout");
        System.out.println();

    }


    
}
