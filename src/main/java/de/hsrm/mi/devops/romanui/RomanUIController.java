package de.hsrm.mi.devops.romanui;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.ui.Model;

@Controller
public class RomanUIController {

    @Value("${CALC_SERVICE_URL:http://localhost:8083}")
    private String calcServiceUrl;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam String query, Model model) {
        RestTemplate restTemplate = new RestTemplate();
        try {
            // Adjust the endpoint path based on your calcservice implementation
            String result = restTemplate.getForObject(calcServiceUrl + "/calc?expression=" + query, String.class);
            model.addAttribute("result", result);
        } catch (Exception e) {
            model.addAttribute("result", "Fehler");
        }
        return "index";
    }
}