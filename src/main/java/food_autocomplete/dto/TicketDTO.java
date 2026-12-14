package food_autocomplete.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TicketDTO {

    @NotBlank(message = "票種名稱不得為空")
    private String name;

    @NotNull(message = "購買數量不得為空")
    @Min(value = 1, message = "購買數量至少為一")
    private Integer count;

    public String getName() {
        return name;
    }

    public Integer getCount() {
        return count;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

}
