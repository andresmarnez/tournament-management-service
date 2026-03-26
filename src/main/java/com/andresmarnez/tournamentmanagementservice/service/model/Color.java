package com.andresmarnez.tournamentmanagementservice.service.model;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum Color {
    B("BLACK"),
    G("GREEN"),
    I("COLORLESS"),
    N("GENERIC"),
    R("RED"),
    U("BLUE"),
    W("WHITE");

    private final String description;

    Color(String description) {
        this.description = description;
    }

    public Color getByDescription(String string) {
        return Arrays.stream(Color.values())
                .filter(e -> e.description.equalsIgnoreCase(string))
                .findFirst()
                .orElse(null);
    }
}
