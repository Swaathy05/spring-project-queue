package com.waitless.smartqueue.repository;

import com.waitless.smartqueue.model.Queue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * REPOSITORY LAYER = DATABASE ACCESS
 * 
 * This interface talks to the database.
 * Spring automatically provides these methods for FREE:
 *   - save(queue)       → INSERT or UPDATE
 *   - findAll()         → SELECT * FROM queue
 *   - findById(id)      → SELECT * FROM queue WHERE id = ?
 *   - delete(queue)     → DELETE FROM queue WHERE id = ?
 *   - count()           → SELECT COUNT(*) FROM queue
 * 
 * We can also write CUSTOM queries by just naming methods properly!
 * Spring understands: findByStatus("waiting") → SELECT * WHERE status = 'waiting'
 */
@Repository
public interface QueueRepository extends JpaRepository<Queue, Long> {

    // Find all people with a specific status
    // SQL: SELECT * FROM queue WHERE status = ?
    List<Queue> findByStatus(String status);

    // Find all people ordered by queue number
    // SQL: SELECT * FROM queue ORDER BY queue_number ASC
    List<Queue> findAllByOrderByQueueNumberAsc();

    // Find the FIRST person who is "waiting" (next to be processed)
    // SQL: SELECT * FROM queue WHERE status = 'waiting' ORDER BY queue_number ASC LIMIT 1
    Optional<Queue> findFirstByStatusOrderByQueueNumberAsc(String status);

    // Find the person with the HIGHEST queue number (to generate next number)
    // SQL: SELECT * FROM queue ORDER BY queue_number DESC LIMIT 1
    Optional<Queue> findTopByOrderByQueueNumberDesc();

    // Count how many people are waiting BEFORE a given queue number
    // Used to calculate "people ahead of you"
    @Query("SELECT COUNT(q) FROM Queue q WHERE q.status = 'waiting' AND q.queueNumber < :queueNumber")
    int countPeopleAheadOf(int queueNumber);
}