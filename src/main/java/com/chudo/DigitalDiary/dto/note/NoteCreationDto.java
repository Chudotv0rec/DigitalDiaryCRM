package com.chudo.DigitalDiary.dto.note;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NoteCreationDto {
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate creationDate;

    private String text;

    private Long studentId;
}
