package org.learning.irctc.repository;

import org.learning.di.annotations.Component;
import org.learning.di.annotations.Primary;

@Component
public class PostgresBookingRepository implements BookingRepository {
    @Override
    public void saveBooking(){
        System.out.println("Booking via postgres.....");
    }
}
