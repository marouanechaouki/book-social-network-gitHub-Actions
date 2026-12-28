package fr.cnam.booknetwork.Mappers;

import fr.cnam.booknetwork.dto.FeedBackResponseDTO;
import fr.cnam.booknetwork.dto.FeedbackRequestDto;
import fr.cnam.booknetwork.entity.Book;
import fr.cnam.booknetwork.entity.Feedback;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class FeedBackMapper {

    public Feedback toFeedback(FeedbackRequestDto request) {
        return Feedback.builder()
                .note(request.note())
                .comment(request.comment())
                .book(Book.builder()
                        .id(request.booId())
                        .shareable(false)
                        .archived(false)
                        .build())
                .build();
    }

    public FeedBackResponseDTO toFeedbackResponse(Feedback feedback, Integer id) {
        return FeedBackResponseDTO.builder()
                .note(feedback.getNote())
                .comment(feedback.getComment())
                .ownFeedback(Objects.equals(feedback.getCreatedBy(), id))
                .build();
    }
}
