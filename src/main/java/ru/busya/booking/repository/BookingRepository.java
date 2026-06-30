package ru.busya.booking.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.busya.booking.model.booking.Booking;

@Service
public interface BookingRepository extends CrudRepository<Booking, Long> {

    void deleteByUser(Long user);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = """
            update Booking as b set b.bookingStatus = 'DEACTIVATED' where b.id = :id
            """)
    int deactivateBookingById(Long id);
}
