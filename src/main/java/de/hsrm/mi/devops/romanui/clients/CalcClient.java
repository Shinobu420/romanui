package de.hsrm.mi.devops.romanui.clients;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;

public interface CalcClient {
    @GetExchange("/listsum")
    String listSum(@RequestParam("list") String list);
}