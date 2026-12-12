package ma.ofppt.cinema_api.service

import ma.ofppt.cinema_api.entity.Customer
import ma.ofppt.cinema_api.repository.CustomerRepository
import org.springframework.stereotype.Service

@Service
class CustomerService(
    private val customerRepository: CustomerRepository){
    fun getAllCustomers(): List<Customer> {
        return customerRepository.findAll()
    }
    fun getCustomerById(id: Long): Customer? {
        return customerRepository.findById(id).orElse(null)
    }
    fun saveCustomer(customer: Customer): Customer {
        return customerRepository.save(customer)
    }
    fun deleteCustomer(id: Long) {
        customerRepository.deleteById(id)
    }
}
