package food_autocomplete;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import food_autocomplete.dto.BookingDTO;
import food_autocomplete.dto.SoldSeatResponseDTO;
import food_autocomplete.dto.TicketDTO;
import food_autocomplete.entity.BookingOrder;
import food_autocomplete.entity.Member;
import food_autocomplete.repository.BookingOrderRepository;
import food_autocomplete.service.BookingService;
import food_autocomplete.service.MemberService;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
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
                dto.setMovieName("鬼滅之刃");
                dto.setCinema("台北影城");
                dto.setMovieDate("2026-12-20");
                dto.setMovieTime("19:30");
                dto.setSeats(List.of("A1", "A2"));

                // 設定購買票種
                TicketDTO ticket = new TicketDTO();
                ticket.setName("雙人套票");
                ticket.setCount(1);
                dto.setTickets(List.of(ticket));

                when(bookingOrderRepository
                                .findByMovieNameAndCinemaAndMovieDateAndMovieTime(
                                                "鬼滅之刃",
                                                "台北影城",
                                                "2026-12-20",
                                                "19:30"))
                                .thenReturn(List.of());

                when(memberService.findByAccount("timmy003"))
                                .thenReturn(member);
                when(bookingOrderRepository.save(any(BookingOrder.class)))
                                .thenAnswer(invocation -> invocation.getArgument(0));

                BookingOrder result = bookingService.createBooking(dto, "timmy003");
                assertNotNull(result);
                assertEquals(100L, result.getMemberId());
                assertEquals("MOV001", result.getOrderNo());
                assertEquals(2, result.getTicketCount());
                assertEquals(640, result.getTicketPrice());
                assertEquals(40, result.getServiceFee());
                assertEquals(680, result.getTotalPrice());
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

        @Test
        void testInvalidTicketType() {
                BookingDTO dto = new BookingDTO();
                dto.setSeats(List.of("A1"));

                TicketDTO ticket = new TicketDTO();
                ticket.setName("免費票");
                ticket.setCount(1);
                dto.setTickets(List.of(ticket));

                ResponseStatusException exception = assertThrows(
                                ResponseStatusException.class, () -> bookingService.createBooking(dto, "timmy003"));
                assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
                assertEquals("無效的票種", exception.getReason());

                verify(bookingOrderRepository, never())
                                .save(any(BookingOrder.class));

        }

        @Test
        void testInvalidTicketCount() {
                BookingDTO dto = new BookingDTO();
                dto.setSeats(List.of("A1"));
                TicketDTO ticket = new TicketDTO();
                ticket.setName("全票");
                ticket.setCount(-1);
                dto.setTickets(List.of(ticket));

                ResponseStatusException exception = assertThrows(
                                ResponseStatusException.class, () -> bookingService.createBooking(dto, "timmy003"));

                assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
                assertEquals("購買數量不正確", exception.getReason());
                verify(bookingOrderRepository, never()).save(any(BookingOrder.class));
        }

        @Test
        void testTicketSeatCountMismatch() {
                BookingDTO dto = new BookingDTO();
                dto.setSeats(List.of("A1", "A2"));

                TicketDTO ticket = new TicketDTO();
                ticket.setName("全票");
                ticket.setCount(1);
                dto.setTickets(List.of(ticket));

                ResponseStatusException exception = assertThrows(
                                ResponseStatusException.class, () -> bookingService.createBooking(dto, "timmy003"));

                assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
                assertEquals("票數與座位數不一致", exception.getReason());
                verify(bookingOrderRepository, never()).save(any(BookingOrder.class));

        }

        @Test
        void testDuplicateSeats() {
                BookingDTO dto = new BookingDTO();
                dto.setSeats(List.of("A1", "A1"));
                TicketDTO ticket = new TicketDTO();
                ticket.setName("全票");
                ticket.setCount(2);
                dto.setTickets(List.of(ticket));

                ResponseStatusException exception = assertThrows(
                                ResponseStatusException.class, () -> bookingService.createBooking(dto, "timmy003"));

                assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
                assertEquals("不得選擇重複座位", exception.getReason());
                verify(bookingOrderRepository, never()).save(any(BookingOrder.class));

        }

        @Test
        void testSeatAlreadySold() {
                BookingDTO dto = new BookingDTO();
                dto.setMovieName("鬼滅之刃");
                dto.setCinema("台北影城");
                dto.setMovieDate("2026-12-20");
                dto.setMovieTime("19:30");
                dto.setSeats(List.of("A1"));
                TicketDTO ticket = new TicketDTO();
                ticket.setName("全票");
                ticket.setCount(1);
                dto.setTickets(List.of(ticket));

                BookingOrder existingOrder = new BookingOrder();
                existingOrder.setSeats("A1,A2");
                when(bookingOrderRepository.findByMovieNameAndCinemaAndMovieDateAndMovieTime("鬼滅之刃", "台北影城",
                                "2026-12-20", "19:30")).thenReturn(List.of(existingOrder));
                ResponseStatusException exception = assertThrows(
                                ResponseStatusException.class, () -> bookingService.createBooking(dto, "timmy003"));
                assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());
                assertEquals("座位 A1 已被購買，請重新選擇座位",
                                exception.getReason());
                verify(bookingOrderRepository, never())
                                .save(any(BookingOrder.class));

        }

}
