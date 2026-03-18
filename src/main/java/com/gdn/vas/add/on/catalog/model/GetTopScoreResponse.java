package com.gdn.vas.add.on.catalog.model;

import com.gdn.vas.add.on.catalog.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class GetTopScoreResponse {
  private User user;
  private Long totalScore;
}
