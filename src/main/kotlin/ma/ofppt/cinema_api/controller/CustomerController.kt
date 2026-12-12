package ma.ofppt.cinema_api.controller

import ma.ofppt.cinema_api.entity.Customer
import ma.ofppt.cinema_api.service.CustomerService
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
@RequestMapping("/api/customers")
class CustomerController(
    private val customerService: CustomerService
) {
    @GetMapping
    fun getAllCustomers(): List<Customer> {
        return customerService.getAllCustomers()
    }
    @GetMapping("/{id}")
    fun getCustomerById(@PathVariable id: Long): ResponseEntity<Customer> {
        val customer = customerService.getCustomerById(id)
        return if (customer != null) {
            ResponseEntity.ok(customer)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @PostMapping
    fun saveCustomer(@RequestBody customer: Customer): ResponseEntity<Customer> {
        val savedCustomer = customerService.saveCustomer(customer)
        return ResponseEntity.status(201).body(savedCustomer)
    }
    @PutMapping("/{id}")
    fun updateCustomer(
        @PathVariable id: Long,
        @RequestBody customer: Customer
    ): ResponseEntity<Customer> {
        val existingCustomer = customerService.getCustomerById(id)
        return if (existingCustomer != null) {
            customer.id = id
            ResponseEntity.ok(customerService.saveCustomer(customer))
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @DeleteMapping("/{id}")
    fun deleteCustomer(@PathVariable id: Long): ResponseEntity<Void> {
        val existingCustomer = customerService.getCustomerById(id)
        return if (existingCustomer != null) {
            customerService.deleteCustomer(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
