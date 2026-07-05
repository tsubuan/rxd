package com.tsubuan.rxd.model;

import java.io.Serial;
import java.io.Serializable;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "profiles")
public class Profile implements Serializable {
  @Serial
  private static final long serialVersionUID = 1L;

  @Id
  private String id;

  @JdbcTypeCode(SqlTypes.JSON)
  private String json;
}
