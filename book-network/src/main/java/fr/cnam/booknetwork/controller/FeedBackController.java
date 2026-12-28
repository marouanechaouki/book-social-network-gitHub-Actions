package fr.cnam.booknetwork.controller;

import fr.cnam.booknetwork.dto.FeedBackResponseDTO;
import fr.cnam.booknetwork.common.PageResponse;
import fr.cnam.booknetwork.dto.FeedbackRequestDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("feedbacks")
@Tag(name= "FeedBack")
public class FeedBackController {

    private final FeedBackService service;

    @PostMapping
    private ResponseEntity<Integer> saveFeedback(@Valid @RequestBody FeedbackRequestDto request,
                                            Authentication connecteduser
    ) {
        return ResponseEntity.ok(service.save(request, connecteduser));
    }

    @GetMapping ("/book/{book-id}")
    public ResponseEntity<PageResponse<FeedBackResponseDTO>> findAllFeedBackByBook(
            @PathVariable("book-id") Integer bookId,
            @RequestParam(name = "page", defaultValue = "0", required = false) int page,
            @RequestParam(name = "size", defaultValue = "5", required = false) int size,
            Authentication connectedUser
    ){
        return ResponseEntity.ok(service.findAllFeedBackByBook(bookId, page, size, connectedUser));
    }

}
