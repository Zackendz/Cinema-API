package ma.ofppt.cinema_api.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne
import jakarta.persistence.JoinColumn
import java.math.BigDecimal

@Entity
class Ticket(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var price: BigDecimal = BigDecimal.ZERO,
    var seatNumber: String = "",
    var showTime: String = "",
    @ManyToOne      //N-1
    @JoinColumn(name = "movie_id")       //foreign key(movie_id)
    var movie: Movie? = null,
    @ManyToOne      //N-1
    @JoinColumn(name = "hall_id")        //foreign key(hall_id)
    var hall: Hall? = null,
    @ManyToOne      //N-1
    @JoinColumn(name = "customer_id")    //foreign key(customer_id)
    var customer: Customer? = null
)
