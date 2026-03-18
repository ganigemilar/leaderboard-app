package com.gdn.vas.add.on.catalog.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class Leaderboard {
  private Integer userId;
  private Long totalScore;
}
