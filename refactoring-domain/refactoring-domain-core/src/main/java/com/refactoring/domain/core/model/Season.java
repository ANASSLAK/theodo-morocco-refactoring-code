package com.refactoring.domain.core.model;

import java.time.LocalDate;

public class Season {
    private LocalDate start;
    private LocalDate end;
    public Season(LocalDate start, LocalDate end) {
        this.start = start;
        this.end = end;
    }

    boolean contains(LocalDate date) {

        return !date.isBefore(start) && !date.isAfter(end);
    }


}
