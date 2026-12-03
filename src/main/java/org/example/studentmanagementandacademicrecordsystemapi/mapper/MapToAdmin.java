package org.example.studentmanagementandacademicrecordsystemapi.mapper;

import org.example.studentmanagementandacademicrecordsystemapi.dto.NewAdminDto;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Admin;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.Year;


@Component
public class MapToAdmin {


    public Admin mapToAdmin(NewAdminDto newAdminDto) {

        Admin admin1 = new Admin();

        admin1.setEmail(newAdminDto.getEmail());
        admin1.setName(newAdminDto.getName());
        admin1.setPhoneNo(newAdminDto.getPhoneNo());
        admin1.setPassword(newAdminDto.getPassword());
        admin1.setCreatedAt(LocalDateTime.now());
        admin1.setIsActive(true);


        return admin1;
    }
}