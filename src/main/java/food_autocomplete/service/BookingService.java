package food_autocomplete.service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import food_autocomplete.dto.BookingDTO;
import food_autocomplete.dto.SoldSeatResponseDTO;
import food_autocomplete.dto.TicketDTO;
import food_autocomplete.entity.BookingOrder;
import food_autocomplete.entity.Member;
import food_autocomplete.repository.BookingOrderRepository;

@Service
public class BookingService {

    private final BookingOrderRepository bookingOrderRepository;
    private final MemberService memberService;

    private static final Map<String, Integer> TICKET_PRICES = Map.of(
            "單人套票", 330,
            "雙人套票", 640,
            "學生套票", 310,
            "全票", 350,
            "優待票", 330,
            "敬老票", 175,
            "愛心票", 175);
    // 每份票種包含的座位數
    private static final Map<String, Integer> TICKET_SEAT_COUNTS = Map.of(
            "單人套票", 1,
            "雙人套票", 2,
            "學生套票", 1,
            "全票", 1,
            "優待票", 1,
            "敬老票", 1,
            "愛心票", 1);
    // 每個座位的訂票手續費
    private static final int SERVICE_FEE_PER_SEAT = 20;

    // 建構子依賴注入 DI
    public BookingService(
            BookingOrderRepository bookingOrderRepository,
            MemberService memberService) {
        this.bookingOrderRepository = bookingOrderRepository;
        this.memberService = memberService;
    }

    public BookingOrder createBooking(BookingDTO dto, String account) {
        int ticketCount = 0;
        int ticketPrice = 0;
        for (TicketDTO ticket : dto.getTickets()) {
            String name = ticket.getName();
            int count = ticket.getCount();
            Integer price = TICKET_PRICES.get(name);
            Integer seatCount = TICKET_SEAT_COUNTS.get(name);
            // 驗證票種是否存在
            if (price == null || seatCount == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "無效的票種");
            }
            if (count <= 0 || count > 100) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "購買數量不正確");
            }

            ticketCount += count * seatCount;
            ticketPrice += count * price;
            if (ticketCount > 100) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "超過影廳座位數量");
            }
        }
        // 驗證票數與座位數是否一致
        if (ticketCount != dto.getSeats().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "票數與座位數不一致");
        }
        // 驗證有沒有選到重複的座位
        if (dto.getSeats().stream().distinct().count() != dto.getSeats().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "不得選擇重複座位");
        }
        // 去資料庫查與訂單一樣的場次已售座位
        List<BookingOrder> existingOeders = bookingOrderRepository.findByMovieNameAndCinemaAndMovieDateAndMovieTime(
                dto.getMovieName(), dto.getCinema(), dto.getMovieDate(), dto.getMovieTime());
        for (BookingOrder existingOeder : existingOeders) {
            List<String> soldSeats = Arrays.asList(existingOeder.getSeats().split(","));
            for (String seat : dto.getSeats()) {
                if (soldSeats.contains(seat)) {
                    throw new ResponseStatusException(HttpStatus.CONFLICT,
                            "座位 " + seat + " 已被購買，請重新選擇座位");
                }
            }
        }

        int serviceFee = ticketCount * SERVICE_FEE_PER_SEAT;
        int totalPrice = ticketPrice + serviceFee;

        BookingOrder order = new BookingOrder();
        order.setOrderNo(dto.getOrderNo());
        order.setMovieName(dto.getMovieName());
        order.setCinema(dto.getCinema());
        order.setMovieDate(dto.getMovieDate());
        order.setMovieTime(dto.getMovieTime());
        order.setSeats(String.join((","), dto.getSeats()));
        order.setTicketCount(ticketCount);
        order.setTicketPrice(ticketPrice);
        order.setServiceFee(serviceFee);
        order.setTotalPrice(totalPrice);
        order.setBuyerName(dto.getBuyerName());
        order.setBuyerPhone(dto.getBuyerPhone());
        order.setBuyerEmail(dto.getBuyerEmail());
        order.setInvoiceType(dto.getInvoiceType());
        order.setInvoiceCarrier(dto.getInvoiceCarrier());
        order.setMobileBarcode(dto.getMobileBarcode());
        order.setCompanyName(dto.getCompanyName());

        // 查詢會員並綁定訂單
        Member member = memberService.findByAccount(account);
        order.setMemberId(member.getMemberId());

        return bookingOrderRepository.save(order);

    }

    // 查詢已售座位資訊
    public List<SoldSeatResponseDTO> getSoldSeats() {

        List<BookingOrder> orders = bookingOrderRepository.findAll();
        // stream() 是 Java 提供的資料處理功能，可以對集合中的元素進行轉換、篩選等操作。
        // 你可以先把它理解成： 準備依序處理 orders 裡面的每一筆資料。
        return orders.stream()
                .map(order -> new SoldSeatResponseDTO(
                        order.getMovieName(),
                        order.getCinema(),
                        order.getMovieDate(),
                        order.getMovieTime(),
                        order.getSeats()))
                .toList();
        // 最後的 toList() 就是把轉換結果收集成一個新的 List。
    }

    public List<BookingOrder> getMyBookings(String account) {
        Member member = memberService.findByAccount(account);
        return bookingOrderRepository.findByMemberId(member.getMemberId());
    }
}
