CREATE TABLE medicine (
    id  BIGINT NOT NULL auto_increment ,
    name VARCHAR(100) NOT NULL,
    method VARCHAR(100) NOT NULL,
    batch VARCHAR(100) NOT NULL,
    validate DATE NOT NULL,
    laboratory VARCHAR(100) NOT NULL,
    quantity BIGINT NOT NULL,
    primary key (id)
)
