package org.learning.irctc.repository;

import org.learning.di.annotations.Component;
import org.learning.di.annotations.Primary;

@Component
public class MongoBookingRepository implements BookingRepository {
    @Override
    public void saveBooking() {
        System.out.println("Booking via Mongo......");
    }
}
