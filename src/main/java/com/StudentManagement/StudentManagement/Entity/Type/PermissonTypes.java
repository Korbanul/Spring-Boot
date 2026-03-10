package com.StudentManagement.StudentManagement.Entity.Type;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@RequiredArgsConstructor
public enum PermissonTypes {
    //List of permissions or Operations
    PATIENT_READ("patient:read"),
    PATIENT_WRITE("patient:write"),
    PATIENT_DELETE("patient:delete"),
    APPOINTMENT_READ("appointment:read"),
    APPOINTMENT_WRITE("appointment:write"),
    APPOINTMENT_DELETE("appointment:delete"),
    USER_MANAGE("user:manage"),
    REPORT_VIEW("report:view");
//here resourse or tablename:operation;
    private final String Permission;
}
