package de.hsrm.mi.devops.romanui.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import de.hsrm.mi.devops.romanui.clients.CalcClient;
import io.micrometer.core.annotation.Timed;

@Controller
@Timed("romanui.api")
public class RomanUIController {
    private final CalcClient calcClient;

    public RomanUIController(CalcClient calcClient) {
        this.calcClient = calcClient;
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam String query, Model model) {
        try {
            String result = calcClient.listSum(query);
            model.addAttribute("result", result);
        } catch (Exception e) {
            model.addAttribute("result", "Error: " + e.getMessage());
        }
        return "index";
    }
}