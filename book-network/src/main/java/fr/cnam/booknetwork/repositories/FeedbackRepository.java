package fr.cnam.booknetwork.repositories;

import fr.cnam.booknetwork.entity.Feedback;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {
    @Query("""
    SELECT Feedback 
    FROM Feedback feedback
    WHERE feedback.book.id =:bookId
    """)
    Page<Feedback> findAllByBookId(Integer bookId, Pageable pageable);
}
