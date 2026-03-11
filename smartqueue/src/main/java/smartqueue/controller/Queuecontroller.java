package com.waitless.smartqueue.controller;

import com.waitless.smartqueue.dto.QueueStatusResponse;
import com.waitless.smartqueue.model.Queue;
import com.waitless.smartqueue.service.QueueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * CONTROLLER LAYER = API ENDPOINTS
 * 
 * This is the DOOR to your application.
 * Every request from the frontend comes here first.
 * 
 * Flow:
 *   Frontend → HTTP Request → Controller → Service → Repository → Database
 *                                                                 ↓
 *   Frontend ← HTTP Response ← Controller ← Service ← Repository
 * 
 * All APIs start with: /api/queue
 */
@RestController
@RequestMapping("/api/queue")
@CrossOrigin(origins = "*")  // Allow frontend (HTML/JS) to call these APIs
public class QueueController {

    @Autowired
    private QueueService queueService;

    // ===================================================
    // POST /api/queue/join
    // ===================================================
    /**
     * User joins the queue.
     * 
     * Frontend sends:
     * POST /api/queue/join
     * {
     *   "name": "John",
     *   "phone": "9999999999",
     *   "priority": "normal"
     * }
     * 
     * Returns: Queue object with their queue number
     */
    @PostMapping("/join")
    public ResponseEntity<?> joinQueue(@RequestBody Map<String, String> request) {
        try {
            String name = request.get("name");
            String phone = request.get("phone");
            String priority = request.getOrDefault("priority", "normal");

            // Basic validation
            if (name == null || name.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Name is required"));
            }
            if (phone == null || phone.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Phone is required"));
            }

            Queue joined = queueService.joinQueue(name, phone, priority);
            return ResponseEntity.status(HttpStatus.CREATED).body(joined);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ===================================================
    // GET /api/queue
    // ===================================================
    /**
     * Get all queue entries (for admin dashboard).
     * 
     * Returns: List of all people in queue sorted by queue number
     */
    @GetMapping
    public ResponseEntity<List<Queue>> getAllQueue() {
        List<Queue> queue = queueService.getAllQueue();
        return ResponseEntity.ok(queue);
    }

    // ===================================================
    // GET /api/queue/waiting
    // ===================================================
    /**
     * Get only waiting people.
     */
    @GetMapping("/waiting")
    public ResponseEntity<List<Queue>> getWaitingQueue() {
        List<Queue> waiting = queueService.getWaitingQueue();
        return ResponseEntity.ok(waiting);
    }

    // ===================================================
    // GET /api/queue/status/{id}
    // ===================================================
    /**
     * User checks their own queue status.
     * 
     * Example: GET /api/queue/status/10
     * 
     * Returns: Their position, estimated wait time, message
     */
    @GetMapping("/status/{id}")
    public ResponseEntity<?> getStatus(@PathVariable Long id) {
        try {
            QueueStatusResponse status = queueService.getStatus(id);
            return ResponseEntity.ok(status);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ===================================================
    // POST /api/queue/process
    // ===================================================
    /**
     * Admin processes the next person in queue.
     * 
     * Returns: The person now being processed
     */
    @PostMapping("/process")
    public ResponseEntity<?> processNext() {
        try {
            Queue processing = queueService.processNext();
            return ResponseEntity.ok(processing);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ===================================================
    // POST /api/queue/complete/{id}
    // ===================================================
    /**
     * Admin marks a person as completed (service done).
     * 
     * Example: POST /api/queue/complete/10
     */
    @PostMapping("/complete/{id}")
    public ResponseEntity<?> completeQueue(@PathVariable Long id) {
        try {
            Queue completed = queueService.completeQueue(id);
            return ResponseEntity.ok(completed);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ===================================================
    // DELETE /api/queue/{id}
    // ===================================================
    /**
     * Remove one person from queue.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> removeFromQueue(@PathVariable Long id) {
        try {
            queueService.removeFromQueue(id);
            return ResponseEntity.ok(Map.of("message", "Removed from queue successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ===================================================
    // DELETE /api/queue/clear
    // ===================================================
    /**
     * Admin clears the entire queue.
     */
    @DeleteMapping("/clear")
    public ResponseEntity<?> clearQueue() {
        queueService.clearQueue();
        return ResponseEntity.ok(Map.of("message", "Queue cleared successfully"));
    }

    // ===================================================
    // GET /api/queue/stats
    // ===================================================
    /**
     * Get queue statistics for admin dashboard.
     * 
     * Returns: { waiting: 5, processing: 1, completed: 10, total: 16 }
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        Map<String, Long> stats = queueService.getStats();
        return ResponseEntity.ok(stats);
    }
}