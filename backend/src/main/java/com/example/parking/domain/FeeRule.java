package com.example.parking.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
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
@Table(name = "fee_rule")
public class FeeRule extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long lotId;

    @Column(nullable = false, length = 128)
    private String ruleName;

    /**
     * 基础时长（分钟）
     */
    private Integer baseMinutes;

    /**
     * 基础时长费用
     */
    private BigDecimal baseAmount;

    /**
     * 计费单元时长（分钟）
     */
    private Integer unitMinutes;

    /**
     * 每个计费单元的费用
     */
    private BigDecimal unitAmount;

    /**
     * 每日封顶价，可为空
     */
    private BigDecimal dailyCap;

    @Column(length = 32)
    private String status;

    private String remark;
}
