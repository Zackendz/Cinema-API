package ma.ofppt.cinema_api.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany

@Entity
class Customer(
    @Id     //praimery key
    @GeneratedValue(GenerationType.IDENTITY)
    var id: Long? = null,
    var name: String = "",
    var email: String = "",
    @JsonIgnore
    @OneToMany(mappedBy = "customer") // 1-N
    var tickets: MutableList<Ticket> = mutableListOf()
)
