package tptyAITS;
import java.io.FileWriter;//imports file writer so we can write booking logs to a file
import java.io.IOException;//import IOExceptions to catch file IO errors
import java.util.*;//import HashMaps,List etc..
  class Train { //starts train class
    public static int trainCount = 1;//static counter shared by all trains
    public int trainID;//unique train id
    public int seats;//no.of seats available
    public double price;//per seat price
    public int nextSeatNumber;// next seat no.of to allocate in the train

    public HashMap<Integer, String> passengerDetails;//stores details of passenger
    public Train() {
        this.trainID = trainCount++;
        this.seats = 50; // Each train has 50 seats
        this.price = 500.0; // Ticket cost
        this.passengerDetails = new HashMap<>();
        this.nextSeatNumber = 1;
    }
    public void addPassengerDetails(int passengerID, List<String[]> passengerInfos) {
        StringBuilder detail = new StringBuilder();

        for (String[] info : passengerInfos) {
            String name = info[0];
            int age = Integer.parseInt(info[1]);
            String gender = info[2];

            detail.append("Passenger ID: ").append(passengerID)
                  .append(", Name: ").append(name)
                  .append(", Age: ").append(age)
                  .append(", Gender: ").append(gender)
                  .append(", Seat: ").append(nextSeatNumber++)
                  .append(", Fare: ₹ ").append(price)
                  .append("\n");
        }

        passengerDetails.put(passengerID, detail.toString());
        seats -= passengerInfos.size();

        writeToFile("BOOKED", passengerID, detail.toString());
    }

    public void cancelTicket(int passengerID) {
        if (passengerDetails.containsKey(passengerID)) {
            String details = passengerDetails.get(passengerID);
            int ticketCount = countBookedTickets(details);

            seats += ticketCount;
            passengerDetails.remove(passengerID);

            System.out.println("Passenger ID " + passengerID + " booking cancelled.");

            writeToFile("CANCELLED", passengerID, details);
        } else {
            System.out.println("Passenger ID " + passengerID + " not found.");
        }
    }

    private int countBookedTickets(String details) {
        return (int) details.lines().count();
    }

    public void trainSummary() {
        System.out.println("Train " + trainID + " Summary:");
        System.out.println("Available Seats: " + seats);
        System.out.println("Ticket Price: ₹" + price);
    }

    public void printDetails() {
        System.out.println("\n--- Train " + trainID + " Passenger Details ---");
        for (String detail : passengerDetails.values()) {
            System.out.print(detail);
        }
    }

    private void writeToFile(String action, int passengerID, String content) {
        try (FileWriter writer = new FileWriter("railway_bookings.txt", true)) {
            writer.write("[" + action + "] Train ID: " + trainID + ", Passenger ID: " + passengerID + "\n");
            writer.write(content);
            writer.write("------------------------------------------------------------\n");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}//
public class RailwayReservation {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Train> trains = new ArrayList<>();
    private static int passengerID = 1;

    public static void main(String[] args) {
        initializeTrains();
        while (true) {
            System.out.println("\n--- Railway Reservation System ---");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Print Train Details");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int ch = readInt();

            switch (ch) {
                case 1 -> handleBooking();
                case 2 -> handleCancellation();
                case 3 -> printAllTrains();
                case 4 -> {
                    System.out.println("Exiting... Thank you for using Railway Reservation System!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void initializeTrains() {
        for (int i = 0; i < 3; i++) { // 3 trains
            trains.add(new Train());
        }
    }

    private static void handleBooking() {
        System.out.print("Enter Train ID: ");
        int tid = readInt();

        Train currentTrain = getTrainById(tid);
        if (currentTrain == null) {
            return;
        }

        System.out.print("Enter number of seats to book: ");
        int seatCount = readInt();

        if (seatCount <= 0) {
            System.out.println("Invalid seat count.");
            return;
        }

        if (seatCount > currentTrain.seats) {
            System.out.println("Not enough seats available.");
            return;
        }

        List<String[]> passengerInfos = new ArrayList<>();

        for (int i = 1; i <= seatCount; i++) {
            System.out.println("\nEnter details for Passenger " + i + ":");

            sc.nextLine(); // consume newline
            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = readInt();

            System.out.print("Gender: ");
            String gender = sc.next();

            passengerInfos.add(new String[]{name, String.valueOf(age), gender});
        }

        currentTrain.addPassengerDetails(passengerID, passengerInfos);
        System.out.println("Booking Successful! Passenger Group ID: " + passengerID);
        currentTrain.trainSummary();

        passengerID++;
    }

    private static void handleCancellation() {
        System.out.print("Enter Train ID: ");
        int tid = readInt();

        Train currentTrain = getTrainById(tid);
        if (currentTrain == null) {
            return;
        }

        System.out.print("Enter Passenger ID to cancel: ");
        int pid = readInt();

        currentTrain.cancelTicket(pid);
        currentTrain.trainSummary();
    }

    private static void printAllTrains() {
        for (Train t : trains) {
            if (t.passengerDetails.isEmpty()) {
                System.out.println("No passengers for Train " + t.trainID);
            } else {
                t.printDetails();
            }
        }
    }

    private static Train getTrainById(int tid) {
        for (Train t : trains) {
            if (t.trainID == tid) {
                return t;
            }
        }
        System.out.println("Invalid Train ID.");
        return null;
    }

    private static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }
}