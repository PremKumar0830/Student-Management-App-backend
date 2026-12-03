package org.example.studentmanagementandacademicrecordsystemapi.mapper;

import org.example.studentmanagementandacademicrecordsystemapi.dto.AdminUpdateDto;
import org.example.studentmanagementandacademicrecordsystemapi.dto.NewAdminDto;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Admin;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class MapToAdminUpdate {


    public Admin mapToAdminUpdate(AdminUpdateDto adminUpdateDto, Long id) {

        Admin admin1 = new Admin();
        admin1.setPassword(adminUpdateDto.getPassword());
        admin1.setPhoneNo(adminUpdateDto.getPhoneNo());
        admin1.setUpdatedAt(LocalDateTime.now());
        admin1.setIsActive(true);


        return admin1;
    }
}
