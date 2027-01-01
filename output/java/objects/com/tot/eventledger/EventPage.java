package com.tot.eventledger;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.errorprone.annotations.CheckReturnValue;
import com.palantir.conjure.java.lib.internal.ConjureCollections;
import com.palantir.logsafe.Preconditions;
import com.palantir.logsafe.SafeArg;
import com.palantir.logsafe.exceptions.SafeIllegalArgumentException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.processing.Generated;

@JsonDeserialize(builder = EventPage.Builder.class)
@Generated("com.palantir.conjure.java.types.BeanGenerator")
public final class EventPage {
    private final List<Event> events;

    private final Optional<String> nextPageToken;

    private int memoizedHashCode;

    private EventPage(List<Event> events, Optional<String> nextPageToken) {
        validateFields(events, nextPageToken);
        this.events = ConjureCollections.unmodifiableList(events);
        this.nextPageToken = nextPageToken;
    }

    @JsonProperty("events")
    public List<Event> getEvents() {
        return this.events;
    }

    @JsonProperty("nextPageToken")
    public Optional<String> getNextPageToken() {
        return this.nextPageToken;
    }

    @Override
    public boolean equals(@Nullable Object other) {
        return this == other || (other instanceof EventPage && equalTo((EventPage) other));
    }

    private boolean equalTo(EventPage other) {
        if (this.memoizedHashCode != 0
                && other.memoizedHashCode != 0
                && this.memoizedHashCode != other.memoizedHashCode) {
            return false;
        }
        return this.events.equals(other.events) && this.nextPageToken.equals(other.nextPageToken);
    }

    @Override
    public int hashCode() {
        int result = memoizedHashCode;
        if (result == 0) {
            int hash = 1;
            hash = 31 * hash + this.events.hashCode();
            hash = 31 * hash + this.nextPageToken.hashCode();
            result = hash;
            memoizedHashCode = result;
        }
        return result;
    }

    @Override
    public String toString() {
        return "EventPage{events: " + events + ", nextPageToken: " + nextPageToken + '}';
    }

    public static EventPage of(List<Event> events, String nextPageToken) {
        return builder()
                .events(events)
                .nextPageToken(Optional.of(nextPageToken))
                .build();
    }

    private static void validateFields(List<Event> events, Optional<String> nextPageToken) {
        List<String> missingFields = null;
        missingFields = addFieldIfMissing(missingFields, events, "events");
        missingFields = addFieldIfMissing(missingFields, nextPageToken, "nextPageToken");
        if (missingFields != null) {
            throw new SafeIllegalArgumentException(
                    "Some required fields have not been set", SafeArg.of("missingFields", missingFields));
        }
    }

    private static List<String> addFieldIfMissing(List<String> prev, Object fieldValue, String fieldName) {
        List<String> missingFields = prev;
        if (fieldValue == null) {
            if (missingFields == null) {
                missingFields = new ArrayList<>(2);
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

        private List<Event> events = ConjureCollections.newList();

        private Optional<String> nextPageToken = Optional.empty();

        private Builder() {}

        public Builder from(EventPage other) {
            checkNotBuilt();
            events(other.getEvents());
            nextPageToken(other.getNextPageToken());
            return this;
        }

        @JsonSetter(value = "events", nulls = Nulls.SKIP)
        public Builder events(@Nonnull Iterable<Event> events) {
            checkNotBuilt();
            this.events = ConjureCollections.newList(Preconditions.checkNotNull(events, "events cannot be null"));
            return this;
        }

        public Builder addAllEvents(@Nonnull Iterable<Event> events) {
            checkNotBuilt();
            ConjureCollections.addAll(this.events, Preconditions.checkNotNull(events, "events cannot be null"));
            return this;
        }

        public Builder events(Event events) {
            checkNotBuilt();
            this.events.add(events);
            return this;
        }

        @JsonSetter(value = "nextPageToken", nulls = Nulls.SKIP)
        public Builder nextPageToken(@Nonnull Optional<String> nextPageToken) {
            checkNotBuilt();
            this.nextPageToken = Preconditions.checkNotNull(nextPageToken, "nextPageToken cannot be null");
            return this;
        }

        public Builder nextPageToken(@Nonnull String nextPageToken) {
            checkNotBuilt();
            this.nextPageToken = Optional.of(Preconditions.checkNotNull(nextPageToken, "nextPageToken cannot be null"));
            return this;
        }

        @CheckReturnValue
        public EventPage build() {
            checkNotBuilt();
            this._buildInvoked = true;
            return new EventPage(events, nextPageToken);
        }

        private void checkNotBuilt() {
            Preconditions.checkState(!_buildInvoked, "Build has already been called");
        }
    }
}
