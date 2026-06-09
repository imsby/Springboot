package com.grade.service;  // 加上这句，解决“缺少 package 语句”的报错

import com.grade.entity.Score;
import com.grade.util.R;
import java.util.List;

public interface ScoreService {
    R<List<Score>> getAllScores();
    R<List<Score>> getByClass(String className);
    R<Score> getById(Integer id); // 按ID查询

    // 新增 CRUD 方法
    R<Integer> addScore(Score score);
    R<Integer> updateScore(Score score);
    R<Integer> deleteScore(Integer id);
}