package org.example.Entity;

import lombok.*;
import java.time.LocalDate;

@Setter @Getter @AllArgsConstructor @EqualsAndHashCode @ToString
public class TODO {
    private Integer id;
    private String name;
    private String description;
    private Status status;
    private LocalDate dueDate;

}


