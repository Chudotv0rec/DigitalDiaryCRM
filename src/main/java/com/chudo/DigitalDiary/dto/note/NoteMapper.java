package com.chudo.DigitalDiary.dto.note;

import com.chudo.DigitalDiary.entity.NoteEntity;

public class NoteMapper {
    public static NoteDto noteEntityToDto(NoteEntity entity){
        return new NoteDto(
                entity.getId(),
                entity.getCreationDate(),
                entity.getText()
        );
    }
}
