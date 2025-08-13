package kr.co.wikibook.moongram.entity;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

// 상속으로 처리해서 insert가 될 때 현재일시값 넣을 수 있도록 sql 자동으로 생성해지도록 설정
@Getter
@Setter
@MappedSuperclass // 이 클래스를 상속하면 createdAt 컬럼을 가지게 된다. 상속 받을 수 있도록 하는 에노테이션
@EntityListeners(AuditingEntityListener.class) // 이벤트 연결, insert가 될 때 현재 일시값 넣을 수 있도록 감시한다.
public class CreatedAt {
    @CreatedDate // 현재 일시값
    @Column(updatable = false) // NOT NULL
    private LocalDateTime createdAt;
}
