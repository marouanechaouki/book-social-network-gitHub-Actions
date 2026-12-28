package fr.cnam.booknetwork.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FeedBackResponseDTO {
    private Double note;
    private String comment;
    private boolean ownFeedback;

}
