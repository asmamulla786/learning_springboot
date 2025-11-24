package org.learning.irctc;

import org.learning.di.ApplicationContext;
import org.learning.irctc.repository.BookingRepository;
import org.learning.irctc.repository.PostgresBookingRepository;
import org.learning.irctc.service.*;

public class IRCTCApplication {
    public static void main(String[] args) {
        ApplicationContext applicationContext = ApplicationContext.getInstance();
        BookingService bookingService = applicationContext.getBean(BookingService.class);
        CancellationService cancellationService = applicationContext.getBean(CancellationService.class);
        bookingService.bookTicket("Asma","Delhi","Hyd");
    }
}
