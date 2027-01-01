package com.tot.eventledger;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.errorprone.annotations.CheckReturnValue;
import com.palantir.conjure.java.lib.SafeLong;
import com.palantir.logsafe.Preconditions;
import com.palantir.logsafe.SafeArg;
import com.palantir.logsafe.exceptions.SafeIllegalArgumentException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.processing.Generated;

@JsonDeserialize(builder = Event.Builder.class)
@Generated("com.palantir.conjure.java.types.BeanGenerator")
public final class Event {
    private final EventId eventId;

    private final StreamId streamId;

    private final SafeLong position;

    private final EventPayload payload;

    private final OffsetDateTime createdAt;

    private int memoizedHashCode;

    private Event(
            EventId eventId, StreamId streamId, SafeLong position, EventPayload payload, OffsetDateTime createdAt) {
        validateFields(eventId, streamId, position, payload, createdAt);
        this.eventId = eventId;
        this.streamId = streamId;
        this.position = position;
        this.payload = payload;
        this.createdAt = createdAt;
    }

    @JsonProperty("eventId")
    public EventId getEventId() {
        return this.eventId;
    }

    @JsonProperty("streamId")
    public StreamId getStreamId() {
        return this.streamId;
    }

    @JsonProperty("position")
    public SafeLong getPosition() {
        return this.position;
    }

    @JsonProperty("payload")
    public EventPayload getPayload() {
        return this.payload;
    }

    @JsonProperty("createdAt")
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    @Override
    public boolean equals(@Nullable Object other) {
        return this == other || (other instanceof Event && equalTo((Event) other));
    }

    private boolean equalTo(Event other) {
        if (this.memoizedHashCode != 0
                && other.memoizedHashCode != 0
                && this.memoizedHashCode != other.memoizedHashCode) {
            return false;
        }
        return this.eventId.equals(other.eventId)
                && this.streamId.equals(other.streamId)
                && this.position.equals(other.position)
                && this.payload.equals(other.payload)
                && this.createdAt.isEqual(other.createdAt);
    }

    @Override
    public int hashCode() {
        int result = memoizedHashCode;
        if (result == 0) {
            int hash = 1;
            hash = 31 * hash + this.eventId.hashCode();
            hash = 31 * hash + this.streamId.hashCode();
            hash = 31 * hash + this.position.hashCode();
            hash = 31 * hash + this.payload.hashCode();
            hash = 31 * hash + this.createdAt.toInstant().hashCode();
            result = hash;
            memoizedHashCode = result;
        }
        return result;
    }

    @Override
    public String toString() {
        return "Event{eventId: " + eventId + ", streamId: " + streamId + ", position: " + position + ", payload: "
                + payload + ", createdAt: " + createdAt + '}';
    }

    private static void validateFields(
            EventId eventId, StreamId streamId, SafeLong position, EventPayload payload, OffsetDateTime createdAt) {
        List<String> missingFields = null;
        missingFields = addFieldIfMissing(missingFields, eventId, "eventId");
        missingFields = addFieldIfMissing(missingFields, streamId, "streamId");
        missingFields = addFieldIfMissing(missingFields, position, "position");
        missingFields = addFieldIfMissing(missingFields, payload, "payload");
        missingFields = addFieldIfMissing(missingFields, createdAt, "createdAt");
        if (missingFields != null) {
            throw new SafeIllegalArgumentException(
                    "Some required fields have not been set", SafeArg.of("missingFields", missingFields));
        }
    }

    private static List<String> addFieldIfMissing(List<String> prev, Object fieldValue, String fieldName) {
        List<String> missingFields = prev;
        if (fieldValue == null) {
            if (missingFields == null) {
                missingFields = new ArrayList<>(5);
            }
            missingFields.add(fieldName);
        }
        return missingFields;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Generated("com.palantir.conjure.java.types.BeanBuilderGenerator")
    public static final class Builder {
        boolean _buildInvoked;

        private EventId eventId;

        private StreamId streamId;

        private SafeLong position;

        private EventPayload payload = EventPayload.empty();

        private OffsetDateTime createdAt;

        private Builder() {}

        public Builder from(Event other) {
            checkNotBuilt();
            eventId(other.getEventId());
            streamId(other.getStreamId());
            position(other.getPosition());
            payload(other.getPayload());
            createdAt(other.getCreatedAt());
            return this;
        }

        @JsonSetter("eventId")
        public Builder eventId(@Nonnull EventId eventId) {
            checkNotBuilt();
            this.eventId = Preconditions.checkNotNull(eventId, "eventId cannot be null");
            return this;
        }

        @JsonSetter("streamId")
        public Builder streamId(@Nonnull StreamId streamId) {
            checkNotBuilt();
            this.streamId = Preconditions.checkNotNull(streamId, "streamId cannot be null");
            return this;
        }

        @JsonSetter("position")
        public Builder position(@Nonnull SafeLong position) {
            checkNotBuilt();
            this.position = Preconditions.checkNotNull(position, "position cannot be null");
            return this;
        }

        @JsonSetter(value = "payload", nulls = Nulls.AS_EMPTY)
        public Builder payload(@Nonnull EventPayload payload) {
            checkNotBuilt();
            this.payload = Preconditions.checkNotNull(payload, "payload cannot be null");
            return this;
        }

        @JsonSetter("createdAt")
        public Builder createdAt(@Nonnull OffsetDateTime createdAt) {
            checkNotBuilt();
            this.createdAt = Preconditions.checkNotNull(createdAt, "createdAt cannot be null");
            return this;
        }

        @CheckReturnValue
        public Event build() {
            checkNotBuilt();
            this._buildInvoked = true;
            return new Event(eventId, streamId, position, payload, createdAt);
        }

        private void checkNotBuilt() {
            Preconditions.checkState(!_buildInvoked, "Build has already been called");
        }
    }
}
