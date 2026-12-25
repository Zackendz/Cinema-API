package ma.ofppt.cinema_api.controller

import ma.ofppt.cinema_api.entity.Ticket
import ma.ofppt.cinema_api.service.TicketService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/tickets")
class TicketController(
    private val ticketService: TicketService
) {
    @GetMapping
    fun getAll(): ResponseEntity<List<Ticket>> {
        return ResponseEntity.ok(ticketService.getAllTickets())
    }
    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Ticket> {
        val ticket = ticketService.getTicketById(id)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(ticket)
    }
    @PostMapping
    fun create(@RequestBody ticket: Ticket): ResponseEntity<Ticket> {
        val saved = ticketService.createTicket(ticket)
        return ResponseEntity.status(HttpStatus.CREATED).body(saved)
    }
    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody ticket: Ticket
    ): ResponseEntity<Ticket> {
        val updated = ticketService.updateTicket(id, ticket)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(updated)
    }
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        return if (ticketService.deleteTicket(id)) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}