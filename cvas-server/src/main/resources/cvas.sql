USE cvas;

DROP TABLE IF EXISTS app01_case1guanlian;
CREATE TABLE app01_case1guanlian (
    id            bigint(20) AUTO_INCREMENT PRIMARY KEY,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    local_ip      varchar(64)   NULL,
    internet_ip   varchar(64)   NULL,
    server        varchar(8)    NULL,
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    src_city      varchar(32)   NULL COMMENT ' 源城市，例：北京',
    src_port      int           NULL COMMENT '源端口，例：80',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    dst_port      int           NULL COMMENT '目的端口，例：80',
    http_host     varchar(255)  NULL COMMENT 'http域名，例：baidu.com',
    http_method   varchar(32)   NULL COMMENT 'http动作，例：GET',
    http_uri      varchar(5120) NULL COMMENT 'http访问的资源，例：m=76acd8e6752ffd2a9ec1ebcaf9d2f1f2&f=1',
    ftp_user      varchar(32)   NULL COMMENT 'ftp用户名，例：user',
    ftp_password  varchar(32)   NULL COMMENT 'FTP密码，例：123456',
    ftp_action    varchar(255)  NULL COMMENT 'FTP动作，例：STOR',
    ftp_content   varchar(255)  NULL COMMENT 'FTP具体内容，例：172.16.101.2/test/1.cvs',
    smtp_from     varchar(255)  NULL COMMENT 'smtp发件人，例：123@163.com',
    smtp_to       varchar(255)  NULL COMMENT 'smtp收件人，例：123@163.com',
    smtp_subject  varchar(5120) NULL COMMENT 'smtp主题，例：会议提醒',
    proto         varchar(16)   NULL COMMENT 'dns使用的协议，例：tcp',
    query         varchar(1024) NULL COMMENT 'dns查询内容，例：baidu.com',
    answers       varchar(2048) NULL COMMENT 'dns应答内容，例：["116.62.101.24","112.124.20.98","116.62.45.157","101.37.116.112"]',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT '源IP经度',
    city          varchar(32)   NULL,
    country       varchar(32)   NULL,
    region        varchar(64)   NULL,
    threat        varchar(64)   NULL COMMENT '威胁内容',
    threat_level  int           NULL COMMENT '威胁等级 1：高  2：中 3：低 ',
    threat_type   varchar(32)   NULL COMMENT '威胁类型',
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID'
) COLLATE = utf8mb4_unicode_ci
  ROW_FORMAT = COMPACT;

CREATE TABLE app01_dnsinfo (
    id            bigint AUTO_INCREMENT,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_port      int           NOT NULL COMMENT '源端口，例：80',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    dst_port      int           NOT NULL COMMENT '目的端口，例：80',
    proto         varchar(16)   NULL COMMENT 'dns使用的协议，例：tcp',
    query         varchar(1024) NULL COMMENT 'dns查询内容，例：baidu.com',
    answers       varchar(2048) NULL COMMENT 'dns应答内容',
    src_city      varchar(32)   NULL COMMENT '源城市，例：北京',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT '源IP经度',
    threat        varchar(64)   NULL COMMENT '威胁内容',
    threat_level  int           NULL COMMENT '威胁等级',
    threat_type   varchar(32)   NULL COMMENT '威胁类型',
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID',
    PRIMARY KEY (id, sniff_time),
    INDEX sniff_time (sniff_time),
    INDEX device_id (device_id),
    INDEX dst_city (dst_city),
    INDEX dst_country (dst_country),
    INDEX dst_ip (dst_ip),
    INDEX dst_latitude (dst_latitude),
    INDEX dst_longitude (dst_longitude),
    INDEX dst_region (dst_region),
    INDEX src_country (src_country),
    INDEX src_ip (src_ip),
    INDEX src_latitude (src_latitude),
    INDEX src_longitude (src_longitude),
    INDEX src_region (src_region)
) ROW_FORMAT = COMPACT
  COLLATE = utf8mb4_unicode_ci PARTITION BY RANGE ( HOUR(sniff_time)) (
    PARTITION p0 VALUES LESS THAN (1),
    PARTITION p1 VALUES LESS THAN (2),
    PARTITION p2 VALUES LESS THAN (3),
    PARTITION p3 VALUES LESS THAN (4),
    PARTITION p4 VALUES LESS THAN (5),
    PARTITION p5 VALUES LESS THAN (6),
    PARTITION p6 VALUES LESS THAN (7),
    PARTITION p7 VALUES LESS THAN (8),
    PARTITION p8 VALUES LESS THAN (9),
    PARTITION p9 VALUES LESS THAN (10),
    PARTITION p10 VALUES LESS THAN (11),
    PARTITION p11 VALUES LESS THAN (12),
    PARTITION p12 VALUES LESS THAN (13),
    PARTITION p13 VALUES LESS THAN (14),
    PARTITION p14 VALUES LESS THAN (15),
    PARTITION p15 VALUES LESS THAN (16),
    PARTITION p16 VALUES LESS THAN (17),
    PARTITION p17 VALUES LESS THAN (18),
    PARTITION p18 VALUES LESS THAN (19),
    PARTITION p19 VALUES LESS THAN (20),
    PARTITION p20 VALUES LESS THAN (21),
    PARTITION p21 VALUES LESS THAN (22),
    PARTITION p22 VALUES LESS THAN (23),
    PARTITION p23 VALUES LESS THAN (24)
    );

CREATE TABLE app01_dnsinfokuajing (
    id            int AUTO_INCREMENT PRIMARY KEY,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    src_city      varchar(32)   NULL COMMENT '源城市，例：北京',
    src_port      int           NOT NULL COMMENT '源端口，例：80',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    dst_port      int           NOT NULL COMMENT '目的端口，例：80',
    proto         varchar(16)   NULL COMMENT 'dns使用的协议，例：tcp',
    query         varchar(1024) NULL COMMENT 'dns查询内容，例：baidu.com',
    answers       varchar(2048) NULL COMMENT 'dns应答内容',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT '源IP经度',
    threat        varchar(64)   NULL COMMENT '威胁内容',
    threat_level  int           NULL COMMENT '威胁等级',
    threat_type   varchar(32)   NULL COMMENT '威胁类型',
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID',
    INDEX sniff_time (sniff_time)
) COLLATE = utf8mb4_unicode_ci
  ROW_FORMAT = COMPACT;

CREATE TABLE app01_dnsinfonot (
    id            bigint AUTO_INCREMENT PRIMARY KEY,
    sniff_time    datetime                        NOT NULL COMMENT '抓包时间',
    warning_type  varchar(16)                     NULL COMMENT '告警类型',
    src_ip        varchar(64)                     NOT NULL COMMENT '源IP',
    src_country   varchar(32)                     NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)                     NULL COMMENT '源洲省，例：德克萨斯',
    src_city      varchar(32)                     NULL COMMENT '源城市，例：北京',
    src_port      int                             NOT NULL COMMENT '源端口，例：80',
    dst_ip        varchar(64)                     NOT NULL COMMENT '目的IP',
    dst_country   varchar(32)                     NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64) COLLATE utf8mb4_bin NULL COMMENT '目的洲省，例：德克萨斯',
    dst_city      varchar(32)                     NULL COMMENT '目的城市，例：北京',
    dst_port      int                             NOT NULL COMMENT '目的端口，例：80 目的端口，例：80',
    proto         varchar(16)                     NULL COMMENT 'dns使用的协议，例：tcp',
    duration      double                          NULL COMMENT '持续时间',
    src_pkts      int                             NULL COMMENT '源IP发送数据包数量',
    src_bytes     int                             NULL COMMENT '源IP发送数据包字节大小',
    dst_pkts      int                             NULL COMMENT '目的IP发送数据数量',
    dst_bytes     int                             NULL COMMENT '目的IP发送数据包字节大小',
    dst_latitude  double                          NULL COMMENT '目的IP维度',
    dst_longitude double                          NULL COMMENT '目的IP经度',
    src_latitude  double                          NULL COMMENT '源IP维度',
    src_longitude double                          NULL COMMENT '源IP经度',
    threat        varchar(64)                     NULL COMMENT '威胁内容',
    threat_level  int                             NULL COMMENT '威胁等级',
    threat_type   varchar(32)                     NULL COMMENT '威胁类型',
    device_id     int DEFAULT 0                   NOT NULL COMMENT '设备ID',
    INDEX `all` (src_ip, src_country, src_region,
                 src_city, dst_ip, dst_country,
                 dst_region, dst_city, dst_latitude,
                 dst_longitude, src_latitude, src_longitude),
    INDEX sniff_time (sniff_time)
) COLLATE = utf8mb4_unicode_ci
  ROW_FORMAT = COMPACT;


CREATE TABLE app01_ftpinfo (
    id            int AUTO_INCREMENT,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_port      int           NOT NULL COMMENT '源端口，例：80',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_port      int           NOT NULL COMMENT '目的端口，例：80',
    ftp_user      varchar(32)   NULL COMMENT 'ftp用户名，例：user',
    ftp_password  varchar(32)   NULL COMMENT 'FTP密码，例：123456',
    ftp_action    varchar(255)  NULL COMMENT 'FTP动作，例：STOR',
    ftp_content   varchar(255)  NULL COMMENT 'FTP具体内容，例：172.16.101.2/test/1.cvs',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    src_city      varchar(32)   NULL COMMENT '源城市，例：北京',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT '源IP经度',
    threat        varchar(64)   NULL COMMENT '威胁内容',
    threat_level  int           NULL COMMENT '威胁等级',
    threat_type   varchar(32)   NULL COMMENT '威胁类型',
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID',
    PRIMARY KEY (id, sniff_time),
    INDEX sniff_time (sniff_time),
    INDEX device_id (device_id),
    INDEX dst_city (dst_city),
    INDEX dst_country (dst_country),
    INDEX dst_ip (dst_ip),
    INDEX dst_latitude (dst_latitude),
    INDEX dst_longitude (dst_longitude),
    INDEX dst_region (dst_region),
    INDEX src_country (src_country),
    INDEX src_city (src_city),
    INDEX src_latitude (src_latitude),
    INDEX src_longitude (src_longitude),
    INDEX src_region (src_region)
) ROW_FORMAT = COMPACT
  COLLATE = utf8mb4_unicode_ci PARTITION BY RANGE ( HOUR(sniff_time)) (
    PARTITION p0 VALUES LESS THAN (1),
    PARTITION p1 VALUES LESS THAN (2),
    PARTITION p2 VALUES LESS THAN (3),
    PARTITION p3 VALUES LESS THAN (4),
    PARTITION p4 VALUES LESS THAN (5),
    PARTITION p5 VALUES LESS THAN (6),
    PARTITION p6 VALUES LESS THAN (7),
    PARTITION p7 VALUES LESS THAN (8),
    PARTITION p8 VALUES LESS THAN (9),
    PARTITION p9 VALUES LESS THAN (10),
    PARTITION p10 VALUES LESS THAN (11),
    PARTITION p11 VALUES LESS THAN (12),
    PARTITION p12 VALUES LESS THAN (13),
    PARTITION p13 VALUES LESS THAN (14),
    PARTITION p14 VALUES LESS THAN (15),
    PARTITION p15 VALUES LESS THAN (16),
    PARTITION p16 VALUES LESS THAN (17),
    PARTITION p17 VALUES LESS THAN (18),
    PARTITION p18 VALUES LESS THAN (19),
    PARTITION p19 VALUES LESS THAN (20),
    PARTITION p20 VALUES LESS THAN (21),
    PARTITION p21 VALUES LESS THAN (22),
    PARTITION p22 VALUES LESS THAN (23),
    PARTITION p23 VALUES LESS THAN (24)
    );

CREATE TABLE app01_ftpinfokuajing (
    id            int AUTO_INCREMENT PRIMARY KEY,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    src_city      varchar(32)   NULL COMMENT '源城市，例：北京',
    src_port      int           NOT NULL COMMENT '源端口，例：80',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    dst_port      int           NOT NULL COMMENT '目的端口，例：80',
    ftp_user      varchar(32)   NULL COMMENT 'ftp用户名，例：user',
    ftp_password  varchar(32)   NULL COMMENT 'FTP密码，例：123456',
    ftp_action    varchar(255)  NULL COMMENT 'FTP动作，例：STOR',
    ftp_content   varchar(255)  NULL COMMENT 'FTP具体内容，例：172.16.101.2/test/1.cvs',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT '源IP经度',
    threat        varchar(64)   NULL COMMENT '威胁内容',
    threat_level  int           NULL COMMENT '威胁等级',
    threat_type   varchar(32)   NULL COMMENT '威胁类型',
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID'
) COLLATE = utf8mb4_unicode_ci
  ROW_FORMAT = COMPACT;

CREATE TABLE app01_httpinfo (
    id            int AUTO_INCREMENT,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_port      int           NOT NULL COMMENT '源端口，例：80',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_port      int           NOT NULL COMMENT '目的端口，例：80',
    http_host     varchar(255)  NULL COMMENT 'http域名，例：baidu.com',
    http_method   varchar(32)   NULL COMMENT 'http动作，例：GET',
    http_uri      varchar(5120) NULL COMMENT 'http访问的资源，例：m=76acd8e6752ffd2a9ec1ebcaf9d2f1f2&f=1',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    src_city      varchar(32)   NULL COMMENT '源城市，例：北京',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT '源IP经度',
    threat        varchar(64)   NULL COMMENT '威胁内容',
    threat_level  int           NULL COMMENT '威胁等级',
    threat_type   varchar(32)   NULL COMMENT '威胁类型',
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID',
    PRIMARY KEY (id, sniff_time),
    INDEX sniff_time (sniff_time),
    INDEX device_id (device_id),
    INDEX dst_city (dst_city),
    INDEX dst_country (dst_country),
    INDEX dst_ip (dst_ip),
    INDEX dst_latitude (dst_latitude),
    INDEX dst_longitude (dst_longitude),
    INDEX dst_region (dst_region),
    INDEX src_country (src_country),
    INDEX src_city (src_city),
    INDEX src_ip (src_ip),
    INDEX src_region (src_region)
) ROW_FORMAT = COMPACT
  COLLATE = utf8mb4_unicode_ci PARTITION BY RANGE ( HOUR(sniff_time)) (
    PARTITION p0 VALUES LESS THAN (1),
    PARTITION p1 VALUES LESS THAN (2),
    PARTITION p2 VALUES LESS THAN (3),
    PARTITION p3 VALUES LESS THAN (4),
    PARTITION p4 VALUES LESS THAN (5),
    PARTITION p5 VALUES LESS THAN (6),
    PARTITION p6 VALUES LESS THAN (7),
    PARTITION p7 VALUES LESS THAN (8),
    PARTITION p8 VALUES LESS THAN (9),
    PARTITION p9 VALUES LESS THAN (10),
    PARTITION p10 VALUES LESS THAN (11),
    PARTITION p11 VALUES LESS THAN (12),
    PARTITION p12 VALUES LESS THAN (13),
    PARTITION p13 VALUES LESS THAN (14),
    PARTITION p14 VALUES LESS THAN (15),
    PARTITION p15 VALUES LESS THAN (16),
    PARTITION p16 VALUES LESS THAN (17),
    PARTITION p17 VALUES LESS THAN (18),
    PARTITION p18 VALUES LESS THAN (19),
    PARTITION p19 VALUES LESS THAN (20),
    PARTITION p20 VALUES LESS THAN (21),
    PARTITION p21 VALUES LESS THAN (22),
    PARTITION p22 VALUES LESS THAN (23),
    PARTITION p23 VALUES LESS THAN (24)
    );

CREATE TABLE app01_httpinfokuajing (
    id            int AUTO_INCREMENT PRIMARY KEY,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    src_city      varchar(32)   NULL COMMENT '源城市，例：北京',
    src_port      int           NOT NULL COMMENT '源端口，例：80',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    dst_port      int           NOT NULL COMMENT '目的端口，例：80',
    http_host     varchar(255)  NULL COMMENT 'http域名，例：baidu.com',
    http_method   varchar(32)   NULL COMMENT 'http动作，例：GET',
    http_uri      varchar(5120) NULL COMMENT 'http访问的资源，例：m=76acd8e6752ffd2a9ec1ebcaf9d2f1f2&f=1',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT '源IP经度',
    threat        varchar(64)   NULL COMMENT '威胁内容',
    threat_level  int           NULL COMMENT '威胁等级',
    threat_type   varchar(32)   NULL COMMENT '威胁类型',
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID',
    INDEX sniff_time (sniff_time)
) COLLATE = utf8mb4_unicode_ci
  ROW_FORMAT = COMPACT;


CREATE TABLE app01_icmpinfo (
    id            int AUTO_INCREMENT,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    src_city      varchar(32)   NULL COMMENT '源城市，例：北京',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    duration      double        NULL COMMENT '持续时间',
    src_pkts      int           NULL COMMENT '源IP发送数据包数量',
    src_bytes     int           NULL COMMENT '源IP发送数据包字节大小',
    dst_pkts      int           NULL COMMENT '目的IP发送数据数量',
    dst_bytes     int           NULL COMMENT '目的IP发送数据包字节大小',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT '源IP经度',
    threat        varchar(64)   NULL COMMENT '威胁内容',
    threat_level  int           NULL COMMENT '威胁等级',
    threat_type   varchar(32)   NULL COMMENT '威胁类型',
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID',
    PRIMARY KEY (id, sniff_time),
    INDEX sniff_time (sniff_time),
    INDEX dst_city (dst_city),
    INDEX dst_country (dst_country),
    INDEX dst_ip (dst_ip),
    INDEX dst_latitude (dst_latitude),
    INDEX dst_longitude (dst_longitude),
    INDEX dst_region (dst_region),
    INDEX src_country (src_country),
    INDEX src_city (src_city),
    INDEX src_ip (src_ip),
    INDEX src_latitude (src_latitude),
    INDEX src_longitude (src_longitude),
    INDEX src_region (src_region)
) ROW_FORMAT = COMPACT
  COLLATE = utf8mb4_unicode_ci PARTITION BY RANGE ( HOUR(sniff_time)) (
    PARTITION p0 VALUES LESS THAN (1),
    PARTITION p1 VALUES LESS THAN (2),
    PARTITION p2 VALUES LESS THAN (3),
    PARTITION p3 VALUES LESS THAN (4),
    PARTITION p4 VALUES LESS THAN (5),
    PARTITION p5 VALUES LESS THAN (6),
    PARTITION p6 VALUES LESS THAN (7),
    PARTITION p7 VALUES LESS THAN (8),
    PARTITION p8 VALUES LESS THAN (9),
    PARTITION p9 VALUES LESS THAN (10),
    PARTITION p10 VALUES LESS THAN (11),
    PARTITION p11 VALUES LESS THAN (12),
    PARTITION p12 VALUES LESS THAN (13),
    PARTITION p13 VALUES LESS THAN (14),
    PARTITION p14 VALUES LESS THAN (15),
    PARTITION p15 VALUES LESS THAN (16),
    PARTITION p16 VALUES LESS THAN (17),
    PARTITION p17 VALUES LESS THAN (18),
    PARTITION p18 VALUES LESS THAN (19),
    PARTITION p19 VALUES LESS THAN (20),
    PARTITION p20 VALUES LESS THAN (21),
    PARTITION p21 VALUES LESS THAN (22),
    PARTITION p22 VALUES LESS THAN (23),
    PARTITION p23 VALUES LESS THAN (24)
    );

CREATE TABLE app01_icmpinfokuajing (
    id            int AUTO_INCREMENT PRIMARY KEY,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    src_city      varchar(32)   NULL COMMENT '源城市，例：北京',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    duration      double        NULL COMMENT '持续时间',
    src_pkts      int           NULL COMMENT '源IP发送数据包数量',
    src_bytes     int           NULL COMMENT '源IP发送数据包字节大小',
    dst_pkts      int           NULL COMMENT '目的IP发送数据数量',
    dst_bytes     int           NULL COMMENT '目的IP发送数据包字节大小',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT '源IP经度',
    threat        varchar(64)   NULL COMMENT '威胁内容',
    threat_level  int           NULL COMMENT '威胁等级',
    threat_type   varchar(32)   NULL COMMENT '威胁类型',
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID',
    INDEX sniff_time (sniff_time)
) COLLATE = utf8mb4_unicode_ci
  ROW_FORMAT = COMPACT;


CREATE TABLE app01_smtpinfo (
    id            int AUTO_INCREMENT,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_port      int           NOT NULL COMMENT '源端口，例：80',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_port      int           NOT NULL COMMENT '目的端口，例：80',
    smtp_from     varchar(255)  NULL COMMENT 'smtp发件人，例：123@163.com',
    smtp_to       varchar(255)  NULL COMMENT 'smtp收件人，例：123@163.com',
    smtp_subject  varchar(5120) NULL COMMENT 'smtp主题，例：会议提醒',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    src_city      varchar(32)   NULL COMMENT '源城市，例：北京',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT '源IP经度',
    threat        varchar(64)   NULL,
    threat_level  int           NULL,
    threat_type   varchar(32)   NULL,
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID',
    PRIMARY KEY (id, sniff_time),
    INDEX dst_city (dst_city),
    INDEX dst_country (dst_country),
    INDEX dst_ip (dst_ip),
    INDEX dst_latitude (dst_latitude),
    INDEX dst_longitude (dst_longitude),
    INDEX dst_region (dst_region),
    INDEX sniff_time (sniff_time),
    INDEX src_city (src_city),
    INDEX src_country (src_country),
    INDEX src_ip (src_ip),
    INDEX src_latitude (src_latitude),
    INDEX src_longitude (src_longitude),
    INDEX src_region (src_region)
) ROW_FORMAT = COMPACT
  COLLATE = utf8mb4_unicode_ci PARTITION BY RANGE ( HOUR(sniff_time)) (
    PARTITION p0 VALUES LESS THAN (1),
    PARTITION p1 VALUES LESS THAN (2),
    PARTITION p2 VALUES LESS THAN (3),
    PARTITION p3 VALUES LESS THAN (4),
    PARTITION p4 VALUES LESS THAN (5),
    PARTITION p5 VALUES LESS THAN (6),
    PARTITION p6 VALUES LESS THAN (7),
    PARTITION p7 VALUES LESS THAN (8),
    PARTITION p8 VALUES LESS THAN (9),
    PARTITION p9 VALUES LESS THAN (10),
    PARTITION p10 VALUES LESS THAN (11),
    PARTITION p11 VALUES LESS THAN (12),
    PARTITION p12 VALUES LESS THAN (13),
    PARTITION p13 VALUES LESS THAN (14),
    PARTITION p14 VALUES LESS THAN (15),
    PARTITION p15 VALUES LESS THAN (16),
    PARTITION p16 VALUES LESS THAN (17),
    PARTITION p17 VALUES LESS THAN (18),
    PARTITION p18 VALUES LESS THAN (19),
    PARTITION p19 VALUES LESS THAN (20),
    PARTITION p20 VALUES LESS THAN (21),
    PARTITION p21 VALUES LESS THAN (22),
    PARTITION p22 VALUES LESS THAN (23),
    PARTITION p23 VALUES LESS THAN (24)
    );

CREATE TABLE app01_smtpinfokuajing (
    id            int AUTO_INCREMENT PRIMARY KEY,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    src_city      varchar(32)   NULL COMMENT '源城市，例：北京',
    src_port      int           NOT NULL COMMENT '源端口，例：80',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    dst_port      int           NOT NULL COMMENT '目的端口，例：80',
    smtp_from     varchar(255)  NULL COMMENT 'smtp发件人，例：123@163.com',
    smtp_to       varchar(255)  NULL COMMENT 'smtp收件人，例：123@163.com',
    smtp_subject  varchar(5120) NULL COMMENT 'smtp主题，例：会议提醒',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT '源IP经度',
    threat        varchar(64)   NULL,
    threat_level  int           NULL,
    threat_type   varchar(32)   NULL,
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID'
) COLLATE = utf8mb4_unicode_ci
  ROW_FORMAT = COMPACT;

CREATE TABLE app01_warninginfo (
    id            bigint AUTO_INCREMENT PRIMARY KEY,
    sniff_time    datetime      NOT NULL COMMENT '抓包时间',
    protocol      varchar(16)   NULL COMMENT '协议，如http',
    src_ip        varchar(64)   NOT NULL COMMENT '源IP',
    src_country   varchar(32)   NULL COMMENT '源地区，例：美国',
    src_region    varchar(64)   NULL COMMENT '源洲省，例：德克萨斯',
    src_city      varchar(32)   NULL COMMENT '源城市，例：北京',
    src_latitude  double        NULL COMMENT '源IP维度',
    src_longitude double        NULL COMMENT ' 源IP经度',
    src_port      int           NOT NULL COMMENT '源端口，例：80',
    dst_ip        varchar(64)   NOT NULL COMMENT '目的IP',
    dst_country   varchar(32)   NULL COMMENT '目的地区，例：美国',
    dst_region    varchar(64)   NULL COMMENT '目的洲省，例：德克萨斯',
    dst_city      varchar(32)   NULL COMMENT '目的城市，例：北京',
    dst_latitude  double        NULL COMMENT '目的IP维度',
    dst_longitude double        NULL COMMENT '目的IP经度',
    dst_port      int           NOT NULL COMMENT '目的端口，例：80',
    threat        varchar(64)   NULL COMMENT '威胁内容',
    threat_type   varchar(32)   NULL COMMENT '威胁类型',
    threat_level  int           NULL COMMENT '威胁等级 1：高  2：中 3：低 ',
    is_checked    int           NOT NULL COMMENT '是否确认，0为未确认，1为已确认',
    device_id     int DEFAULT 0 NOT NULL COMMENT '设备ID',
    INDEX sniff_time (sniff_time),
    INDEX threat_level (threat_level)
) COLLATE = utf8mb4_unicode_ci
  ROW_FORMAT = COMPACT;

CREATE TABLE assets (
    id               int AUTO_INCREMENT COMMENT 'id' PRIMARY KEY,
    host_name        varchar(255)             NULL COMMENT '主机名称',
    cpuused          varchar(255)             NULL COMMENT 'CPU使用核数',
    memory           varchar(255)             NULL COMMENT '内存大小G',
    storage          varchar(255)             NULL COMMENT '存储GB',
    operating_system varchar(255)             NULL COMMENT '操作系统',
    alarm_threshold  varchar(255)             NULL COMMENT '报警阈值',
    host_type        varchar(255)             NULL COMMENT '机器类型',
    intranet_ip      varchar(255)             NULL COMMENT '内网ip',
    network_ip       varchar(255)             NULL COMMENT '公网ip',
    purpose          varchar(255)             NULL COMMENT '用途',
    is_del           varchar(255) DEFAULT '0' NULL COMMENT '是否删除（0未删除，1已删除）'
) CHARSET = utf8
  ROW_FORMAT = COMPACT;

CREATE TABLE country_name (
    id                   int(100) AUTO_INCREMENT PRIMARY KEY,
    country_name         varchar(255) NULL COMMENT '国家名（英文）',
    country_chinses_name varchar(255) NULL COMMENT '国家名（中文）'
) COLLATE = utf8_bin
  ROW_FORMAT = COMPACT;

INSERT INTO country_name VALUES (1, 'Afghanistan', '阿富汗');
INSERT INTO country_name VALUES (2, 'Angola', '安哥拉');
INSERT INTO country_name VALUES (3, 'Albania', '阿尔巴尼亚');
INSERT INTO country_name VALUES (4, 'United Arab Emirates', '阿拉伯联合酋长国');
INSERT INTO country_name VALUES (5, 'Argentina', '阿根廷');
INSERT INTO country_name VALUES (6, 'Armenia', '亚美尼亚');
INSERT INTO country_name VALUES (7, 'French Southern and Antarctic Lands', '法属南部领地');
INSERT INTO country_name VALUES (8, 'Australia', '澳大利亚');
INSERT INTO country_name VALUES (9, 'Austria', '奥地利');
INSERT INTO country_name VALUES (10, 'Azerbaijan', '阿塞拜疆');
INSERT INTO country_name VALUES (11, 'Burundi', '布隆迪');
INSERT INTO country_name VALUES (12, 'Belgium', '比利时');
INSERT INTO country_name VALUES (13, 'Benin', '贝宁');
INSERT INTO country_name VALUES (14, 'Burkina Faso', '布基纳法索');
INSERT INTO country_name VALUES (15, 'Bangladesh', '孟加拉国');
INSERT INTO country_name VALUES (16, 'Bulgaria', '保加利亚');
INSERT INTO country_name VALUES (17, 'The Bahamas', '巴哈马');
INSERT INTO country_name VALUES (18, 'Bosnia and Herzegovina', '波斯尼亚和黑塞哥维那');
INSERT INTO country_name VALUES (19, 'Belarus', '白俄罗斯');
INSERT INTO country_name VALUES (20, 'Belize', '伯利兹');
INSERT INTO country_name VALUES (21, 'Bermuda', '百慕大群岛');
INSERT INTO country_name VALUES (22, 'Bolivia', '玻利维亚');
INSERT INTO country_name VALUES (23, 'Brazil', '巴西');
INSERT INTO country_name VALUES (24, 'Brunei', '文莱');
INSERT INTO country_name VALUES (25, 'Bhutan', '不丹');
INSERT INTO country_name VALUES (26, 'Botswana', '博茨瓦纳');
INSERT INTO country_name VALUES (27, 'Central African Republic', '中非共和国');
INSERT INTO country_name VALUES (28, 'Canada', '加拿大');
INSERT INTO country_name VALUES (29, 'Switzerland', '瑞士');
INSERT INTO country_name VALUES (30, 'Chile', '智利');
INSERT INTO country_name VALUES (31, 'China', '中国');
INSERT INTO country_name VALUES (32, 'Ivory Coast', '象牙海岸');
INSERT INTO country_name VALUES (33, 'Cameroon', '喀麦隆');
INSERT INTO country_name VALUES (34, 'Democratic Republic of the Congo', '民主刚果');
INSERT INTO country_name VALUES (35, 'Republic of the Congo', '刚果共和国');
INSERT INTO country_name VALUES (36, 'Colombia', '哥伦比亚');
INSERT INTO country_name VALUES (37, 'Costa Rica', '哥斯达黎加');
INSERT INTO country_name VALUES (38, 'Cuba', '古巴');
INSERT INTO country_name VALUES (39, 'Northern Cyprus', '北塞浦路斯');
INSERT INTO country_name VALUES (40, 'Cyprus', '塞浦路斯');
INSERT INTO country_name VALUES (41, 'Czech Republic', '捷克共和国');
INSERT INTO country_name VALUES (42, 'Germany', '德国');
INSERT INTO country_name VALUES (43, 'Djibouti', '吉布提');
INSERT INTO country_name VALUES (44, 'Denmark', '丹麦');
INSERT INTO country_name VALUES (45, 'Dominican Republic', '多米尼加共和国');
INSERT INTO country_name VALUES (46, 'Algeria', '阿尔及利亚');
INSERT INTO country_name VALUES (47, 'Ecuador', '厄瓜多尔');
INSERT INTO country_name VALUES (48, 'Egypt', '埃及');
INSERT INTO country_name VALUES (49, 'Eritrea', '厄立特里亚');
INSERT INTO country_name VALUES (50, 'Spain', '西班牙');
INSERT INTO country_name VALUES (51, 'Estonia', '爱沙尼亚');
INSERT INTO country_name VALUES (52, 'Ethiopia', '埃塞俄比亚');
INSERT INTO country_name VALUES (53, 'Finland', '芬兰');
INSERT INTO country_name VALUES (54, 'Fiji', '斐济');
INSERT INTO country_name VALUES (55, 'Falkland Islands', '福克兰群岛');
INSERT INTO country_name VALUES (56, 'France', '法国');
INSERT INTO country_name VALUES (57, 'Gabon', '加蓬');
INSERT INTO country_name VALUES (58, 'United Kingdom', '大不列颠联合王国');
INSERT INTO country_name VALUES (59, 'Georgia', '佐治亚州');
INSERT INTO country_name VALUES (60, 'Ghana', '加纳');
INSERT INTO country_name VALUES (61, 'Guinea', '几尼');
INSERT INTO country_name VALUES (62, 'Gambia', '冈比亚');
INSERT INTO country_name VALUES (63, 'Guinea Bissau', '几内亚比绍');
INSERT INTO country_name VALUES (64, 'Equatorial Guinea', '赤道几内亚');
INSERT INTO country_name VALUES (65, 'Greece', '希腊');
INSERT INTO country_name VALUES (66, 'Greenland', '格陵兰岛');
INSERT INTO country_name VALUES (67, 'Guatemala', '危地马拉');
INSERT INTO country_name VALUES (68, 'French Guiana', '法属圭亚那');
INSERT INTO country_name VALUES (69, 'Guyana', '圭亚那');
INSERT INTO country_name VALUES (70, 'Honduras', '洪都拉斯');
INSERT INTO country_name VALUES (71, 'Croatia', '克罗地亚');
INSERT INTO country_name VALUES (72, 'Haiti', '海地');
INSERT INTO country_name VALUES (73, 'Hungary', '匈牙利');
INSERT INTO country_name VALUES (74, 'Indonesia', '印度尼西亚');
INSERT INTO country_name VALUES (75, 'India', '印度');
INSERT INTO country_name VALUES (76, 'Ireland', '爱尔兰');
INSERT INTO country_name VALUES (77, 'Iran', '伊朗');
INSERT INTO country_name VALUES (78, 'Iraq', '伊拉克');
INSERT INTO country_name VALUES (79, 'Iceland', '冰岛');
INSERT INTO country_name VALUES (80, 'Israel', '以色列');
INSERT INTO country_name VALUES (81, 'Italy', '意大利');
INSERT INTO country_name VALUES (82, 'Jamaica', '牙买加');
INSERT INTO country_name VALUES (83, 'Jordan', '乔丹');
INSERT INTO country_name VALUES (84, 'Japan', '日本');
INSERT INTO country_name VALUES (85, 'Kazakhstan', '哈萨克斯坦');
INSERT INTO country_name VALUES (86, 'Kenya', '肯尼亚');
INSERT INTO country_name VALUES (87, 'Kyrgyzstan', '吉尔吉斯斯坦');
INSERT INTO country_name VALUES (88, 'Cambodia', '柬埔寨');
INSERT INTO country_name VALUES (89, 'South Korea    ', '南韩');
INSERT INTO country_name VALUES (90, 'Kosovo      ', '科索沃');
INSERT INTO country_name VALUES (91, 'Kuwait   ', '科威特');
INSERT INTO country_name VALUES (92, 'Laos    ', '老挝');
INSERT INTO country_name VALUES (93, 'Lebanon    ', '黎巴嫩');
INSERT INTO country_name VALUES (94, 'Liberia     ', '利比里亚');
INSERT INTO country_name VALUES (95, 'Libya     ', '利比亚');
INSERT INTO country_name VALUES (96, 'Sri Lanka     ', '斯里兰卡');
INSERT INTO country_name VALUES (97, 'Lesotho   ', '莱索托');
INSERT INTO country_name VALUES (98, 'Lithuania    ', '立陶宛');
INSERT INTO country_name VALUES (99, 'Luxembourg     ', '卢森堡');
INSERT INTO country_name VALUES (100, 'Latvia   ', '拉脱维亚');
INSERT INTO country_name VALUES (101, 'Morocco    ', '摩洛哥');
INSERT INTO country_name VALUES (102, 'Moldova   ', '摩尔多瓦');
INSERT INTO country_name VALUES (103, 'Madagascar', '马达加斯加');
INSERT INTO country_name VALUES (104, 'Mexico    ', '墨西哥');
INSERT INTO country_name VALUES (105, 'Macedonia    ', '马其顿');
INSERT INTO country_name VALUES (106, 'Mali    ', '马里');
INSERT INTO country_name VALUES (107, 'Myanmar     ', '缅甸');
INSERT INTO country_name VALUES (108, 'Montenegro   ', '黑山');
INSERT INTO country_name VALUES (109, 'Mongolia   ', '蒙古国');
INSERT INTO country_name VALUES (110, 'Mozambique     ', '莫桑比克');
INSERT INTO country_name VALUES (111, 'Mauritania   ', '毛里塔尼亚');
INSERT INTO country_name VALUES (112, 'Malawi     ', '马拉维');
INSERT INTO country_name VALUES (113, 'Malaysia   ', '马来西亚');
INSERT INTO country_name VALUES (114, 'Namibia     ', '纳米比亚');
INSERT INTO country_name VALUES (115, 'New Caledonia    ', '新喀里多尼亚');
INSERT INTO country_name VALUES (116, 'Niger   ', '尼日尔');
INSERT INTO country_name VALUES (117, 'Nigeria      ', '尼日利亚');
INSERT INTO country_name VALUES (118, 'Nicaragua      ', '尼加拉瓜');
INSERT INTO country_name VALUES (119, 'Netherlands       ', '荷兰');
INSERT INTO country_name VALUES (120, 'Norway     ', '挪威');
INSERT INTO country_name VALUES (121, 'Nepal       ', '尼泊尔');
INSERT INTO country_name VALUES (122, 'New Zealand    ', '新西兰');
INSERT INTO country_name VALUES (123, 'Oman       ', '阿曼');
INSERT INTO country_name VALUES (124, 'Pakistan     ', '巴基斯坦');
INSERT INTO country_name VALUES (125, 'Panama     ', '巴拿马');
INSERT INTO country_name VALUES (126, 'Peru       ', '秘鲁');
INSERT INTO country_name VALUES (127, 'Philippines     ', '菲律宾');
INSERT INTO country_name VALUES (128, 'Papua New Guinea   ', '巴布亚新几内亚');
INSERT INTO country_name VALUES (129, 'Poland     ', '波兰');
INSERT INTO country_name VALUES (130, 'Puerto Rico     ', '波多黎各');
INSERT INTO country_name VALUES (131, 'North Korea    ', '朝鲜');
INSERT INTO country_name VALUES (132, 'Portugal      ', '葡萄牙');
INSERT INTO country_name VALUES (133, 'Paraguay     ', '巴拉圭');
INSERT INTO country_name VALUES (134, 'Qatar     ', '卡塔尔');
INSERT INTO country_name VALUES (135, 'Romania   ', '罗马尼亚');
INSERT INTO country_name VALUES (136, 'Russia   ', '俄罗斯联邦');
INSERT INTO country_name VALUES (137, 'Rwanda    ', '卢旺达');
INSERT INTO country_name VALUES (138, 'Western Sahara    ', '西撒哈拉');
INSERT INTO country_name VALUES (139, 'Saudi Arabia    ', '沙特阿拉伯');
INSERT INTO country_name VALUES (140, 'Sudan      ', '苏丹');
INSERT INTO country_name VALUES (141, 'South Sudan     ', '南苏丹');
INSERT INTO country_name VALUES (142, 'Senegal       ', '塞内加尔');
INSERT INTO country_name VALUES (143, 'Solomon Islands    ', '所罗门群岛');
INSERT INTO country_name VALUES (144, 'Sierra Leone     ', '塞拉利昂');
INSERT INTO country_name VALUES (145, 'El Salvador     ', '萨尔瓦多');
INSERT INTO country_name VALUES (146, 'Somaliland     ', '索马里兰');
INSERT INTO country_name VALUES (147, 'Somalia      ', '索马里');
INSERT INTO country_name VALUES (148, 'Republic of Serbia    ', '塞尔维亚共和国');
INSERT INTO country_name VALUES (149, 'Suriname     ', '苏里南');
INSERT INTO country_name VALUES (150, 'Slovakia       ', '斯洛伐克');
INSERT INTO country_name VALUES (151, 'Slovenia       ', '斯洛文尼亚');
INSERT INTO country_name VALUES (152, 'Sweden      ', '瑞典');
INSERT INTO country_name VALUES (153, 'Swaziland      ', '斯威士兰');
INSERT INTO country_name VALUES (154, 'Syria      ', '叙利亚');
INSERT INTO country_name VALUES (155, 'Chad      ', '查德');
INSERT INTO country_name VALUES (156, 'Togo    ', '多哥');
INSERT INTO country_name VALUES (157, 'Thailand     ', '泰国');
INSERT INTO country_name VALUES (158, 'Tajikistan     ', '塔吉克斯坦');
INSERT INTO country_name VALUES (159, 'Turkmenistan     ', '土库曼斯坦');
INSERT INTO country_name VALUES (160, 'East Timor      ', '东帝汶');
INSERT INTO country_name VALUES (161, 'Trinidad and Tobago    ', '特立尼达和多巴哥');
INSERT INTO country_name VALUES (162, 'Tunisia       ', '突尼斯');
INSERT INTO country_name VALUES (163, 'Turkey     ', '土耳其');
INSERT INTO country_name VALUES (164, 'United Republic of Tanzania      ', '坦桑尼亚联合共和国');
INSERT INTO country_name VALUES (165, 'Uganda       ', '乌干达');
INSERT INTO country_name VALUES (166, 'Ukraine       ', '乌克兰');
INSERT INTO country_name VALUES (167, 'Uruguay       ', '乌拉圭');
INSERT INTO country_name VALUES (168, 'United States     ', '美国');
INSERT INTO country_name VALUES (169, 'United States of America    ', '美利坚合众国');
INSERT INTO country_name VALUES (170, 'Uzbekistan      ', '乌兹别克斯坦');
INSERT INTO country_name VALUES (171, 'Venezuela     ', '委内瑞拉');
INSERT INTO country_name VALUES (172, 'Vietnam      ', '越南');
INSERT INTO country_name VALUES (173, 'Vanuatu      ', '瓦努阿图');
INSERT INTO country_name VALUES (174, 'West Bank      ', '西岸');
INSERT INTO country_name VALUES (175, 'Yemen     ', '也门');
INSERT INTO country_name VALUES (176, 'South Africa       ', '南非');
INSERT INTO country_name VALUES (177, 'Zambia       ', '赞比亚');
INSERT INTO country_name VALUES (178, 'Zimbabwe       ', '津巴布韦');

CREATE TABLE probe (
    id          int(20) AUTO_INCREMENT PRIMARY KEY,
    probe_num   int(20)      NULL COMMENT '探针编号',
    probe_name  varchar(255) NULL COMMENT '探针名称',
    intranet_ip varchar(255) NULL COMMENT '部署机器内网IP',
    network_ip  varchar(255) NULL COMMENT '部署机器共网IP',
    position    varchar(255) NULL COMMENT '位置',
    remark      varchar(255) NULL COMMENT '备注'
) CHARSET = utf8
  ROW_FORMAT = COMPACT;

CREATE TABLE server_type (
    id           int(10) AUTO_INCREMENT COMMENT '主键' PRIMARY KEY,
    name         varchar(10) NULL COMMENT '协议名称',
    line_color   varchar(10) NULL COMMENT '颜色',
    button_color varchar(10) NULL COMMENT '按钮颜色'
) CHARSET = utf8
  ROW_FORMAT = COMPACT;

INSERT INTO server_type (id, name, line_color, button_color) VALUES (1, 'icmp', '#2b85e4', '#2b85e4');
INSERT INTO server_type (id, name, line_color, button_color) VALUES (2, 'ftp', '#ff9900', '#ff9900');
INSERT INTO server_type (id, name, line_color, button_color) VALUES (3, 'smtp', '#FFD700', '#FFD700');
INSERT INTO server_type (id, name, line_color, button_color) VALUES (4, 'http', '#5cadff', '#5cadff');
INSERT INTO server_type (id, name, line_color, button_color) VALUES (5, 'dns', '#19be6b', '#19be6b');
INSERT INTO server_type (id, name, line_color, button_color) VALUES (6, '威胁事件', '#c23531', '#c23531');
