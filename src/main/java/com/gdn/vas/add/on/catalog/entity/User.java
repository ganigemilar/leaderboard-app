package com.gdn.vas.add.on.catalog.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class User {
  private Integer id;
  private String name;
}
