-- 创建数据库
CREATE DATABASE IF NOT EXISTS ai_diary CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE ai_diary;

-- 创建任务表
CREATE TABLE IF NOT EXISTS task (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    due_date DATETIME,
    status VARCHAR(20) NOT NULL DEFAULT 'pending',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 创建心情记录表
CREATE TABLE IF NOT EXISTS mood (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    content TEXT NOT NULL,
    emotion_tag VARCHAR(50),
    suggestion TEXT,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 创建思路感悟表
CREATE TABLE IF NOT EXISTS thought (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 插入测试数据
INSERT INTO task (title, description, due_date, status) VALUES
('完成项目文档', '编写项目技术文档和用户手册', '2026-03-01 18:00:00', 'pending'),
('健身房锻炼', '每周三次，每次1小时', '2026-02-28 19:00:00', 'in_progress'),
('学习Spring AI', '阅读官方文档和示例代码', '2026-03-05 20:00:00', 'pending');

INSERT INTO mood (content, emotion_tag, suggestion) VALUES
('今天工作很顺利，完成了所有任务，感觉很开心！', '开心', '继续保持良好的工作状态，适当放松自己。'),
('最近压力有点大，项目 deadline临近，感到焦虑。', '焦虑', '建议适当运动，放松心情，制定合理的工作计划。'),
('今天天气很好，出去散步感觉心情舒畅。', '平静', '保持这种积极的心态，多亲近自然。');

INSERT INTO thought (title, content) VALUES
('关于AI的思考', '人工智能正在改变我们的生活和工作方式，我们需要学会与AI协作，充分发挥人类的创造力和AI的计算能力。'),
('学习方法', '有效的学习方法包括：制定明确的目标、分解任务、定期复习、实践应用。'),
('工作效率', '提高工作效率的关键是：专注、时间管理、合理规划、适当休息。');