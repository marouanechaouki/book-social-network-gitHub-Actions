package fr.cnam.booknetwork.Mappers;

import fr.cnam.booknetwork.dto.BookRequestDTO;
import fr.cnam.booknetwork.dto.BookResponseDTO;
import fr.cnam.booknetwork.dto.BorrowedBookResponseDTO;
import fr.cnam.booknetwork.entity.Book;
import fr.cnam.booknetwork.entity.BookTransactionHistory;
import fr.cnam.booknetwork.file.FileUtils;
import org.springframework.stereotype.Service;

@Service
public class BookMapper {

    public Book toBook(BookRequestDTO request) {
        return Book.builder()
                .id(request.id())
                .title(request.title())
                .author(request.authorName())
                .synopsis(request.synopsis())
                .archived(false)
                .shareable(request.shareable())
                .build();
    }
    public BookResponseDTO toBookResponse(Book book) {
        return BookResponseDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .authorName(book.getAuthor())
                .isbn(book.getIsbn())
                .synopsis(book.getSynopsis())
                .rate(book.getRate())
                .archived(book.isArchived())
                .shareable(book.isShareable())
                .owner(book.getOwner().fullName())
                .cover(FileUtils.readFileFromLocation(book.getBookCover()))
                .build();
    }


    public BorrowedBookResponseDTO toBorrowedBooksReponses(BookTransactionHistory history) {
        return BorrowedBookResponseDTO.builder()
                .id(history.getId())
                .title(history.getBook().getTitle())
                .authorName(history.getBook().getAuthor())
                .isbn(history.getBook().getIsbn())
                .rate(history.getBook().getRate())
                .returned(history.isReturned())
                .returnApproved(history.isReturned())
                .build();
    }
}































