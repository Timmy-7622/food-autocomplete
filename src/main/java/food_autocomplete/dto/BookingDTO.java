package food_autocomplete.dto;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class BookingDTO {
    @NotBlank(message = "訂單編號不得為空")
    private String orderNo;
    @NotBlank(message = "電影名稱不得為空")
    private String movieName;
    @NotBlank(message = "影城不得為空")
    private String cinema;
    @NotBlank(message = "電影日期不得為空")
    private String movieDate;
    @NotBlank(message = "電影時間不得為空")
    private String movieTime;
    @NotEmpty(message = "請至少選擇一個座位")
    private List<@NotBlank(message = "座位編號不得為空") String> seats;
    @Min(value = 1, message = "至少需要買一張票")
    private Integer ticketCount;
    @Min(value = 0, message = "票價不得小於零")
    private Integer ticketPrice;
    @NotNull(message = "服務費不得為空")
    @Min(value = 0, message = "服務費不得小於零")
    private Integer serviceFee;
    @NotNull(message = "總金額不得為空")
    @Min(value = 1, message = "總金額必須大於零")
    private Integer totalPrice;
    @NotBlank(message = "訂購人姓名不得為空")
    private String buyerName;
    @NotBlank(message = "訂購人電話不得為空")
    private String buyerPhone;
    @NotBlank(message = "Email 不得為空")
    @Email(message = "Email 格式不正確")
    private String buyerEmail;
    private String invoiceType;
    private String invoiceCarrier;
    private String mobileBarcode;
    private String companyName;
    private String companyTaxId;
    private String paymentMethod;
    private String paymentStatus;

    public String getOrderNo() {
        return orderNo;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getCinema() {
        return cinema;
    }

    public String getMovieDate() {
        return movieDate;
    }

    public String getMovieTime() {
        return movieTime;
    }

    public List<String> getSeats() {
        return seats;
    }

    public Integer getTicketCount() {
        return ticketCount;
    }

    public Integer getTicketPrice() {
        return ticketPrice;
    }

    public Integer getServiceFee() {
        return serviceFee;
    }

    public Integer getTotalPrice() {
        return totalPrice;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public String getBuyerPhone() {
        return buyerPhone;
    }

    public String getBuyerEmail() {
        return buyerEmail;
    }

    public String getInvoiceType() {
        return invoiceType;
    }

    public String getInvoiceCarrier() {
        return invoiceCarrier;
    }

    public String getMobileBarcode() {
        return mobileBarcode;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getCompanyTaxId() {
        return companyTaxId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public void setCinema(String cinema) {
        this.cinema = cinema;
    }

    public void setMovieDate(String movieDate) {
        this.movieDate = movieDate;
    }

    public void setMovieTime(String movieTime) {
        this.movieTime = movieTime;
    }

    public void setSeats(List<String> seats) {
        this.seats = seats;
    }

    public void setTicketCount(Integer ticketCount) {
        this.ticketCount = ticketCount;
    }

    public void setTicketPrice(Integer ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public void setServiceFee(Integer serviceFee) {
        this.serviceFee = serviceFee;
    }

    public void setTotalPrice(Integer totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public void setBuyerPhone(String buyerPhone) {
        this.buyerPhone = buyerPhone;
    }

    public void setBuyerEmail(String buyerEmail) {
        this.buyerEmail = buyerEmail;
    }

    public void setInvoiceType(String invoiceType) {
        this.invoiceType = invoiceType;
    }

    public void setInvoiceCarrier(String invoiceCarrier) {
        this.invoiceCarrier = invoiceCarrier;
    }

    public void setMobileBarcode(String mobileBarcode) {
        this.mobileBarcode = mobileBarcode;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setCompanyTaxId(String companyTaxId) {
        this.companyTaxId = companyTaxId;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

}