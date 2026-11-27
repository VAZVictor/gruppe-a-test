package at.htl.lostfound.model;

import jakarta.validation.constraints.NotBlank;

public record ClaimRequest(@NotBlank String owner) {
}