package ma.ofppt.cinema_api.service

import ma.ofppt.cinema_api.entity.Customer
import ma.ofppt.cinema_api.repository.CustomerRepository
import org.springframework.stereotype.Service

@Service
class   CustomerService(
    private val customerRepository: CustomerRepository){
    fun getAllCustomers(): List<Customer> {
        return customerRepository.findAll()
    }
    fun getCustomerById(id: Long): Customer? {
        return customerRepository.findById(id).orElse(null)
    }
    fun createCustomer(customer: Customer): Customer {
        customer.id = null
        return customerRepository.save(customer)
    }
    fun updateCustomer(id:Long,customer:Customer):Customer?{
        val existingCustomer=customerRepository.findById(id).orElse(null)?:return null
        customer.id=id
        return customerRepository.save(customer)
    }
    fun deleteCustomer(id: Long): Boolean {
        val customer = customerRepository.findById(id).orElse(null) ?: return false
        customerRepository.deleteById(id)
    return true
    }
}
