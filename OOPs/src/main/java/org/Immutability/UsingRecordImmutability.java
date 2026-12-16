package org.Immutability;

import java.time.LocalDate;

public record UsingRecordImmutability(
        int id,
        String name,
        LocalDate dateOfJoining
) {

}
