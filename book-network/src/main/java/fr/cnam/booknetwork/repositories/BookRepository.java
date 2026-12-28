package fr.cnam.booknetwork.repositories;

import fr.cnam.booknetwork.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

public interface BookRepository extends JpaRepository<Book, Integer>, JpaSpecificationExecutor<Book> {
    @Query("""
           SELECT book
           FROM Book book 
           WHERE book.archived = false 
           AND book.shareable = true 
           AND book.owner.id != :userId
    """)
    Page<Book> findAllDisplayableBooks(Pageable pageable, Integer userId);

}
