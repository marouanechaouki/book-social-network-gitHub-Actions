package fr.cnam.booknetwork.auth;

import lombok.*;

@Getter
@Setter
@Builder
public class AuthenticationResponse {

    private String token;
}
