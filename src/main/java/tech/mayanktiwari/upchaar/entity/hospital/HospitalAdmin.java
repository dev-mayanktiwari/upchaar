package tech.mayanktiwari.upchaar.entity.hospital;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import tech.mayanktiwari.upchaar.entity.BaseEntity;
import tech.mayanktiwari.upchaar.entity.User;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
  name = "hospital_admins",
  indexes = {
    @Index(name = "idx_hospital_admin_user_id", columnList = "fk_user_id"),
  },
  uniqueConstraints = {
    @UniqueConstraint(
      name = "uk_hospital_admin_user_id",
      columnNames = { "fk_user_id", "fk_hospital_id" }
    ),
  }
)
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
public class HospitalAdmin extends BaseEntity {

  @Column(nullable = false)
  String adminName;

  @OneToOne
  @JoinColumn(
    name = "fk_user_id",
    nullable = false,
    referencedColumnName = "id"
  )
  User user;

  @OneToOne
  @JoinColumn(
    name = "fk_hospital_id",
    nullable = false,
    referencedColumnName = "id"
  )
  Hospital hospital;
}
