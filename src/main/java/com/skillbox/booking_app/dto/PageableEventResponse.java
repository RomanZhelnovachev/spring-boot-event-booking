package com.skillbox.booking_app.dto;

import java.util.List;

public record PageableEventResponse(List<EventDto> content,
                                    long totalElements,
                                    int totalPages,
                                    int size,
                                    int number,
                                    boolean first,
                                    boolean last,
                                    boolean empty) {
}
