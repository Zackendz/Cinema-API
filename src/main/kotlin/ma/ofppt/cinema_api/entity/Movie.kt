package ma.ofppt.cinema_api.entity

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany

@Entity
class Movie(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var title: String = "",
    var genre: String = "",
    var durationMinutes: Int = 0,
    var releaseYear: Int = 0,
    @JsonIgnore
    @OneToMany(mappedBy = "movie") // 1-N
    var tickets: MutableList<Ticket> = mutableListOf()
)
