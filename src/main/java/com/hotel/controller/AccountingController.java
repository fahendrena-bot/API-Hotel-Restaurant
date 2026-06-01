package com.hotel.controller;

import com.hotel.service.AccountingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/accounting")
public class AccountingController {

    @Autowired
    private AccountingService accountingService;

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {

        return accountingService.dashboard();
    }
}
