package food_autocomplete.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import food_autocomplete.service.BookingService;
import jakarta.validation.Valid;
import food_autocomplete.dto.BookingDTO;
import food_autocomplete.dto.BookingResponseDTO;
import food_autocomplete.dto.SoldSeatResponseDTO;
import food_autocomplete.entity.BookingOrder;

// 當你在一個類別的上方加上 @RestController，這個類別就變成了一個 Web 伺服器的後端接口，可以接收前端發送過來的 HTTP 請求
@RestController
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/booking")
    // 這裡的 Authentication 是 Spring Security 提供的登入身分資訊。
    public BookingResponseDTO booking(@Valid @RequestBody BookingDTO dto, Authentication authentication) {

        // 確認目前有已登入的會員
        if (authentication == null || !authentication.isAuthenticated()
                || "anonymousUser".equals(authentication.getPrincipal())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                    "請先登入會員");
        }
        String account = authentication.getName();
        BookingOrder order = bookingService.createBooking(dto, account);

        // // 組合 API 回傳結果
        // Map<String, Object> result = new HashMap<>();
        // result.put("status", "success");
        // result.put("message", "訂票成功");
        // result.put("orderNo", order.getOrderNo());

        return new BookingResponseDTO("success", "訂票成功", order.getOrderNo());
    }

    @GetMapping("/booking/list")
    public List<SoldSeatResponseDTO> getAll() {
        return bookingService.getSoldSeats();
    }

    @GetMapping("/booking/my")
    public List<BookingOrder> getMyBookings(Authentication authentication) {
        String account = authentication.getName();
        return bookingService.getMyBookings(account);
    }

}
