package com.gdn.vas.add.on.catalog.service;

import com.gdn.vas.add.on.catalog.entity.Leaderboard;
import com.gdn.vas.add.on.catalog.entity.Score;
import com.gdn.vas.add.on.catalog.entity.User;
import com.gdn.vas.add.on.catalog.model.GetTopScoreResponse;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class LeaderboardService {
  private static final List<User> usersDb = new ArrayList<>();
  private static final List<Score> scoresDb = new ArrayList<>();
  private static final List<Leaderboard> leaderBoardsDb = new ArrayList<>();
//  private static final List<WeeklyLeaderboard> weeklyLeaderboardsDb = new ArrayList<>();
//  private static final List<MonthlyLeaderboard> monthlyLeaderboardsDb = new ArrayList<>();

  private static final AtomicInteger userGeneratorId = new AtomicInteger(1);
  private static final AtomicInteger scoreGeneratorId = new AtomicInteger(1);

  public Score createScore(User user, Long score) {
    saveUser(user);
    scoresDb.add(Score.builder()
        .scoreId(scoreGeneratorId.getAndIncrement())
        .userId(user.getId())
        .score(score)
        .build()); //save score to db
//    calculateLeaderboards();
    return scoresDb.stream().findFirst().get();
  }

  private void calculateLeaderboards() {
    Map<Integer, Long> scoreByUserId = new HashMap<>();
    for (Score score : scoresDb) {
      if (scoreByUserId.containsKey(score.getUserId())) {
        scoreByUserId.replace(score.getUserId(), Math.max(score.getScore(), scoreByUserId.get(
            score.getUserId())));
      } else {
        scoreByUserId.put(score.getUserId(), score.getScore());
      }
    }

    for (Map.Entry<Integer, Long> scoreEntry : scoreByUserId.entrySet()) {
      leaderBoardsDb.add(Leaderboard.builder()
          .userId(scoreEntry.getKey())
          .totalScore(scoreEntry.getValue())
          .build());
    }

    leaderBoardsDb.sort(Comparator.comparing(Leaderboard::getTotalScore,
        Comparator.reverseOrder()));
  }

  public List<GetTopScoreResponse> getTopScoreResponses() {
    calculateLeaderboards();

    return leaderBoardsDb.stream()
        .map(v -> GetTopScoreResponse.builder()
            .user(findUserById(v.getUserId()))
            .totalScore(v.getTotalScore())
            .build())
        .toList();
  }

  private User saveUser(User user) {
    User existingUser = usersDb.stream().filter(v -> v.getId().equals(user.getId()))
        .findFirst().orElse(null);
    if (Objects.isNull(existingUser)) {
      user.setId(userGeneratorId.getAndIncrement());
      usersDb.add(user);
      return user;
    }
    return existingUser;
  }

  private User findUserById(Integer id) {
    return usersDb.stream().filter(v -> v.getId().equals(id))
        .findFirst().get();
  }

//  private void resetLeaderboard()
}
