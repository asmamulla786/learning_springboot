package org.learning.irctc;

import org.learning.di.ApplicationContext;
import org.learning.irctc.gateway.PaymentGateway;
import org.learning.irctc.repository.StationRepository;
import org.learning.irctc.repository.UserRepository;
import org.learning.irctc.service.*;

public class IRCTCApplication {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new ApplicationContext();
        UserRepository userRepository = applicationContext.get(UserRepository.class);

        if(userRepository == null){
            throw new RuntimeException("Unable to create user repository");
        }

        System.out.println("User repository is created successfully");
//        bookTicket();

    }

    private static void bookTicket() {
        StationRepository stationRepository = new StationRepository();
        StationService stationService = new StationService(stationRepository);
        BookingService bookingService = getBookingService(stationService);
        CancellationService cancellationService = new CancellationService(bookingService);

        stationService.searchStation("Delhi");
        bookingService.bookTicket("Asma","Delhi","Hyd");
        cancellationService.cancelTicket(124);
    }

    private static BookingService getBookingService(StationService stationService) {
        PaymentGateway paymentGateway = new PaymentGateway();
        PaymentService paymentService = new PaymentService(paymentGateway);
        OfferService offerService = new OfferService();
        DiscountService discountService = new DiscountService(offerService);
        UserRepository userRepository = new UserRepository();
        UserService userService = new UserService(userRepository);
        return null;
    }
}
