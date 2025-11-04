package kopo.poly.service;

import kopo.poly.dto.MailInfoDTO;

import java.util.List;

public interface INoticeService {
    //게시판 리스트
    List<MailInfoDTO> getNoticeList() throws Exception;


    //게시판 상세보기
    MailInfoDTO getNoticeInfo(MailInfoDTO pDTO) throws Exception;

}
