package com.sovannara.user.entities;

import com.sovannara.common.entity.BaseEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "tbl_users")
public class UserEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

}
