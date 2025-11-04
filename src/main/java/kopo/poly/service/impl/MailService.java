package kopo.poly.service.impl;

import jakarta.mail.internet.MimeMessage;
import kopo.poly.dto.MailDTO;
import kopo.poly.mapper.IMailMapper;          // 🔸추가
import kopo.poly.service.IMailService;
import kopo.poly.util.CmmUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Slf4j
@RequiredArgsConstructor
@Service
public class MailService implements IMailService {

    private final JavaMailSender mailSender;
    private final IMailMapper mailMapper;     // 🔸추가

    @Value("${spring.mail.username}")
    private String fromMail;

    @Override
    public int doSendMail(MailDTO pDTO) {
        log.info("{}.doSendMail Start!", this.getClass().getName());

        if (pDTO == null) pDTO = new MailDTO();

        String toMail   = CmmUtil.nvl(pDTO.getToMail());
        String title    = CmmUtil.nvl(pDTO.getTitle());
        String contents = CmmUtil.nvl(pDTO.getContents());

        log.info("toMail : {} / title : {} / contents : {}", toMail, title, contents);

        int res = 1;
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");
            helper.setTo(toMail);
            helper.setFrom(fromMail);
            helper.setSubject(title);
            helper.setText(contents, false); // HTML이면 true 로 바꿔
            mailSender.send(message);
            log.info("[MAIL] send OK -> {}", toMail);
        } catch (Exception e) {
            res = 0;
            log.warn("[ERROR] doSendMail : {}", e.getMessage(), e);
        }

        // 🔸메일 발송 성공/실패와 상관없이 DB 저장 (요청 스펙: 3칼럼)
        try {
            int rows = mailMapper.insertMailInfo(pDTO);
            log.info("[MAIL_INFO] saved rows={}", rows);
        } catch (Exception e) {
            log.error("[MAIL_INFO] save FAIL: {}", e.getMessage(), e);
        }

        log.info("{}.doSendMail end!", this.getClass().getName());
        return res; // 1=발송성공, 0=실패 (DB 저장은 별도 시도)
    }
}
