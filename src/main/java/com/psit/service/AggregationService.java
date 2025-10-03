package com.psit.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

public class AggregationService {

    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public static List<User> getSampleUsers() {
        List<User> users = new ArrayList<>();

        try {
            users.add(new User(1L, "Sivaramakrishna", "Sivaramakrishna@gmail.com", sdf.parse("2020-01-15"), 75000.0, 5000.0));
            users.add(new User(1L, "Sivaramakrishna", "Sivaramakrishna@gmail.com", sdf.parse("2019-06-20"), 68000.0, 3000.0));
            users.add(new User(2L, "siva", "siva@gmail.com", sdf.parse("2021-03-10"), 82000.0, 4500.0));
            users.add(new User(3L, "Krishna", "krishna@gmail.com", sdf.parse("2018-11-05"), 90000.0, 6000.0));
            users.add(new User(3L, "Krishna", "krishna@gmail.com", sdf.parse("2022-07-01"), 72000.0, 3500.0));
            users.add(new User(1L, "John Doe", "john.doe@example.com", sdf.parse("2020-01-15"), 75000.0, 5000.0));
            users.add(new User(1L, "John Doe", "john.doe@example.com", sdf.parse("2019-06-20"), null, 1000.0));
            users.add(new User(2L, "Jane Smith", "jane.smith@example.com", null, 68000.0, null));
            users.add(new User(2L, "Jane Smith", "jane.smith@example.com", sdf.parse("2018-11-05"), 22000.0, 500.0));
            users.add(new User(null, "Mike", "mike@example.com", sdf.parse("2021-03-15"), 40000.0, 2000.0));
            users.add(new User(3L, null, "anna@example.com", sdf.parse("2017-09-10"), 50000.0, null));
            users.add(new User(4L, "Sam", null, sdf.parse("2016-05-01"), 60000.0, 3000.0));
            users.add(new User(null, null, null, sdf.parse("2016-05-01"), 60000.0, 3000.0));

        } catch (ParseException e) {
            e.printStackTrace();
        }

        return users;
    }

    public List<UserSummary> getAggreUsersUsers(){
        List<User> users = getSampleUsers();

        // Split into two lists: valid for grouping, and "partial keys" that must stay separate
        List<User> withAllKeys = users.stream()
                .filter(u -> u.getId() != null && u.getName() != null && u.getEmail() != null)
                .collect(Collectors.toList());

        List<User> withMissingKeys = users.stream()
                .filter(u -> u.getId() == null || u.getName() == null || u.getEmail() == null)
                .collect(Collectors.toList());

        // Group only those with all keys
        Map<String, UserSummary> grouped = withAllKeys.stream()
                .collect(Collectors.groupingBy(
                        u -> u.getId() + "-" + u.getName() + "-" + u.getEmail(),
                        Collectors.collectingAndThen(Collectors.toList(), list -> {
                            Date minDoj = list.stream()
                                    .map(User::getDoj)
                                    .filter(Objects::nonNull)
                                    .min(Date::compareTo)
                                    .orElse(null);

                            double totalSalary = list.stream()
                                    .map(User::getSalary)
                                    .filter(Objects::nonNull)
                                    .mapToDouble(Double::doubleValue)
                                    .sum();

                            double totalCommission = list.stream()
                                    .map(User::getCommission)
                                    .filter(Objects::nonNull)
                                    .mapToDouble(Double::doubleValue)
                                    .sum();

                            User first = list.get(0);

                            return new UserSummary(
                                    first.getId(),
                                    first.getName(),
                                    first.getEmail(),
                                    minDoj,
                                    totalSalary,
                                    totalCommission
                            );
                        }))
                );

        // Convert map to list
        List<UserSummary> result = new ArrayList<>(grouped.values());

        // Add "missing keys" users as-is (treated separately)
        for (User u : withMissingKeys) {
            result.add(new UserSummary(
                    u.getId(),
                    u.getName(),
                    u.getEmail(),
                    u.getDoj(),
                    Optional.ofNullable(u.getSalary()).orElse(0.0),
                    Optional.ofNullable(u.getCommission()).orElse(0.0)
            ));
        }

        // Print results
        result.forEach(System.out::println);
return result;
    }
}
