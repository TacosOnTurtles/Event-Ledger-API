package com.tot.eventledger;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.palantir.logsafe.Preconditions;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.processing.Generated;

@Generated("com.palantir.conjure.java.types.AliasGenerator")
public final class EventId {
    private final UUID value;

    private EventId(@Nonnull UUID value) {
        this.value = Preconditions.checkNotNull(value, "value cannot be null");
    }

    @JsonValue
    public UUID get() {
        return value;
    }

    @Override
    public String toString() {
        return value.toString();
    }

    @Override
    public boolean equals(@Nullable Object other) {
        return this == other || (other instanceof EventId && equalTo((EventId) other));
    }

    private boolean equalTo(EventId other) {
        return this.value.equals(other.value);
    }

    @Override
    public int hashCode() {
        return this.value.hashCode();
    }

    public static EventId valueOf(String value) {
        return of(UUID.fromString(value));
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EventId of(@Nonnull UUID value) {
        return new EventId(value);
    }
}
