package com.liuscoding.commonutils;

import tools.jackson.databind.ObjectMapper;
import com.liuscoding.commonutils.vo.ResultVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 *
 */
@Slf4j
public class ResponseUtil {

    public static void out(HttpServletResponse response, ResultVo r) {
        ObjectMapper mapper = new ObjectMapper();
        response.setStatus(HttpStatus.OK.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        try {
            mapper.writeValue(response.getWriter(), r);
        } catch (IOException e) {
            log.error("响应写出失败", e);
        }
    }
}
