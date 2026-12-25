package ma.ofppt.cinema_api.controller

import ma.ofppt.cinema_api.entity.Movie
import ma.ofppt.cinema_api.service.MovieService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/movies")
class MovieController(
    private val movieService: MovieService
) {
    @GetMapping
    fun getAll(): ResponseEntity<List<Movie>> {
        return ResponseEntity.ok(movieService.getAllMovies())
    }
    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Movie> {
        val movie = movieService.getMovieById(id)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(movie)
    }
    @PostMapping
    fun create(@RequestBody movie: Movie): ResponseEntity<Movie> {
        val saved = movieService.createMovie(movie)
        return ResponseEntity.status(HttpStatus.CREATED).body(saved)
    }
    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody movie: Movie
    ): ResponseEntity<Movie> {
        val updated = movieService.updateMovie(id, movie)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(updated)
    }
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        return if (movieService.deleteMovie(id)) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}