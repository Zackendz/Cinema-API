package ma.ofppt.cinema_api.controller

import ma.ofppt.cinema_api.entity.Ticket
import ma.ofppt.cinema_api.service.TicketService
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
@RequestMapping("/api/tickets")
class TicketController(
    private val ticketService: TicketService
) {
    @GetMapping
    fun getAllTickets(): List<Ticket> {
        return ticketService.getAllTickets()
    }
    @GetMapping("/{id}")
    fun getTicketById(@PathVariable id: Long): ResponseEntity<Ticket> {
        val ticket = ticketService.getTicketById(id)
        return if (ticket != null) {
            ResponseEntity.ok(ticket)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @PostMapping
    fun saveTicket(@RequestBody ticket: Ticket): ResponseEntity<Ticket> {
        val savedTicket = ticketService.saveTicket(ticket)
        return ResponseEntity.status(201).body(savedTicket)
    }
    @PutMapping("/{id}")
    fun updateTicket(
        @PathVariable id: Long,
        @RequestBody ticket: Ticket
    ): ResponseEntity<Ticket> {
        val existingTicket = ticketService.getTicketById(id)
        return if (existingTicket != null) {
            ticket.id = id
            ResponseEntity.ok(ticketService.saveTicket(ticket))
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @DeleteMapping("/{id}")
    fun deleteTicket(@PathVariable id: Long): ResponseEntity<Void> {
        val existingTicket = ticketService.getTicketById(id)
        return if (existingTicket != null) {
            ticketService.deleteTicket(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
