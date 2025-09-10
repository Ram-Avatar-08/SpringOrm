CREATE TABLE IF NOT EXISTS instructor_detail(
    id int(11) NOT NULL AUTO_INCREMENT,
    youtube_channel varchar(128) DEFAULT NULL,
    hobby varchar(45) DEFAULT NULL,
    PRIMARY KEY(id)
);

CREATE TABLE IF NOT EXISTS instructor(
    id int(11) NOT NULL AUTO_INCREMENT,
    first_name varchar(45) DEFAULT NULL,
    last_name varchar(45) DEFAULT NULL,
    email varchar(45) DEFAULT NULL,
    instructor_detail_id int(11) DEFAULT NULL,
    CONSTRAINT FK_DETAIL FOREIGN KEY(instructor_detail_id) REFERENCES instructor_detail(id), 
    PRIMARY KEY(id)

);
