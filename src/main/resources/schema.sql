DROP TABLE IF EXISTS regions;
CREATE TABLE regions (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    code VARCHAR(32) UNIQUE,
    name VARCHAR(16) NOT NULL,
    short_name VARCHAR(8) NOT NULL
);

DROP TABLE IF EXISTS areas;
CREATE TABLE areas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    code VARCHAR(4) UNIQUE,
    name VARCHAR(8) NOT NULL,
    region_id INTEGER NOT NULL,
    checked BOOLEAN NOT NULL
);

DROP TABLE IF EXISTS stations;
CREATE TABLE stations (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    code VARCHAR(32) UNIQUE,
    name VARCHAR(32) NOT NULL,
    logo VARCHAR(128),
    banner VARCHAR(128),
    area_id INTEGER NOT NULL,
    link VARCHAR(128),
    rating INTEGER NOT NULL DEFAULT 0
);

DROP TABLE IF EXISTS artists;
CREATE TABLE artists (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    code VARCHAR(32),
    name VARCHAR(128) NOT NULL,
    unit_id INTEGER,
    need_fix BOOLEAN NOT NULL,
    checked BOOLEAN NOT NULL,
    sort_order SMALLINT,
    birthday DATE
);

DROP TABLE IF EXISTS units;
CREATE TABLE units (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    code VARCHAR(32),
    name VARCHAR(128) NOT NULL,
    checked BOOLEAN NOT NULL,
    sort_order SMALLINT
);

DROP TABLE IF EXISTS programs;
CREATE TABLE programs (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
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
    tags VARCHAR(1024),
    code VARCHAR(32),
    template_code VARCHAR(32),
    content_length INTEGER NOT NULL DEFAULT 0
);

DROP TABLE IF EXISTS channels;
CREATE TABLE channels (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    code VARCHAR(32) UNIQUE,
    title VARCHAR(256) NOT NULL,
    artwork VARCHAR(256),
    description TEXT,
    link VARCHAR(512),
    feed_period INTEGER NOT NULL DEFAULT 14
);

DROP TABLE IF EXISTS templates;
CREATE TABLE templates (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    code VARCHAR(32) UNIQUE,
    title VARCHAR(256) NOT NULL,
    title_pattern VARCHAR(256) NOT NULL,
    artists VARCHAR(256),
    station_code VARCHAR(32) NOT NULL,
    artwork VARCHAR(256),
    day_of_week TINYINT,
    start_time VARCHAR(8),
    auto_import BOOLEAN NOT NULL
);

DROP TABLE IF EXISTS profiles;
CREATE TABLE profiles (
    id VARCHAR(32) PRIMARY KEY,
    json JSON NOT NULL
);
