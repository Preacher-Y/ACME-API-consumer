package com.acme.dto;

import lombok.Builder;

@Builder
public record OpeningTime(Integer day, String from, String to, String closedDuring) {
}
