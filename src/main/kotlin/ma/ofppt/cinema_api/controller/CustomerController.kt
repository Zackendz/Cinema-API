package ma.ofppt.cinema_api.controller

import ma.ofppt.cinema_api.entity.Customer
import ma.ofppt.cinema_api.service.CustomerService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/customers")
class CustomerController(
    private val customerService: CustomerService
) {
    @GetMapping
    fun getAll(): ResponseEntity<List<Customer>> {
        return ResponseEntity.ok(customerService.getAllCustomers())
    }
    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Customer> {
        val customer = customerService.getCustomerById(id)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(customer)
    }
    @PostMapping
    fun create(@RequestBody customer: Customer): ResponseEntity<Customer> {
        val saved = customerService.createCustomer(customer)
        return ResponseEntity.status(HttpStatus.CREATED).body(saved)
    }
    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody customer: Customer
    ): ResponseEntity<Customer> {
        val updated = customerService.updateCustomer(id, customer)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(updated)
    }
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        return if (customerService.deleteCustomer(id)) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}