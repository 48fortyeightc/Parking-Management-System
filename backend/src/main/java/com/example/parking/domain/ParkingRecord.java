package com.example.parking.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "parking_record")
public class ParkingRecord extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long lotId;

    private Long areaId;

    private Long spaceId;

    private Long vehicleId;

    @Column(length = 32)
    private String plateNumber;

    private LocalDateTime entryTime;

    private LocalDateTime exitTime;

    private Long durationMinutes;

    /**
     * 状态：IN_PROGRESS / COMPLETED / ABNORMAL
     */
    @Column(length = 32)
    private String status;

    private BigDecimal amountDue;

    private BigDecimal amountPaid;

    private String remark;
}
