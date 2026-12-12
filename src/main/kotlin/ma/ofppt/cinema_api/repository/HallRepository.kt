package ma.ofppt.cinema_api.repository

import ma.ofppt.cinema_api.entity.Hall
import org.springframework.data.jpa.repository.JpaRepository

interface HallRepository : JpaRepository<Hall, Long>
