package kopo.poly.mapper;

import kopo.poly.dto.MailDTO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface IMailMapper {
    int insertMailInfo(MailDTO pDTO); // 영향 행 수 반환 (void 금지)
}
