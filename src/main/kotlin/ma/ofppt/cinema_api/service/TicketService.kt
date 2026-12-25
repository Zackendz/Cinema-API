package ma.ofppt.cinema_api.service

import ma.ofppt.cinema_api.entity.Ticket
import ma.ofppt.cinema_api.repository.TicketRepository
import org.springframework.stereotype.Service

@Service
class TicketService(private val ticketRepository: TicketRepository){
    fun getAllTickets():List<Ticket>{
        return ticketRepository.findAll()
    }
    fun getTicketById(id:Long):Ticket?{
        return ticketRepository.findById(id).orElse(null)
    }
    fun createTicket(ticket:Ticket):Ticket{
        ticket.id=null
        return ticketRepository.save(ticket)
    }
    fun updateTicket(id:Long ,ticket:Ticket):Ticket?{
        val existingticket=ticketRepository.findById(id).orElse(null)?:null
        ticket.id=id
        return ticketRepository.save(ticket)
    }
    fun deleteTicket(id:Long): Boolean{
        val ticket=ticketRepository.findById(id).orElse(null)?:false
        ticketRepository.deleteById(id)
        return true
    }
}