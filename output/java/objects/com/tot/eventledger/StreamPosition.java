package com.tot.eventledger;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.errorprone.annotations.CheckReturnValue;
import com.palantir.conjure.java.lib.SafeLong;
import com.palantir.logsafe.Preconditions;
import com.palantir.logsafe.SafeArg;
import com.palantir.logsafe.exceptions.SafeIllegalArgumentException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.processing.Generated;

@JsonDeserialize(builder = StreamPosition.Builder.class)
@Generated("com.palantir.conjure.java.types.BeanGenerator")
public final class StreamPosition {
    private final StreamId streamId;

    private final SafeLong position;

    private int memoizedHashCode;

    private StreamPosition(StreamId streamId, SafeLong position) {
        validateFields(streamId, position);
        this.streamId = streamId;
        this.position = position;
    }

    @JsonProperty("streamId")
    public StreamId getStreamId() {
        return this.streamId;
    }

    @JsonProperty("position")
    public SafeLong getPosition() {
        return this.position;
    }

    @Override
    public boolean equals(@Nullable Object other) {
        return this == other || (other instanceof StreamPosition && equalTo((StreamPosition) other));
    }

    private boolean equalTo(StreamPosition other) {
        if (this.memoizedHashCode != 0
                && other.memoizedHashCode != 0
                && this.memoizedHashCode != other.memoizedHashCode) {
            return false;
        }
        return this.streamId.equals(other.streamId) && this.position.equals(other.position);
    }

    @Override
    public int hashCode() {
        int result = memoizedHashCode;
        if (result == 0) {
            int hash = 1;
            hash = 31 * hash + this.streamId.hashCode();
            hash = 31 * hash + this.position.hashCode();
            result = hash;
            memoizedHashCode = result;
        }
        return result;
    }

    @Override
    public String toString() {
        return "StreamPosition{streamId: " + streamId + ", position: " + position + '}';
    }

    public static StreamPosition of(StreamId streamId, SafeLong position) {
        return builder().streamId(streamId).position(position).build();
    }

    private static void validateFields(StreamId streamId, SafeLong position) {
        List<String> missingFields = null;
        missingFields = addFieldIfMissing(missingFields, streamId, "streamId");
        missingFields = addFieldIfMissing(missingFields, position, "position");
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

        private StreamId streamId;

        private SafeLong position;

        private Builder() {}

        public Builder from(StreamPosition other) {
            checkNotBuilt();
            streamId(other.getStreamId());
            position(other.getPosition());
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

        @CheckReturnValue
        public StreamPosition build() {
            checkNotBuilt();
            this._buildInvoked = true;
            return new StreamPosition(streamId, position);
        }

        private void checkNotBuilt() {
            Preconditions.checkState(!_buildInvoked, "Build has already been called");
        }
    }
}
