package kopo.poly.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MailInfoDTO {
    private String toMail;
    private String title;
    private String contents;
    private String mailId;
}
