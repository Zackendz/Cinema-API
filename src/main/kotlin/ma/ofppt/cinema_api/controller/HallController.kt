package ma.ofppt.cinema_api.controller

import ma.ofppt.cinema_api.entity.Hall
import ma.ofppt.cinema_api.service.HallService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/halls")
class HallController(
    private val hallService: HallService
) {
    @GetMapping
    fun getAll(): ResponseEntity<List<Hall>> {
        return ResponseEntity.ok(hallService.getAllHalls())
    }
    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Hall> {
        val hall = hallService.getHallById(id)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(hall)
    }
    @PostMapping
    fun create(@RequestBody hall: Hall): ResponseEntity<Hall> {
        val saved = hallService.createHall(hall)
        return ResponseEntity.status(HttpStatus.CREATED).body(saved)
    }
    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody hall: Hall
    ): ResponseEntity<Hall> {
        val updated = hallService.updateHall(id, hall)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(updated)
    }
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        return if (hallService.deleteHall(id)) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}