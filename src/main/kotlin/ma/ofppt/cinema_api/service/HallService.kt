package ma.ofppt.cinema_api.service

import ma.ofppt.cinema_api.entity.Hall
import ma.ofppt.cinema_api.repository.HallRepository
import org.springframework.stereotype.Service

@Service
class HallService(private val HallRepo: HallRepository){
    fun getAllHalls():List<Hall> {
        return HallRepo.findAll()
    }
    fun getHallById(id:Long):Hall?{
        return HallRepo.findById(id).orElse(null)
    }
    fun createHall(hall:Hall):Hall{
        hall.id=null
        return HallRepo.save(hall)
    }
    fun updateHall(id: Long,hall:Hall): Hall?{
        val existinghall=HallRepo.findById(id).orElse(null)?:false
        hall.id=id
        return HallRepo.save(hall)
    }
    fun deleteHall(id: Long): Boolean{
        val hall=HallRepo.findById(id).orElse(null)?:false
        HallRepo.deleteById(id)
        return true
    }
}