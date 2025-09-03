package tz.org.tirdo.zulfa1.Util;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class DataResponse <T>{
    private T data;
    private String message;
    private Integer code;
    private String status;

}