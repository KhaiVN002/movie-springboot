package com.movieapp.backend_springboot.repositories.movie;

import com.movieapp.backend_springboot.entities.movie.Person;
import com.movieapp.backend_springboot.repositories.movie.custom.CustomPersonRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Long>, CustomPersonRepository {

    long countByIdIn(List<Long> ids);

}
