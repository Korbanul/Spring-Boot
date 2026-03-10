package com.StudentManagement.StudentManagement.Entity;

import com.StudentManagement.StudentManagement.Entity.Type.RoleType;
import com.StudentManagement.StudentManagement.Security.RolePermissionMapping;
import jakarta.persistence.*;
import lombok.*;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Users implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private Long id;

//    @JoinColumn(unique = true)
    @Column(unique = true)
    private String username;

    private String email;

    private String password;

    //Adding Roles
    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    Set<RoleType> Roles=new HashSet<>();

    //Returning the Roles of a user by this Function.
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return Roles.stream()
//                .map(role-> new SimpleGrantedAuthority("ROLE_"+role.name()))
//                .collect(Collectors.toSet());
        Set<SimpleGrantedAuthority>authorities= new HashSet<>();
        Roles.forEach(
                role -> {
                   Set< SimpleGrantedAuthority> permissions= RolePermissionMapping.getAuthoritiesForRole(role);
                   //Getting all the permissions of A Role by calling RolePermissionMapping.getAuthoritiesForRole(role)
                   authorities.addAll(permissions);//Adding all the Permission and Role of a User when he Added to the Database
                   authorities.add(new SimpleGrantedAuthority("ROLE_"+role.name()));
                }
        );
        return authorities;
    }

}
