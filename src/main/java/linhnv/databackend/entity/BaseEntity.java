package linhnv.databackend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.util.Date;

@Setter
@Getter
// @MappedSuperclass:
// Đánh dấu class cha chỉ dùng để kế thừa field mapping cho entity con.
// Không tạo table riêng, các cột sẽ được map trực tiếp vào table của entity con.
// Thường dùng cho audit fields (createdAt, updatedAt, createdBy, ...).
@MappedSuperclass
// @EntityListeners(AuditingEntityListener.class):
// Kích hoạt cơ chế audit của Spring Data JPA cho entity.
// Tự động set các field như @CreatedDate, @LastModifiedDate,
// @CreatedBy, @LastModifiedBy khi insert/update.
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @CreatedBy
    @Column(updatable = false)
    private String createdBy;

    @CreatedDate
    @Column(updatable = false)
    private Date createdDate;

    @LastModifiedBy
    @Column(insertable = false)
    private String lastModifiedBy;

    @LastModifiedDate
    @Column(insertable = false)
    private Date lastModifiedDate;

    private String testColumn;

    private String conflict;
}

