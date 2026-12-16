package org.Immutability;

import java.util.Date;

/* Rules:
        1. Declare the class as final.
        2. Make fields private final.
        3. Initialize fields through constructor.
        4. Do not provide setters.
        5. Return defensive copies for mutable objects.
        6. Do not expose internal mutable objects directly.

 */
public final class Immutable {

    private final int id;
    private final String name;
    private final Date dateOfJoining;


    public Immutable(int id, String name,Date dateOfJoining) {
        this.id = id;
        this.name = name;
        this.dateOfJoining = new Date(dateOfJoining.getTime()); // Defensive copy

    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }

    public Date getDateOfJoining(){
        return new Date(dateOfJoining.getTime()); // Defensive copy
}
}
