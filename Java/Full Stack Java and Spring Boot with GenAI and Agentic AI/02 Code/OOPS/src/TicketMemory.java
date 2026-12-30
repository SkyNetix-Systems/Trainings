class ConcertTicket {
    String showName;
    String seatNumber;

    ConcertTicket(String showName, String seatNumber) {
        this.showName = showName;
        this.seatNumber = seatNumber;
    }

    // toString
    // equals
    // hashcode

    @Override
    public String toString() {
        return "Concert Ticket {show name: " + showName + ", seat number = " + seatNumber +"}";
    }

    @Override
    public int hashCode() {
        return showName.hashCode() + seatNumber.hashCode();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (!(other instanceof ConcertTicket ticket)) {
            return false;
        }

        return showName.equals(ticket.showName) && seatNumber.equals(ticket.seatNumber);
    }
}

public class TicketMemory {
    static void main() {
        ConcertTicket ticket1 = new ConcertTicket("Coldplay", "22A");
        ConcertTicket ticket2 = new ConcertTicket("Coldplay", "22A");

        System.out.println(ticket1.equals(ticket2));
        System.out.println(ticket1 == ticket2);
    }
}
