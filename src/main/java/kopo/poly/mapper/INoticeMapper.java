package kopo.poly.mapper;

import kopo.poly.dto.MailInfoDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface INoticeMapper {

    //게시판 리스트
    List<MailInfoDTO> getNoticeList() throws Exception;


    //게시판 상세보기
    MailInfoDTO getNoticeInfo(MailInfoDTO pDTO) throws Exception;


}