package com.waitless.smartqueue.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * ENTITY = DATABASE TABLE
 * 
 * This class becomes a table in the database called "queue"
 * Every field here becomes a column in that table.
 * 
 * TABLE: queue
 * -----------------------------------------
 * id          | 1, 2, 3 ...  (auto number)
 * name        | "John", "Mary"
 * phone       | "9999999999"
 * status      | "waiting", "processing", "completed"
 * queue_number| 1, 2, 3 ...
 * priority    | "normal", "senior", "emergency"
 * joined_at   | timestamp
 * -----------------------------------------
 */
@Entity
@Table(name = "queue")
@Data                    // Lombok: auto-creates getters and setters
@NoArgsConstructor       // Lombok: auto-creates empty constructor
public class Queue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;               // Primary key - auto generated

    @Column(nullable = false)
    private String name;           // Customer name

    @Column(nullable = false)
    private String phone;          // Customer phone number

    @Column(nullable = false)
    private String status;         // "waiting" / "processing" / "completed"

    @Column(name = "queue_number")
    private int queueNumber;       // Their position number (1, 2, 3...)

    @Column(nullable = false)
    private String priority;       // "normal" / "senior" / "emergency"

    @Column(name = "joined_at")
    private LocalDateTime joinedAt; // When they joined

    // Constructor to create a new Queue entry
    public Queue(String name, String phone, String priority) {
        this.name = name;
        this.phone = phone;
        this.priority = priority;
        this.status = "waiting";
        this.joinedAt = LocalDateTime.now();
    }
}