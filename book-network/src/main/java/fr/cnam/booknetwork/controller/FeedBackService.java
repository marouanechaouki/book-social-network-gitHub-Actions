package fr.cnam.booknetwork.controller;

import fr.cnam.booknetwork.Mappers.FeedBackMapper;
import fr.cnam.booknetwork.dto.FeedBackResponseDTO;
import fr.cnam.booknetwork.common.PageResponse;
import fr.cnam.booknetwork.dto.FeedbackRequestDto;
import fr.cnam.booknetwork.entity.Book;
import fr.cnam.booknetwork.entity.Feedback;
import fr.cnam.booknetwork.exception.OperationNotPermittedException;
import fr.cnam.booknetwork.repositories.BookRepository;
import fr.cnam.booknetwork.repositories.FeedbackRepository;
import fr.cnam.booknetwork.user.User;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class FeedBackService {
    private final BookRepository bookRepository;
    private final FeedbackRepository feedbackRepository;
    private final FeedBackMapper feedBackMapper;

    public Integer save(FeedbackRequestDto request, Authentication connectedUser) {
        Book book = bookRepository.findById(request.booId())
                .orElseThrow(() -> new EntityNotFoundException("Book not found with the id: " + request.booId()));
        if((book.isArchived()|| !book.isShareable())){
            throw new OperationNotPermittedException("You cannot give a feedback for an archived book");
        }
        User user = (User) connectedUser.getPrincipal();
        if (!Objects.equals(book.getOwner().getId(), user.getId())) {
                throw new OperationNotPermittedException("You cannot give a feedback for your own  book");
        }
        Feedback feedback = feedBackMapper.toFeedback(request);
        return feedbackRepository.save(feedback).getId();
    }

    public PageResponse<FeedBackResponseDTO> findAllFeedBackByBook(Integer bookId, int page, int size, Authentication connectedUser) {
        Pageable pageable = PageRequest.of(page, size);
        User user = (User) connectedUser.getPrincipal();
        Page<Feedback> feedbacks = feedbackRepository.findAllByBookId( bookId, pageable);
        List<FeedBackResponseDTO> feedbackResponses = feedbacks.stream()
                .map(f -> feedBackMapper.toFeedbackResponse(f, user.getId()))
                .toList();
        return new PageResponse<>(feedbackResponses,
                                feedbacks.getNumber(),
                                feedbacks.getTotalPages(),
                                feedbacks.getSize(),
                                feedbacks.getNumberOfElements(),
                                feedbacks.isFirst(),
                                feedbacks.isLast());
    }
}





















