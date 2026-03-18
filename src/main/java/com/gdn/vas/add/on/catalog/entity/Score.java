package com.gdn.vas.add.on.catalog.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
public class Score {
  private Integer scoreId;
  private Integer userId;
  private Long score;
  private Date time;
}
