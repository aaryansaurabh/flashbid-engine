package com.engine.flashbid.entity;

import com.engine.flashbid.enums.AuctionStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(
        name = "auctions",
        indexes = {
                @Index(name = "idx_auction_status_end", columnList = "status, end_time")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Auction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "starting_price", nullable = false, precision = 19, scale = 2)
    private BigDecimal startingPrice;

    @Column(name = "current_highest_bid", nullable = false, precision = 19, scale = 2)
    private BigDecimal currentHighestBid;

    @Column(name = "min_increment", nullable = false, precision = 19, scale = 2)
    private BigDecimal minIncrement;

    @Column(name = "current_highest_bidder_id")
    private Long currentHighestBidderId;

    @Column(name = "start_time", nullable = false)
    private Instant startTime;

    @Column(name = "end_time", nullable = false)
    private Instant endTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private AuctionStatus status = AuctionStatus.SCHEDULED;

    @Version
    private Long version;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = Instant.now();
        if (this.currentHighestBid == null) {
            this.currentHighestBid = this.startingPrice;
        }
    }
}
