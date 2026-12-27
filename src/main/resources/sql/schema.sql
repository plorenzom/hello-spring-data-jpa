-- Tabla 'team'.
CREATE TABLE team (
    team_id UUID NOT NULL,
    name VARCHAR(50) NOT NULL,
    CONSTRAINT pk_team PRIMARY KEY (team_id),
    CONSTRAINT uk_team_name UNIQUE (name)
);
