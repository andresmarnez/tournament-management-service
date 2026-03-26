-- Cards
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.CARDS(
    uuid VARCHAR(64),
    name VARCHAR(32),
    supertypes VARCHAR(32),
    types VARCHAR(32),
    subtypes VARCHAR(32),
    color_identity VARCHAR(32),
    mana_cost VARCHAR(32),
    price FLOAT,
    currency VARCHAR(32),
    text TEXT,
    image_url VARCHAR(255));

-- Users
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.users (
    uuid         VARCHAR(36)  NOT NULL PRIMARY KEY,
    username     VARCHAR(64)  NOT NULL UNIQUE,
    email        VARCHAR(128) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    display_name VARCHAR(128) NOT NULL,
    role         VARCHAR(16)  NOT NULL DEFAULT 'PLAYER',
    created_at   DATETIME(6)  NOT NULL
);

-- Tournaments
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.tournaments (
    uuid         VARCHAR(36)  NOT NULL PRIMARY KEY,
    name         VARCHAR(128) NOT NULL,
    description  TEXT,
    format       VARCHAR(32)  NOT NULL,
    status       VARCHAR(32)  NOT NULL DEFAULT 'DRAFT',
    organizer_id VARCHAR(36)  NOT NULL,
    max_players  INT          NOT NULL DEFAULT 0,
    total_rounds INT          NOT NULL DEFAULT 0,
    created_at   DATETIME(6)  NOT NULL,
    started_at   DATETIME(6),
    completed_at DATETIME(6)
);

-- Tournament registered players (element collection)
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.tournament_registered_players (
    tournament_id VARCHAR(36) NOT NULL,
    player_id     VARCHAR(36) NOT NULL,
    PRIMARY KEY (tournament_id, player_id),
    FOREIGN KEY (tournament_id) REFERENCES tournaments(uuid) ON DELETE CASCADE
);

-- Rounds
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.rounds (
    uuid          VARCHAR(36) NOT NULL PRIMARY KEY,
    tournament_id VARCHAR(36) NOT NULL,
    round_number  INT         NOT NULL,
    status        VARCHAR(16) NOT NULL DEFAULT 'PENDING',
    started_at    DATETIME(6),
    completed_at  DATETIME(6)
);

-- Pods
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.pods (
    uuid         VARCHAR(36) NOT NULL PRIMARY KEY,
    round_id     VARCHAR(36) NOT NULL,
    table_number INT         NOT NULL DEFAULT 0,
    status       VARCHAR(16) NOT NULL DEFAULT 'PENDING',
    completed_at DATETIME(6)
);

-- Pod players (element collection)
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.pod_players (
    pod_id    VARCHAR(36) NOT NULL,
    player_id VARCHAR(36) NOT NULL,
    PRIMARY KEY (pod_id, player_id),
    FOREIGN KEY (pod_id) REFERENCES pods(uuid) ON DELETE CASCADE
);

-- Pod player results
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.pod_player_results (
    uuid      VARCHAR(36) NOT NULL PRIMARY KEY,
    pod_id    VARCHAR(36) NOT NULL,
    player_id VARCHAR(36) NOT NULL,
    outcome   VARCHAR(8)  NOT NULL,
    points    INT         NOT NULL DEFAULT 0,
    FOREIGN KEY (pod_id) REFERENCES pods(uuid) ON DELETE CASCADE
);

-- Decks
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.decks (
    uuid     VARCHAR(36)  NOT NULL PRIMARY KEY,
    owner_id VARCHAR(36)  NOT NULL,
    name     VARCHAR(128) NOT NULL
);

-- Deck commanders (element collection)
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.deck_commanders (
    deck_id VARCHAR(36) NOT NULL,
    card_id VARCHAR(36) NOT NULL,
    PRIMARY KEY (deck_id, card_id),
    FOREIGN KEY (deck_id) REFERENCES decks(uuid) ON DELETE CASCADE
);

-- Deck cards (element collection)
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.deck_cards (
    deck_id VARCHAR(36) NOT NULL,
    card_id VARCHAR(36) NOT NULL,
    PRIMARY KEY (deck_id, card_id),
    FOREIGN KEY (deck_id) REFERENCES decks(uuid) ON DELETE CASCADE
);

-- Standings
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.standings (
    uuid          VARCHAR(36) NOT NULL PRIMARY KEY,
    player_id     VARCHAR(36) NOT NULL,
    tournament_id VARCHAR(36) NOT NULL,
    rank          INT         NOT NULL DEFAULT 0,
    total_points  INT         NOT NULL DEFAULT 0,
    wins          INT         NOT NULL DEFAULT 0,
    draws         INT         NOT NULL DEFAULT 0,
    losses        INT         NOT NULL DEFAULT 0,
    games_played  INT         NOT NULL DEFAULT 0,
    UNIQUE KEY uq_standing (tournament_id, player_id)
);

-- Refresh tokens
CREATE TABLE IF NOT EXISTS TOURNAMENT_MANAGEMENT_SERVICE_OWN.refresh_tokens (
    uuid       VARCHAR(36)  NOT NULL PRIMARY KEY,
    token      TEXT         NOT NULL,
    user_id    VARCHAR(36)  NOT NULL,
    expires_at DATETIME(6)  NOT NULL,
    revoked    TINYINT(1)   NOT NULL DEFAULT 0,
    FOREIGN KEY (user_id) REFERENCES users(uuid) ON DELETE CASCADE
);
