package food_autocomplete.service;

import java.util.List;

import org.springframework.stereotype.Service;

import food_autocomplete.dto.BookingDTO;
import food_autocomplete.dto.SoldSeatResponseDTO;
import food_autocomplete.entity.BookingOrder;
import food_autocomplete.entity.Member;
import food_autocomplete.repository.BookingOrderRepository;

@Service
public class BookingService {

    private final BookingOrderRepository bookingOrderRepository;
    private final MemberService memberService;

    // 建構子依賴注入 DI
    public BookingService(
            BookingOrderRepository bookingOrderRepository,
            MemberService memberService) {
        this.bookingOrderRepository = bookingOrderRepository;
        this.memberService = memberService;
    }

    public BookingOrder createBooking(BookingDTO dto, String account) {
        BookingOrder order = new BookingOrder();
        order.setOrderNo(dto.getOrderNo());
        order.setMovieName(dto.getMovieName());
        order.setCinema(dto.getCinema());
        order.setMovieDate(dto.getMovieDate());
        order.setMovieTime(dto.getMovieTime());
        order.setSeats(String.join((","), dto.getSeats()));
        order.setTicketCount(dto.getTicketCount());
        order.setTicketPrice(dto.getTicketPrice());
        order.setServiceFee(dto.getServiceFee());
        order.setTotalPrice(dto.getTotalPrice());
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
