import java.util.ArrayList;
import java.util.List;
class Book {
    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }
}

class Professor {
    private String name;

    public Professor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class LibrarySystem {
    public void checkout(Professor p, Book b) {
        System.out.println(p.getName() + " has checked out " + b.getTitle() + " for research.");
    }
}


class SmartDevice {
    private String brand;
    private boolean isPowerOn;

    public SmartDevice(String brand, boolean isPowerOn) {
        this.brand = brand;
        this.isPowerOn = isPowerOn;
    }

    public String toString() {
        return "Brand: " + brand + ", Power: " + (isPowerOn ? "ON" : "OFF");
    }
}

class Hub<T> {
    private T device;

    public void storeDevice(T item) {
        device = item;
    }

    public T getDevice() {
        return device;
    }

    public void statusReport() {
        System.out.println("Connected device: " + device);
    }
}

class BoardingPass {
    private String seatNumber;
    private String gate;

    public BoardingPass(String seatNumber, String gate) {
        this.seatNumber = seatNumber;
        this.gate = gate;
    }

    public String toString() {
        return "Seat: " + seatNumber + ", Gate: " + gate;
    }
}

class Flight {
    private String flightID;
    private String destination;
    private BoardingPass boardingPass;

    public Flight(String flightID, String destination, String seatNumber, String gate) {
        this.flightID = flightID;
        this.destination = destination;
        this.boardingPass = new BoardingPass(seatNumber, gate);
    }

    public void showInfo() {
        System.out.println("Flight: " + flightID);
        System.out.println("Destination: " + destination);
        System.out.println(boardingPass);
    }
}

public class Main {
    public static void main(String[] args) {
        //Problem.1
        Flight flight = new Flight("HY101", "London", "12A", "G5");
        flight.showInfo();

        //Problem.2
        SmartDevice tv = new SmartDevice("Samsung", true);

        Hub<SmartDevice> hub = new Hub<>();
        hub.storeDevice(tv);

        hub.statusReport();

        //Problem.3
        Professor prof = new Professor("Dr. Smith");
        Book book = new Book("Artificial Intelligence", "Russell");

        LibrarySystem library = new LibrarySystem();
        library.checkout(prof, book);
    }
}