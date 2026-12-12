package ma.ofppt.cinema_api.controller

import ma.ofppt.cinema_api.entity.Hall
import ma.ofppt.cinema_api.service.HallService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/halls")
class HallController(
    private val hallService: HallService
) {
    @GetMapping
    fun getAllHalls(): List<Hall> {
        return hallService.getAllHalls()
    }
    @GetMapping("/{id}")
    fun getHallById(@PathVariable id: Long): ResponseEntity<Hall> {
        val hall = hallService.getHallById(id)
        return if (hall != null) {
            ResponseEntity.ok(hall)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @PostMapping
    fun saveHall(@RequestBody hall: Hall): ResponseEntity<Hall> {
        val savedHall = hallService.saveHall(hall)
        return ResponseEntity.status(201).body(savedHall)
    }
    @PutMapping("/{id}")
    fun updateHall(
        @PathVariable id: Long,
        @RequestBody hall: Hall
    ): ResponseEntity<Hall> {
        val existingHall = hallService.getHallById(id)
        return if (existingHall != null) {
            hall.id = id
            ResponseEntity.ok(hallService.saveHall(hall))
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @DeleteMapping("/{id}")
    fun deleteHall(@PathVariable id: Long): ResponseEntity<Void> {
        val existingHall = hallService.getHallById(id)
        return if (existingHall != null) {
            hallService.deleteHall(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
