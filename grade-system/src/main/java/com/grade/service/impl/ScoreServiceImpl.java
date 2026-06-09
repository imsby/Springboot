package com.grade.service.impl;

import com.grade.entity.Score;
import com.grade.mapper.ScoreMapper;
import com.grade.service.ScoreService;
import com.grade.util.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ScoreServiceImpl implements ScoreService {

    @Autowired
    private ScoreMapper scoreMapper;

    // 查询所有
    @Override
    public R<List<Score>> getAllScores() {
        List<Score> list = scoreMapper.findAll();
        return R.ok(list);
    }

    // 按班级查询
    @Override
    public R<List<Score>> getByClass(String className) {
        if (className == null || className.trim().isEmpty()) {
            return R.fail("班级名称不能为空");
        }
        List<Score> list = scoreMapper.findByClass(className);
        return list.isEmpty() ? R.fail("该班级暂无成绩数据") : R.ok(list);
    }

    // 按ID查询
    @Override
    public R<Score> getById(Integer id) {
        if (id == null || id <= 0) {
            return R.fail("ID格式错误");
        }
        Score score = scoreMapper.findById(id);
        return score == null ? R.fail("未找到该成绩数据") : R.ok(score);
    }

    // 新增
    @Override
    public R<Integer> addScore(Score score) {
        // 数据校验
        if (score == null || score.getStudentId() == null || score.getCourse() == null) {
            return R.fail("学号和课程名称不能为空");
        }
        int count = scoreMapper.insert(score);
        return count > 0 ? R.ok(score.getId()) : R.fail("添加失败"); // 返回新增数据的ID
    }

    // 更新
    @Override
    public R<Integer> updateScore(Score score) {
        // 数据校验
        if (score == null || score.getId() == null || score.getId() <= 0) {
            return R.fail("ID格式错误");
        }
        // 先校验数据是否存在
        if (scoreMapper.findById(score.getId()) == null) {
            return R.fail("待更新的成绩数据不存在");
        }
        int count = scoreMapper.update(score);
        return count > 0 ? R.ok(count) : R.fail("修改失败");
    }

    // 删除
    @Override
    public R<Integer> deleteScore(Integer id) {
        // 数据校验
        if (id == null || id <= 0) {
            return R.fail("ID格式错误");
        }
        // 先校验数据是否存在
        if (scoreMapper.findById(id) == null) {
            return R.fail("待删除的成绩数据不存在");
        }
        int count = scoreMapper.delete(id);
        return count > 0 ? R.ok(count) : R.fail("删除失败");
    }
}