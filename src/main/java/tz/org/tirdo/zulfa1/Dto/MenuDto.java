package tz.org.tirdo.zulfa1.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MenuDto {
    private String itemName;
    private String description;
    private double price;
    private String category;
    private boolean isAvailable;


}
