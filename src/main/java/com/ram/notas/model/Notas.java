package com.ram.notas.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Notas {
    private long id;
    private String course;
    private Integer grade;
}
