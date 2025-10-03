package com.psit.data;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data                   // generates getters, setters, toString, equals, hashCode
@NoArgsConstructor     // no-args constructor
@AllArgsConstructor
public class User {
    private Long id;
    private String name;
    private String email;
    private Date doj;
    private Double salary;
    private Double commission;
}
