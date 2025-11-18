CREATE TABLE IF NOT EXISTS PERSONS (
                                       name            VARCHAR(50)  NOT NULL,
    surname         VARCHAR(50)  NOT NULL,
    age             INT          NOT NULL CHECK (age >= 0),
    phone_number    VARCHAR(20),
    city_of_living  VARCHAR(100),
    CONSTRAINT pk_persons PRIMARY KEY (name, surname, age)
    );
