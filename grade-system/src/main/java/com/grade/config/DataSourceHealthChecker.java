package com.grade.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;

@Component
@Slf4j
public class DataSourceHealthChecker implements ApplicationRunner {

    private final DataSource dataSource;

    public DataSourceHealthChecker(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(ApplicationArguments args) {
        try (Connection conn = dataSource.getConnection()) {
            log.info("数据库连接成功：{}", conn.getMetaData().getURL());
        } catch (Exception e) {
            log.error("========================================");
            log.error("数据库连接失败：{}", e.getMessage());
            log.error("请到腾讯云控制台 -> 数据库 -> 安全组/白名单");
            log.error("添加你当前的公网 IP 地址后再重启后端");
            log.error("并核对 application.yml 中的 username 和 password");
            log.error("========================================");
        }
    }
}
