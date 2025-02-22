package com.curso.springboot.blog_app.model;

import com.curso.springboot.blog_app.model.ids.RoleUserId;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.FetchMode;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class RoleUserEntity {
    @EmbeddedId
    private RoleUserId roleUserId;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = "user_id",  nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("roleId")
    @JoinColumn(name = "role_id",  nullable = false)
    private Role role;

}
