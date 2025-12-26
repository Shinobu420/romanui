package de.hsrm.mi.devops.romanui;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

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
            String url = calcServiceUrl + "/listsum?list=" + query;
            String result = restTemplate.getForObject(url, String.class);
            model.addAttribute("result", result);
        } catch (org.springframework.web.client.ResourceAccessException e) {
            model.addAttribute("result", "Connection Error: " + e.getMessage());
        } catch (org.springframework.web.client.HttpClientErrorException e) {
            model.addAttribute("result", "Service Error: " + e.getStatusCode());
        } catch (Exception e) {
            model.addAttribute("result", "Unexpected Error: " + e.getClass().getSimpleName());
        }
        return "index";
    }
}