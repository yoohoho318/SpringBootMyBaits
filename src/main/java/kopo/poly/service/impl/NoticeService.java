package kopo.poly.service.impl;


import kopo.poly.dto.MailInfoDTO;
import kopo.poly.mapper.INoticeMapper;
import kopo.poly.service.INoticeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class NoticeService implements INoticeService {

    private final INoticeMapper noticeMapper;

    @Override
    public List<MailInfoDTO> getNoticeList() throws Exception {
        log.info("{}.getNoticeList Start!", this.getClass().getName());
        return noticeMapper.getNoticeList();
    }

    @Override
    public MailInfoDTO getNoticeInfo(MailInfoDTO pDTO) throws Exception {
        log.info("{}.getNoticeInfo Start!", this.getClass().getName());
        return noticeMapper.getNoticeInfo(pDTO);
    }
}
