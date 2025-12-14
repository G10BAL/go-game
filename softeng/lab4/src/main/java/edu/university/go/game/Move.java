package edu.university.go.game;

import edu.university.go.board.Color;

public record Move(
        int x,
        int y,
        Color color,
        String playerId
) {}
