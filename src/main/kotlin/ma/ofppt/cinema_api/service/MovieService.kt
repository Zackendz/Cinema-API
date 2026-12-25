package ma.ofppt.cinema_api.service

import ma.ofppt.cinema_api.entity.Movie
import ma.ofppt.cinema_api.repository.MovieRepository
import org.springframework.stereotype.Service

@Service
class MovieService(private val movieRepository: MovieRepository){
    fun getAllMovies():List<Movie>{
        return movieRepository.findAll()
    }
    fun getMovieById(id: Long):Movie?{
        return movieRepository.findById(id).orElse(null)
    }
    fun createMovie(movie:Movie):Movie{
        movie.id=null
        return movieRepository.save(movie)
    }
    fun updateMovie(id: Long,movie: Movie):Movie?{
        val existingmovie=movieRepository.findById(id).orElse(null)?:null
        movie.id=id
        return movieRepository.save(movie)
    }
    fun deleteMovie(id: Long): Boolean{
        val movie=movieRepository.findById(id).orElse(null)?:return false
        movieRepository.deleteById(id)
        return true
    }
}