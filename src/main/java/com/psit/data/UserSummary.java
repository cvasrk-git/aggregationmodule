package com.psit.data;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data                   // generates getters, setters, toString, equals, hashCode
@NoArgsConstructor     // no-args constructor
@AllArgsConstructor
public class UserSummary {
    private Long id;
    private String name;
    private String email;
    private Date doj;
    private Double totalSalary;
    private Double totalCommission;

    @Override
    public String toString() {
        return "UserSummary{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", doj=" + doj +
                ", totalSalary=" + totalSalary +
                ", totalCommission=" + totalCommission +
                '}';
    }
}