package com.polarbear.todo.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;



@Entity
@Table(
        name = "todos",
        indexes = @Index(name = "todo_title", columnList = "title")
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TodoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    @NotBlank(message = "Title cannot be blank")
    @Size(max = 55)
    @Column(nullable = false, length = 55)
    private String title;

    @NotBlank(message = "Details cannot be blank")
    @Size(max = 255)
    @Column(nullable = false)
    private String details;
}
