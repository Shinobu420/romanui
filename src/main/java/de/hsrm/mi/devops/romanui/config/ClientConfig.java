package de.hsrm.mi.devops.romanui.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.registry.ImportHttpServices;

import de.hsrm.mi.devops.romanui.clients.CalcClient;

@Configuration
@ImportHttpServices(value = CalcClient.class, group = "calcservice")
public class ClientConfig {}