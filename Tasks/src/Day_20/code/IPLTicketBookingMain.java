package Day_20.code;

class IPLTicketBooking {

    boolean ticketAvailable = true;

    synchronized void bookTicket() {

        String fan = Thread.currentThread().getName();

        System.out.println(fan + " is trying to book IPL Ticket No: 101");

        if (ticketAvailable) {

            System.out.println("Checking Ticket Availability...");

            try {
                Thread.sleep(2000);
            }
            catch (Exception e) {
                System.out.println(e);
            }

            ticketAvailable = false;

            System.out.println("IPL Ticket Booked Successfully!");
            System.out.println("Fan Name: " + fan);
            System.out.println("Ticket Number: 101");
            System.out.println("Match: CSK vs MI");

        }
        else {

            System.out.println("Sorry! IPL Ticket Already Booked.");

            System.out.println(fan + " could not book the ticket.");
        }
    }
}

public class IPLTicketBookingMain {

    public static void main(String[] args) {

        IPLTicketBooking ipl = new IPLTicketBooking();

        Thread t1 = new Thread(() -> ipl.bookTicket(), "Person 1");
        Thread t2 = new Thread(() -> ipl.bookTicket(), "Person 2");
        t1.start();
        t2.start();
    }
}
