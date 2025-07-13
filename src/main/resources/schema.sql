DROP TABLE IF EXISTS regions;
CREATE TABLE regions (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(32) UNIQUE,
    name VARCHAR(16) NOT NULL
) ENGINE=INNODB;

DROP TABLE IF EXISTS areas;
CREATE TABLE areas (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(4) UNIQUE,
    name VARCHAR(8) NOT NULL,
    region_id BIGINT NOT NULL,
    checked BOOLEAN NOT NULL
) ENGINE=INNODB;

DROP TABLE IF EXISTS stations;
CREATE TABLE stations (
    id BIGINT not null AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(32) UNIQUE,
    name VARCHAR(32) NOT NULL,
    logo VARCHAR(128),
    banner VARCHAR(128),
    area_id TINYINT NOT NULL,
    link VARCHAR(128)
) ENGINE=INNODB;

DROP TABLE IF EXISTS artists;
CREATE TABLE artists (
    id BIGINT not null AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(128) NOT NULL,
    unit_id BIGINT,
    need_fix BOOLEAN NOT NULL,
    checked BOOLEAN NOT NULL,
    sort_order SMALLINT
) ENGINE=INNODB;

DROP TABLE IF EXISTS units;
CREATE TABLE units (
    id BIGINT not null AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(32),
    name VARCHAR(128) NOT NULL,
    checked BOOLEAN NOT NULL,
    sort_order SMALLINT
) ENGINE=INNODB;

DROP TABLE IF EXISTS programs;
CREATE TABLE programs (
    id BIGINT not null AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(32),
    title VARCHAR(256) NOT NULL,
    artists VARCHAR(256),
    station_code VARCHAR(32) NOT NULL,
    radio_date DATE NOT NULL,
    date_time DATETIME NOT NULL,
    duration INTEGER NOT NULL,
    artwork VARCHAR(256),
    description TEXT,
    info TEXT,
    radiko_id BIGINT,
    template_id BIGINT,
    length INT NOT NULL DEFAULT 0,
    UNIQUE code_date_time_index (code, date_time)
) ENGINE=INNODB;

DROP TABLE IF EXISTS radikos;
CREATE TABLE radikos (
    id BIGINT not null AUTO_INCREMENT PRIMARY KEY,
    prog_id VARCHAR(16) NOT NULL DEFAULT '0',
    title VARCHAR(256) NOT NULL,
    performers VARCHAR(256),
    artists VARCHAR(512),
    station_code VARCHAR(32) NOT NULL,
    radio_date DATE NOT NULL,
    date_time DATETIME NOT NULL,
    duration INTEGER NOT NULL,
    url VARCHAR(256),
    artwork VARCHAR(256),
    description TEXT,
    info TEXT,
    tags VARCHAR(1024)
) ENGINE=INNODB;

DROP TABLE IF EXISTS channels;
CREATE TABLE channels (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(32) UNIQUE,
    title VARCHAR(256) NOT NULL,
    artwork VARCHAR(256),
    description TEXT,
    link VARCHAR(512)
) ENGINE=INNODB;

DROP TABLE IF EXISTS templates;
CREATE TABLE templates (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(32) UNIQUE,
    title VARCHAR(256) NOT NULL,
    artists VARCHAR(256),
    station_code VARCHAR(32) NOT NULL,
    artwork VARCHAR(256),
    day_of_week TINYINT,
    start_time VARCHAR(8),
    auto_import BOOLEAN NOT NULL
) ENGINE=INNODB;
