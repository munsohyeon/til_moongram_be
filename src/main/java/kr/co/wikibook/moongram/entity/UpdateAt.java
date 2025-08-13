package kr.co.wikibook.moongram.entity;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Getter
@Setter
public class UpdateAt extends CreatedAt{
    @LastModifiedDate
    @Column(updatable = false)
    private LocalDateTime updatedAt;
}
