package com.gdn.vas.add.on.catalog;

import com.gdn.vas.add.on.catalog.entity.User;
import com.gdn.vas.add.on.catalog.service.LeaderboardService;

public class Main {
  public static void main(String[] args) {
    LeaderboardService leaderboardService = new LeaderboardService();

    User userA = User.builder()
        .name("A")
        .build();
    User userB = User.builder()
        .name("B")
        .build();
    leaderboardService.createScore(userA, 1000L);
    leaderboardService.createScore(userA, 2300L);
    leaderboardService.createScore(userB, 2000L);
    leaderboardService.createScore(userB, 4000L);
    var topScore = leaderboardService.getTopScoreResponses();
    System.out.println(topScore);
  }
}