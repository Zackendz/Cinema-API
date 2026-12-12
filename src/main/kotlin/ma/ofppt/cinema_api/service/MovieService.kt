package ma.ofppt.cinema_api.service

import ma.ofppt.cinema_api.entity.Movie
import ma.ofppt.cinema_api.repository.MovieRepository
import org.springframework.stereotype.Service

@Service
class MovieService(
    private val movieRepository: MovieRepository){
    fun getAllMovies(): List<Movie> {
        return movieRepository.findAll()
    }
    fun getMovieById(id: Long): Movie? {
        return movieRepository.findById(id).orElse(null)
    }
    fun saveMovie(movie: Movie): Movie {
        return movieRepository.save(movie)
    }
    fun deleteMovie(id: Long) {
        movieRepository.deleteById(id)
    }
}
