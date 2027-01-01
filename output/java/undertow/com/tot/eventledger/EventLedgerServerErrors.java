package com.tot.eventledger;

import com.palantir.conjure.java.api.errors.CheckedServiceException;
import com.palantir.logsafe.Safe;
import com.palantir.logsafe.SafeArg;
import javax.annotation.Nullable;
import javax.annotation.processing.Generated;

@Generated("com.palantir.conjure.java.types.CheckedErrorGenerator")
public final class EventLedgerServerErrors {
    private EventLedgerServerErrors() {}

    public static EventNotFound eventNotFound(@Safe EventId eventId) {
        return new EventNotFound(eventId, null);
    }

    public static EventNotFound eventNotFound(@Safe EventId eventId, @Nullable Throwable cause) {
        return new EventNotFound(eventId, cause);
    }

    public static IdempotencyConflict idempotencyConflict(@Safe StreamId streamId) {
        return new IdempotencyConflict(streamId, null);
    }

    public static IdempotencyConflict idempotencyConflict(@Safe StreamId streamId, @Nullable Throwable cause) {
        return new IdempotencyConflict(streamId, cause);
    }

    public static InvalidPageToken invalidPageToken() {
        return new InvalidPageToken(null);
    }

    public static InvalidPageToken invalidPageToken(@Nullable Throwable cause) {
        return new InvalidPageToken(cause);
    }

    /**
     * Throws a {@link EventNotFound} when {@code shouldThrow} is true.
     *
     * @param shouldThrow Cause the method to throw when true
     * @param eventId
     */
    public static void throwIfEventNotFound(boolean shouldThrow, @Safe EventId eventId) throws EventNotFound {
        if (shouldThrow) {
            throw eventNotFound(eventId);
        }
    }

    /**
     * Throws a {@link IdempotencyConflict} when {@code shouldThrow} is true.
     *
     * @param shouldThrow Cause the method to throw when true
     * @param streamId
     */
    public static void throwIfIdempotencyConflict(boolean shouldThrow, @Safe StreamId streamId)
            throws IdempotencyConflict {
        if (shouldThrow) {
            throw idempotencyConflict(streamId);
        }
    }

    /**
     * Throws a {@link InvalidPageToken} when {@code shouldThrow} is true.
     *
     * @param shouldThrow Cause the method to throw when true
     */
    public static void throwIfInvalidPageToken(boolean shouldThrow) throws InvalidPageToken {
        if (shouldThrow) {
            throw invalidPageToken();
        }
    }

    public static final class EventNotFound extends CheckedServiceException {
        private EventNotFound(@Safe EventId eventId, @Nullable Throwable cause) {
            super(EventLedgerErrors.EVENT_NOT_FOUND, cause, SafeArg.of("eventId", eventId));
        }
    }

    public static final class IdempotencyConflict extends CheckedServiceException {
        private IdempotencyConflict(@Safe StreamId streamId, @Nullable Throwable cause) {
            super(EventLedgerErrors.IDEMPOTENCY_CONFLICT, cause, SafeArg.of("streamId", streamId));
        }
    }

    public static final class InvalidPageToken extends CheckedServiceException {
        private InvalidPageToken(@Nullable Throwable cause) {
            super(EventLedgerErrors.INVALID_PAGE_TOKEN, cause);
        }
    }
}
