package ticket.booking;

import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.services.UserBookingService;
import ticket.booking.util.UserServiceUtil;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;


public class App {
    public static void main(String[] args) {

        System.out.println("Running Train Booking System");
        Scanner sc = new Scanner(System.in);

        int option = 0;
        UserBookingService userBookingService;

        try {
            userBookingService = new UserBookingService();
        } catch (IOException e) {
            System.out.println("There's something wrong");
            e.printStackTrace();
            return;
        }

        while(option!=7){
            System.out.println("Choose an Option: ");
            System.out.println("1. Sign Up");
            System.out.println("2. Log In");
            System.out.println("3. Fetch Booking");
            System.out.println("4. Search Trains");
            System.out.println("5. Book Seat");
            System.out.println("6. Cancel a Booking");
            System.out.println("7. Exit the App");
            option = sc.nextInt();
            Train trainSelectedForBooking = new Train();

            switch(option){
                case 1:
                    System.out.println("Enter the username to signup: ");
                    String nameToSignUp = sc.next();
                    System.out.println("Enter the password to signup: ");
                    String passwordtoSignup = sc.next();
                    User userToSignUp = new User(nameToSignUp, passwordtoSignup, UserServiceUtil.hashPassword(passwordtoSignup), new ArrayList<>(), UUID.randomUUID().toString());
                    userBookingService.signUp(userToSignUp);
                    break;
                case 2:
                    System.out.println("Enter the Username to Login");
                    String nameToLogin = sc.next();
                    System.out.println("Enter the Password to Login");
                    String passToLogin = sc.next();
                    User userToLogin = new User(nameToLogin, passToLogin, UserServiceUtil.hashPassword(passToLogin), new ArrayList<>(), UUID.randomUUID().toString());

                    try{
                        userBookingService = new UserBookingService(userToLogin);
                    } catch (IOException e) {
                        return;
                    }
                    break;
                case 3:
                    System.out.println("Fetching your Booking");
                    userBookingService.fetchBooking();
                    break;
                case 4:
                    System.out.println("Enter train source location: ");
                    String trainSearchSource = sc.next();
                    System.out.println("Enter Train destination location: ");
                    String trainSearchDestination = sc.next();
                    List<Train> trains = userBookingService.getTrains(trainSearchSource, trainSearchDestination);
                    int index = 1;
                    for (Train t: trains){
                        System.out.println(index+ " Train Id: " + t.getTrainId());
                        for (Map.Entry<String, String> entry: t.getStationTimes().entrySet()){
                            System.out.println("Station " + entry.getKey() + " time: " + entry.getValue());
                        }
                    }
                    System.out.println("Select a train by typing 1,2,3,4....");
                    // trainSelectedForBooking = trains.get(sc.nextInt());
                    break;
                case 5:
                    System.out.println("Select a seat out of these seats");
                    List<List<Integer>> seats = userBookingService.fetchSeats(trainSelectedForBooking);
                    for (List<Integer> row: seats){
                        for (Integer val: row){
                            System.out.print(val+" ");
                        }
                        System.out.println();
                    }
                    System.out.println("Select the seat by typing the row and column");
                    System.out.println("Enter the row");
                    int row = sc.nextInt();
                    System.out.println("Enter the column");
                    int col = sc.nextInt();
                    System.out.println("Booking your seat....");
                    Boolean booked = userBookingService.bookTrainSeat(trainSelectedForBooking, row, col);
                    if(booked.equals(Boolean.TRUE)){
                        System.out.println("Booked! Enjoy your journey");
                    }else{
                        System.out.println("Can't book this seat");
                    }
                    break;
                default:
                    break;
            }

        }
    }


}

