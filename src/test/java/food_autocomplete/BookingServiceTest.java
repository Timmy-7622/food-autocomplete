package food_autocomplete;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import food_autocomplete.dto.BookingDTO;
import food_autocomplete.dto.SoldSeatResponseDTO;
import food_autocomplete.entity.BookingOrder;
import food_autocomplete.entity.Member;
import food_autocomplete.repository.BookingOrderRepository;
import food_autocomplete.service.BookingService;
import food_autocomplete.service.MemberService;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {

        @Mock
        private BookingOrderRepository bookingOrderRepository;

        @Mock
        private MemberService memberService;

        @InjectMocks
        private BookingService bookingService;

        @Test
        void testInjectMocks() {
                assertNotNull(bookingOrderRepository);
                assertNotNull(memberService);
                assertNotNull(bookingService);
        }

        @Test
        void testCreatBooking() {
                Member member = new Member();
                member.setMemberId(100L);

                BookingDTO dto = new BookingDTO();
                dto.setOrderNo("MOV001");
                dto.setSeats(List.of("A1", "A2"));

                when(memberService.findByAccount("timmy003"))
                                .thenReturn(member);
                when(bookingOrderRepository.save(any(BookingOrder.class)))
                                .thenAnswer(invocation -> invocation.getArgument(0));

                BookingOrder result = bookingService.createBooking(dto, "timmy003");
                assertNotNull(result);
                assertEquals(100L, result.getMemberId());
                assertEquals("MOV001", result.getOrderNo());
                verify(memberService).findByAccount("timmy003");
                verify(bookingOrderRepository)
                                .save(any(BookingOrder.class));
        }

        @Test
        void testGetMyBookings() {
                Member member = new Member();
                member.setMemberId(100L);

                BookingOrder order1 = new BookingOrder();
                order1.setOrderNo("MOV001");
                order1.setMemberId(100L);

                BookingOrder order2 = new BookingOrder();
                order2.setOrderNo("MOV002");
                order2.setMemberId(100L);

                List<BookingOrder> orders = List.of(order1, order2);
                when(memberService.findByAccount("timmy003"))
                                .thenReturn(member);
                when(bookingOrderRepository.findByMemberId(100L))
                                .thenReturn(orders);

                List<BookingOrder> result = bookingService.getMyBookings("timmy003");

                assertNotNull(result);
                assertEquals(2, result.size());
                assertEquals("MOV001", result.get(0).getOrderNo());
                assertEquals("MOV002", result.get(1).getOrderNo());

                verify(memberService).findByAccount("timmy003");
                verify(bookingOrderRepository).findByMemberId(100L);
        }

        @Test
        void testGetSoldSeats() {
                BookingOrder order = new BookingOrder();

                order.setMovieName("鬼滅之刃");
                order.setCinema("台北影城");
                order.setMovieDate("2026-12-08");
                order.setMovieTime("19:30");
                order.setSeats("A1,A2");

                List<BookingOrder> orders = List.of(order);
                when(bookingOrderRepository.findAll()).thenReturn(orders);
                List<SoldSeatResponseDTO> result = bookingService.getSoldSeats();

                assertNotNull(result);
                assertEquals(1, result.size());
                assertEquals("鬼滅之刃", result.get(0).getMovieName());
                assertEquals("台北影城", result.get(0).getCinema());
                assertEquals("2026-12-08", result.get(0).getMovieDate());
                assertEquals("19:30", result.get(0).getMovieTime());
                assertEquals("A1,A2", result.get(0).getSeats());

                verify(bookingOrderRepository).findAll();

        }
}
