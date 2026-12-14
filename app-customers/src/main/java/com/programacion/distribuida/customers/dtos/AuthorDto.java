package com.programacion.distribuida.customers.dtos;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthorDto implements Serializable {
    private Integer id;
    private Integer version;
    private String name;
}
