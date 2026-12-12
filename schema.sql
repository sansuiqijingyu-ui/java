-- 校园可持续时尚交换平台 数据库初始化脚本
-- 请先创建数据库：CREATE DATABASE fashion_swap CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE fashion_swap;

-- 表结构由 JPA ddl-auto=update 自动生成，以下为参考建表语句
CREATE TABLE IF NOT EXISTS fashion_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    size VARCHAR(50),
    condition_level VARCHAR(50) NOT NULL,
    description VARCHAR(500),
    contact VARCHAR(100) NOT NULL,
    status VARCHAR(20) DEFAULT '可交换',
    create_time DATETIME,
    update_time DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 示例测试数据
INSERT INTO fashion_item (title, category, size, condition_level, description, contact, status, create_time, update_time) VALUES
('优衣库白色T恤', '上衣', 'M', '九成新', '纯棉基础款，只穿过两次，领口没有变形，适合内搭或单穿。', 'wx123456', '可交换', DATE_SUB(NOW(), INTERVAL 15 MINUTE), DATE_SUB(NOW(), INTERVAL 15 MINUTE)),
('Nike运动鞋', '鞋子', '42', '八成新', '白色空军一号，鞋底轻微磨损，已经清洗过，原鞋盒还在。', 'qq888888', '可交换', DATE_SUB(NOW(), INTERVAL 40 MINUTE), DATE_SUB(NOW(), INTERVAL 40 MINUTE)),
('Zara牛仔外套', '上衣', 'L', '九成新', '经典水洗蓝，春秋外搭刚刚好，纽扣齐全没有脱线。', 'phone13800138000', '可交换', DATE_SUB(NOW(), INTERVAL 2 HOUR), DATE_SUB(NOW(), INTERVAL 2 HOUR)),
('Adidas连帽卫衣', '上衣', 'XL', '八成新', '灰色，校运会穿过几次，没有破洞，帽子抽绳完好。', 'wx_sport_lee', '可交换', DATE_SUB(NOW(), INTERVAL 5 HOUR), DATE_SUB(NOW(), INTERVAL 5 HOUR)),
('Levis 511 牛仔裤', '裤子', '30', '九成新', '深蓝直筒版型，专柜购入，腰围买大了一点所以转出。', 'wx_denim_lin', '可交换', DATE_SUB(NOW(), INTERVAL 9 HOUR), DATE_SUB(NOW(), INTERVAL 9 HOUR)),
('优衣库摇粒绒外套', '上衣', 'M', '全新', '双十一买大了一码，吊牌还没拆，抓绒材质很保暖。', 'qq515188', '可交换', DATE_SUB(NOW(), INTERVAL 1 DAY), DATE_SUB(NOW(), INTERVAL 1 DAY)),
('Converse帆布鞋', '鞋子', '39', '八成新', '黑色高帮，鞋头有轻微开胶，已经用胶水粘好，不影响穿着。', 'wx_converse_mei', '可交换', DATE_SUB(NOW(), INTERVAL 2 DAY), DATE_SUB(NOW(), INTERVAL 2 DAY)),
('学院风百褶裙', '裙子', 'S', '九成新', '藏青色，搭配毛衣很好看，实习后穿得少了。', 'wx_skirt_yu', '可交换', DATE_SUB(NOW(), INTERVAL 3 DAY), DATE_SUB(NOW(), INTERVAL 3 DAY)),
('New Balance 574', '鞋子', '41', '九成新', '灰蓝配色，跑步通勤都合适，鞋垫刚换过新的。', 'qq20240808', '可交换', DATE_SUB(NOW(), INTERVAL 4 DAY), DATE_SUB(NOW(), INTERVAL 4 DAY)),
('手工毛线围巾', '配饰', '均码', '全新', '宿舍手作，米白色羊毛线，柔软不扎脖子。', 'wx_knit_zz', '可交换', DATE_SUB(NOW(), INTERVAL 6 DAY), DATE_SUB(NOW(), INTERVAL 6 DAY)),
('The North Face冲锋衣', '上衣', 'M', '八成新', '黑色三合一，防水层完好，内胆可拆，户外社团用很合适。', 'phone15900001111', '可交换', DATE_SUB(NOW(), INTERVAL 8 DAY), DATE_SUB(NOW(), INTERVAL 8 DAY)),
('阿迪达斯运动短裤', '裤子', 'M', '九成新', '速干面料，两侧口袋带拉链，晨跑用很方便。', 'wx_run_2025', '可交换', DATE_SUB(NOW(), INTERVAL 11 DAY), DATE_SUB(NOW(), INTERVAL 11 DAY)),
('帆布托特包', '配饰', '均码', '九成新', '米色大容量，能装下13寸笔记本，内袋和拉链都完好。', 'qq778899', '可交换', DATE_SUB(NOW(), INTERVAL 14 DAY), DATE_SUB(NOW(), INTERVAL 14 DAY)),
('马丁靴', '鞋子', '40', '八成新', '棕色八孔，皮质有自然褶皱，鞋底防滑。', 'wx_boots_han', '已交换', DATE_SUB(NOW(), INTERVAL 20 DAY), DATE_SUB(NOW(), INTERVAL 20 DAY)),
('优衣库HEATTECH保暖内衣', '上衣', 'M', '全新', '黑色，买重复了没有拆封，冬季宿舍必备。', 'wx_warm_gu', '已交换', DATE_SUB(NOW(), INTERVAL 25 DAY), DATE_SUB(NOW(), INTERVAL 25 DAY)),
('贝雷帽', '配饰', '均码', '全新', '黑色羊毛贝雷帽，拍照用过一次，几乎全新。', 'qq336699', '已下架', DATE_SUB(NOW(), INTERVAL 30 DAY), DATE_SUB(NOW(), INTERVAL 30 DAY)),
('宽松格子衬衫', '上衣', 'L', '七成新及以下', '红黑格纹，袖口有一点起球，适合当外套敞开穿。', 'wx_check_bo', '可交换', DATE_SUB(NOW(), INTERVAL 40 DAY), DATE_SUB(NOW(), INTERVAL 40 DAY)),
('运动双肩包', '其他', '均码', '八成新', '黑色30L，可放球拍和水壶，拉链顺滑，肩带加厚。', 'phone13700002222', '可交换', DATE_SUB(NOW(), INTERVAL 60 DAY), DATE_SUB(NOW(), INTERVAL 60 DAY));
