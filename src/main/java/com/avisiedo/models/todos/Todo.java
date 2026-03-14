package com.avisiedo.api.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.UUID;

public record Todo (
    UUID id,

    @JsonProperty("created_at")
    OffsetDateTime createdAt,

    @JsonProperty("updated_at")
    OffsetDateTime updatedAt,

    String title,
    String body,
    State state
) {
    public enum State {
        pending, done
    }

    public static Todo createNew(String title, String body) {
        OffsetDateTime now = OffsetDateTime.now();
        return new Todo(UUID.randomUUID(), now, now, title, body, State.pending);
    }
}
