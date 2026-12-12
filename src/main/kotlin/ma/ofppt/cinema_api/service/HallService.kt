package ma.ofppt.cinema_api.service

import ma.ofppt.cinema_api.entity.Hall
import ma.ofppt.cinema_api.repository.HallRepository
import org.springframework.stereotype.Service

@Service
class HallService(
    private val hallRepository: HallRepository){
    fun getAllHalls(): List<Hall> {
        return hallRepository.findAll()
    }
    fun getHallById(id: Long): Hall? {
        return hallRepository.findById(id).orElse(null)
    }
    fun saveHall(hall: Hall): Hall {
        return hallRepository.save(hall)
    }
    fun deleteHall(id: Long) {
        hallRepository.deleteById(id)
    }
}
