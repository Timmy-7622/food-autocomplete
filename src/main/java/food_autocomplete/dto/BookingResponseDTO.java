package food_autocomplete.dto;

public class BookingResponseDTO {

    private String status;
    private String message;
    private String orderNo;

    public BookingResponseDTO(
            String status,
            String message,
            String orderNo) {
        this.status = status;
        this.message = message;
        this.orderNo = orderNo;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getOrderNo() {
        return orderNo;
    }

}
