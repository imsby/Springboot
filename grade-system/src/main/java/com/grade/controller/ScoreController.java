package com.grade.controller;

import com.grade.entity.Score;
import com.grade.service.ScoreService;
import com.grade.util.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/score")
@CrossOrigin(origins = "*") // 开发阶段允许所有跨域，生产环境指定前端域名
public class ScoreController {

    @Autowired
    private ScoreService scoreService;

    // 1. 查询所有成绩
    @GetMapping("/all")
    public R<List<Score>> getAllScores() {
        return scoreService.getAllScores();
    }

    // 2. 按班级查询成绩
    @GetMapping("/class")
    public R<List<Score>> getByClass(@RequestParam String className) {
        return scoreService.getByClass(className);
    }

    // 3. 按ID查询单条成绩
    @GetMapping("/{id}")
    public R<Score> getById(@PathVariable Integer id) {
        return scoreService.getById(id);
    }

    // 4. 新增成绩（POST请求）
    @PostMapping("/add")
    public R<Integer> addScore(@RequestBody Score score) {
        return scoreService.addScore(score);
    }

    // 5. 更新成绩（PUT请求，符合RESTful规范）
    @PutMapping("/update")
    public R<Integer> updateScore(@RequestBody Score score) {
        return scoreService.updateScore(score);
    }

    // 6. 删除成绩（DELETE请求，符合RESTful规范）
    @DeleteMapping("/{id}")
    public R<Integer> deleteScore(@PathVariable Integer id) {
        return scoreService.deleteScore(id);
    }
}