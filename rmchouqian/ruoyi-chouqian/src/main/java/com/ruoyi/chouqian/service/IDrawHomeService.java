package com.ruoyi.chouqian.service;

import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

/**
 * 抽签Service接口
 *
 * @author rena
 * @date 2025-07-17
 */
public interface IDrawHomeService {
    public void save(List<Map<String, Object>> result);
    List<Map<String, Object>> draw(String pId,Long cid, Integer count);
    Map<String, Object> supplement(List<Map<String, Object>> resu,Long uId);
}