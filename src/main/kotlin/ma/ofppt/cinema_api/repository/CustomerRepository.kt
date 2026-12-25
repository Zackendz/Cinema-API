package ma.ofppt.cinema_api.repository

import  ma.ofppt.cinema_api.entity.Customer
import org.springframework.data.jpa.repository.JpaRepository

interface CustomerRepository : JpaRepository<Customer, Long>
