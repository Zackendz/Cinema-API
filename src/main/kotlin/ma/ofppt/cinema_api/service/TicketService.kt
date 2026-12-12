package ma.ofppt.cinema_api.service

import ma.ofppt.cinema_api.entity.Ticket
import ma.ofppt.cinema_api.repository.TicketRepository
import org.springframework.stereotype.Service

@Service
class TicketService(
    private val ticketRepository: TicketRepository){
    fun getAllTickets(): List<Ticket> {
        return ticketRepository.findAll()
    }
    fun getTicketById(id: Long): Ticket? {
        return ticketRepository.findById(id).orElse(null)
    }
    fun saveTicket(ticket: Ticket): Ticket {
        return ticketRepository.save(ticket)
    }
    fun deleteTicket(id: Long) {
        ticketRepository.deleteById(id)
    }
}
