package tech.mayanktiwari.upchaar.entity.hospital;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import tech.mayanktiwari.upchaar.entity.BaseEntity;
import tech.mayanktiwari.upchaar.entity.doctor.Doctor;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "hospitals")
@FieldDefaults(level = AccessLevel.PRIVATE)
@JsonNaming(value = PropertyNamingStrategies.SnakeCaseStrategy.class)
public class Hospital extends BaseEntity {

    @Column(nullable = false)
    String hospitalName;

    @Column(nullable = false)
    String address;

    @Column(nullable = false)
    String city;

    @Column(nullable = false)
    String phone;

    @Column(nullable = false)
    String email;

    @Builder.Default
    @Column(nullable = false)
    Boolean isActive = true;

    @OneToOne(mappedBy = "hospital", cascade = CascadeType.ALL, orphanRemoval = true)
    HospitalAdmin hospitalAdmin;

    @Builder.Default
    @OneToMany(mappedBy = "hospital", cascade = CascadeType.ALL)
    List<Doctor> doctors = new ArrayList<>();

    String hospitalRegistrationNumber;
}
