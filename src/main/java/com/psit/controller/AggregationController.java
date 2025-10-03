package com.psit.controller;

import com.psit.data.User;
import com.psit.data.AggregationService;
import com.psit.data.UserSummary;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

@RestController
public class AggregationController {

    @GetMapping("/users")
    public List<User> getAllUsers() {
        AggregationService user = new AggregationService();
        return user.getSampleUsers();
    }

    @GetMapping("/aggregatedUsers")
    public List<UserSummary> getAggregatedAllUsers() {
        AggregationService user = new AggregationService();
        return user.getAggreUsersUsers();
    }
}
