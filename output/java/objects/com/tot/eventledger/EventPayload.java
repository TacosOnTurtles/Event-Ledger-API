package com.tot.eventledger;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.palantir.logsafe.Preconditions;
import java.util.Collections;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.processing.Generated;

@Generated("com.palantir.conjure.java.types.AliasGenerator")
public final class EventPayload {
    private static final EventPayload EMPTY = new EventPayload();

    private final Map<String, Object> value;

    private int memoizedHashCode;

    private EventPayload(@Nonnull Map<String, Object> value) {
        this.value = Preconditions.checkNotNull(value, "value cannot be null");
    }

    private EventPayload() {
        this(Collections.emptyMap());
    }

    @JsonValue
    public Map<String, Object> get() {
        return value;
    }

    @Override
    public String toString() {
        return value.toString();
    }

    @Override
    public boolean equals(@Nullable Object other) {
        return this == other || (other instanceof EventPayload && equalTo((EventPayload) other));
    }

    private boolean equalTo(EventPayload other) {
        if (this.memoizedHashCode != 0
                && other.memoizedHashCode != 0
                && this.memoizedHashCode != other.memoizedHashCode) {
            return false;
        }
        return this.value.equals(other.value);
    }

    @Override
    public int hashCode() {
        int result = memoizedHashCode;
        if (result == 0) {
            result = this.value.hashCode();
            memoizedHashCode = result;
        }
        return result;
    }

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EventPayload of(@Nonnull Map<String, Object> value) {
        return new EventPayload(value);
    }

    public static EventPayload empty() {
        return EMPTY;
    }
}
