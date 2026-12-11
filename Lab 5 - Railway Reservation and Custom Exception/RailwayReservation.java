import java.util.Scanner;
class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

class Reservation {

    int s1 = 0, s2 = 0, s3 = 0, s4 = 0, s5 = 0;

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException {

        if (seatNo < 1 || seatNo > 5) {
            throw new IllegalArgumentException("Invalid seat number");
        }

        if (seatNo == 1) {
            if (s1 == 1)
                throw new SeatAlreadyBookedException("Seat already booked");
            s1 = 1;
        }
        else if (seatNo == 2) {
            if (s2 == 1)
                throw new SeatAlreadyBookedException("Seat already booked");
            s2 = 1;
        }
        else if (seatNo == 3) {
            if (s3 == 1)
                throw new SeatAlreadyBookedException("Seat already booked");
            s3 = 1;
        }
        else if (seatNo == 4) {
            if (s4 == 1)
                throw new SeatAlreadyBookedException("Seat already booked");
            s4 = 1;
        }
        else {
            if (s5 == 1)
                throw new SeatAlreadyBookedException("Seat already booked");
            s5 = 1;
        }

        System.out.println("Seat booked successfully");
    }
}

public class RailwayReservation {
    public static void main(String[] args) {
        System.out.println("NAME : ALIPTA PAUL");
        System.out.println("USN : 1WN25CS029");
        System.out.println();
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.println("Enter seat number (1-5):");
            int seat = sc.nextInt();

            r.reserveSeat(seat);
        }

        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }

        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        catch (java.util.InputMismatchException e) {
            System.out.println("Incorrect user input");
        }

        finally {
            System.out.println("Transaction completed");
            sc.close();
        }
    }
}
