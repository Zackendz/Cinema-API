package ma.ofppt.cinema_api.repository

import ma.ofppt.cinema_api.entity.Movie
import org.springframework.data.jpa.repository.JpaRepository

interface MovieRepository : JpaRepository<Movie, Long>
