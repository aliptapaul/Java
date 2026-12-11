
class BusReservationWithoutSynchronise {
    boolean seatAvailable = true;

    void bookSeat(String customerName) {
        if (seatAvailable) {
            System.out.println("NAME : ALIPTA PAUL");
            System.out.println("USN : 1WN25CS029");
            System.out.println();
            System.out.println(customerName + " is booking the seat");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;
            System.out.println(customerName + " successfully booked");
        } else {
            System.out.println("Already Booked");
        }
    }
}

class Customer extends Thread {
    BusReservationWithoutSynchronise bus;
    String name;

    Customer(BusReservationWithoutSynchronise bus, String name) {
        this.bus = bus;
        this.name = name;
    }

    public void run() {
        bus.bookSeat(name);
    }
}

class Demo {
    public static void main(String args[]) {
        BusReservationWithoutSynchronise bus = new BusReservationWithoutSynchronise();

        Customer t1 = new Customer(bus, "Customer 1");
        Customer t2 = new Customer(bus, "Customer 2");
        Customer t3 = new Customer(bus, "Customer 3");

        t1.start();
        t2.start();
        t3.start();
    }
}
