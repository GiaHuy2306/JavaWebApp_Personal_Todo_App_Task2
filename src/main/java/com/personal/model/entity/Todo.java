package com.personal.model.entity;

import com.personal.model.status.Priority;
import com.personal.model.status.TodoStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "todo")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nội dung không được để trống")
    private String content;

    @NotNull(message = "Ngày không được để trống")
    @FutureOrPresent(message = "Ngày phải là hiện tại hoặc tương lai")
    private LocalDate dueDate;

    @NotNull(message = "Phải chọn trạng thái")
    @Enumerated(EnumType.STRING)
    private TodoStatus status = TodoStatus.PENDING;

    @NotNull(message = "Phải chọn độ ưu tiên")
    @Enumerated(EnumType.STRING)
    private Priority priority = Priority.MEDIUM;

    public String getStatusClass(){
        if (this.status == null) return "bg-secondary";
        return switch (this.status) {
            case DONE -> "bg-success";
            case IN_PROGRESS -> "bg-warning text-dark";
            default -> "bg-secondary";
        };
    }

    public String getPriorityClass(){
        if (this.priority == null) return "bg-info text-dark";
        return switch (this.priority){
            case HIGH -> "bg-danger";
            case MEDIUM -> "bg-warning text-dark";
            default -> "bg-info text-dark";
        };
    }
}
