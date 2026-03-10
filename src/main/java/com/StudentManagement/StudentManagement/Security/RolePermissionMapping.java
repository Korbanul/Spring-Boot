package com.StudentManagement.StudentManagement.Security;

import com.StudentManagement.StudentManagement.Entity.Type.PermissonTypes;
import com.StudentManagement.StudentManagement.Entity.Type.RoleType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import static com.StudentManagement.StudentManagement.Entity.Type.PermissonTypes.*;
import static com.StudentManagement.StudentManagement.Entity.Type.RoleType.*;

public class RolePermissionMapping {
    private static final Map<RoleType, Set< PermissonTypes>> rolePermissionMapping=Map.of(
                    PATIENT,Set.of(PATIENT_WRITE,PATIENT_READ,APPOINTMENT_WRITE),
                    DOCTOR,Set.of(APPOINTMENT_READ,APPOINTMENT_WRITE,APPOINTMENT_DELETE,PATIENT_READ,REPORT_VIEW),
                    ADMIN,Set.of(PATIENT_WRITE,APPOINTMENT_WRITE,APPOINTMENT_READ,APPOINTMENT_DELETE,PATIENT_READ,REPORT_VIEW,USER_MANAGE)
            );

    public static Set<SimpleGrantedAuthority> getAuthoritiesForRole(RoleType role) {
        return rolePermissionMapping.get(role).stream()
                .map(permission -> new SimpleGrantedAuthority(permission.getPermission()))
                .collect(Collectors.toSet());
    }
}
