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