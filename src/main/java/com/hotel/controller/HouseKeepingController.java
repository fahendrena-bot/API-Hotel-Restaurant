package com.hotel.controller;

import com.hotel.service.HouseKeepingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/housekeeping")
public class HouseKeepingController {

    @Autowired
    private HouseKeepingService houseKeepingService;

    @PostMapping("/clean/{roomId}")
    public String cleanRoom(@PathVariable Long roomId) {

        return houseKeepingService.cleanRoom(roomId);
    }
}
