package com.tot.eventledger;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.google.errorprone.annotations.CheckReturnValue;
import com.palantir.logsafe.Preconditions;
import com.palantir.logsafe.SafeArg;
import com.palantir.logsafe.exceptions.SafeIllegalArgumentException;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.annotation.processing.Generated;

@JsonDeserialize(builder = AppendEventRequest.Builder.class)
@Generated("com.palantir.conjure.java.types.BeanGenerator")
public final class AppendEventRequest {
    private final EventPayload payload;

    private AppendEventRequest(EventPayload payload) {
        validateFields(payload);
        this.payload = payload;
    }

    @JsonProperty("payload")
    public EventPayload getPayload() {
        return this.payload;
    }

    @Override
    public boolean equals(@Nullable Object other) {
        return this == other || (other instanceof AppendEventRequest && equalTo((AppendEventRequest) other));
    }

    private boolean equalTo(AppendEventRequest other) {
        return this.payload.equals(other.payload);
    }

    @Override
    public int hashCode() {
        return this.payload.hashCode();
    }

    @Override
    public String toString() {
        return "AppendEventRequest{payload: " + payload + '}';
    }

    public static AppendEventRequest of(EventPayload payload) {
        return builder().payload(payload).build();
    }

    private static void validateFields(EventPayload payload) {
        List<String> missingFields = null;
        missingFields = addFieldIfMissing(missingFields, payload, "payload");
        if (missingFields != null) {
            throw new SafeIllegalArgumentException(
                    "Some required fields have not been set", SafeArg.of("missingFields", missingFields));
        }
    }

    private static List<String> addFieldIfMissing(List<String> prev, Object fieldValue, String fieldName) {
        List<String> missingFields = prev;
        if (fieldValue == null) {
            if (missingFields == null) {
                missingFields = new ArrayList<>(1);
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

        private EventPayload payload = EventPayload.empty();

        private Builder() {}

        public Builder from(AppendEventRequest other) {
            checkNotBuilt();
            payload(other.getPayload());
            return this;
        }

        @JsonSetter(value = "payload", nulls = Nulls.AS_EMPTY)
        public Builder payload(@Nonnull EventPayload payload) {
            checkNotBuilt();
            this.payload = Preconditions.checkNotNull(payload, "payload cannot be null");
            return this;
        }

        @CheckReturnValue
        public AppendEventRequest build() {
            checkNotBuilt();
            this._buildInvoked = true;
            return new AppendEventRequest(payload);
        }

        private void checkNotBuilt() {
            Preconditions.checkState(!_buildInvoked, "Build has already been called");
        }
    }
}
