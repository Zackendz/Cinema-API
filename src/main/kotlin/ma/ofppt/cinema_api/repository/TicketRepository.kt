package ma.ofppt.cinema_api.repository

import ma.ofppt.cinema_api.entity.Ticket
import org.springframework.data.jpa.repository.JpaRepository

interface TicketRepository : JpaRepository<Ticket, Long>
