package com.tot.eventledger;

import com.palantir.conjure.java.api.errors.ErrorType;
import com.palantir.conjure.java.api.errors.RemoteException;
import com.palantir.logsafe.Preconditions;
import javax.annotation.processing.Generated;

@Generated("com.palantir.conjure.java.types.ErrorGenerator")
public final class EventLedgerErrors {
    public static final ErrorType EVENT_NOT_FOUND =
            ErrorType.create(ErrorType.Code.NOT_FOUND, "EventLedger:EventNotFound");

    public static final ErrorType IDEMPOTENCY_CONFLICT =
            ErrorType.create(ErrorType.Code.CONFLICT, "EventLedger:IdempotencyConflict");

    public static final ErrorType INVALID_PAGE_TOKEN =
            ErrorType.create(ErrorType.Code.INVALID_ARGUMENT, "EventLedger:InvalidPageToken");

    private EventLedgerErrors() {}

    /** Returns true if the {@link RemoteException} is named EventLedger:EventNotFound */
    public static boolean isEventNotFound(RemoteException remoteException) {
        Preconditions.checkNotNull(remoteException, "remote exception must not be null");
        return EVENT_NOT_FOUND.name().equals(remoteException.getError().errorName());
    }

    /** Returns true if the {@link RemoteException} is named EventLedger:IdempotencyConflict */
    public static boolean isIdempotencyConflict(RemoteException remoteException) {
        Preconditions.checkNotNull(remoteException, "remote exception must not be null");
        return IDEMPOTENCY_CONFLICT.name().equals(remoteException.getError().errorName());
    }

    /** Returns true if the {@link RemoteException} is named EventLedger:InvalidPageToken */
    public static boolean isInvalidPageToken(RemoteException remoteException) {
        Preconditions.checkNotNull(remoteException, "remote exception must not be null");
        return INVALID_PAGE_TOKEN.name().equals(remoteException.getError().errorName());
    }
}
