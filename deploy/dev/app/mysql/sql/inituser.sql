-- # 1、初始化数据库：创建nacos外置数据库frameworkjava_nacos_dev和脚⼿架业务数据库
-- frameworkjava_dev
-- # 2、创建⽤⼾，⽤⼾名：huangyi 密码：123456
-- # 3、授予huangyi⽤⼾特定权限
CREATE database if NOT EXISTS `frameworkjava_nacos_dev` default character set
utf8mb4 collate utf8mb4_general_ci;
CREATE database if NOT EXISTS `frameworkjava_dev` default character set
utf8mb4 collate utf8mb4_general_ci;
CREATE USER 'bitedev'@'%' IDENTIFIED BY 'bite@123';
GRANT replication slave, replication client on *.* to 'bitedev'@'%';
GRANT ALL PRIVILEGES ON frameworkjava_nacos_dev.* TO 'bitedev'@'%';
GRANT ALL PRIVILEGES ON frameworkjava_dev.* TO 'bitedev'@'%';
FLUSH PRIVILEGES;
