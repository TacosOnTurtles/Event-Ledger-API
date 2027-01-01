package com.tot.eventledger;

import java.util.Optional;
import javax.annotation.processing.Generated;

@Generated("com.palantir.conjure.java.services.UndertowServiceInterfaceGenerator")
public interface EventLedgerService {
    /**
     * Appends an event and assigns the next position in the stream. The Idempotency-Key is scoped to the stream.
     *
     * @apiNote {@code POST /api/streams/{streamId}/events}
     * @throws EventLedgerServerErrors.IdempotencyConflict
     */
    Event appendEvent(String idempotencyKey, StreamId streamId, AppendEventRequest request)
            throws EventLedgerServerErrors.IdempotencyConflict;

    /**
     * Retrieves an event by its unique identifier.
     *
     * @apiNote {@code GET /api/events/{eventId}}
     * @throws EventLedgerServerErrors.EventNotFound
     */
    Event getEvent(EventId eventId) throws EventLedgerServerErrors.EventNotFound;

    /**
     * Lists events in ascending position order. Use the returned nextPageToken to retrieve the next page.
     *
     * @apiNote {@code GET /api/streams/{streamId}/events}
     * @throws EventLedgerServerErrors.InvalidPageToken
     */
    EventPage listEvents(StreamId streamId, int pageSize, Optional<String> pageToken)
            throws EventLedgerServerErrors.InvalidPageToken;

    /**
     * Returns the latest position in a stream, or zero when it has no events.
     *
     * @apiNote {@code GET /api/streams/{streamId}/position}
     */
    StreamPosition getStreamPosition(StreamId streamId);
}
