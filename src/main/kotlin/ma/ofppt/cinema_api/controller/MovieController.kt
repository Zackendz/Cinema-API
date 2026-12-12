package ma.ofppt.cinema_api.controller

import ma.ofppt.cinema_api.entity.Movie
import ma.ofppt.cinema_api.service.MovieService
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
@RequestMapping("/api/movies")
class MovieController(
    private val movieService: MovieService
) {
    @GetMapping
    fun getAllMovies(): List<Movie> {
        return movieService.getAllMovies()
    }
    @GetMapping("/{id}")
    fun getMovieById(@PathVariable id: Long): ResponseEntity<Movie> {
        val movie = movieService.getMovieById(id)
        return if (movie != null) {
            ResponseEntity.ok(movie)
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @PostMapping
    fun saveMovie(@RequestBody movie: Movie): ResponseEntity<Movie> {
        val savedMovie = movieService.saveMovie(movie)
        return ResponseEntity.status(201).body(savedMovie)
    }
    @PutMapping("/{id}")
    fun updateMovie(
        @PathVariable id: Long,
        @RequestBody movie: Movie
    ): ResponseEntity<Movie> {
        val existingMovie = movieService.getMovieById(id)
        return if (existingMovie != null) {
            movie.id = id
            ResponseEntity.ok(movieService.saveMovie(movie))
        } else {
            ResponseEntity.notFound().build()
        }
    }
    @DeleteMapping("/{id}")
    fun deleteMovie(@PathVariable id: Long): ResponseEntity<Void> {
        val existingMovie = movieService.getMovieById(id)
        return if (existingMovie != null) {
            movieService.deleteMovie(id)
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}
