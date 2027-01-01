import { IAppendEventRequest } from "./appendEventRequest";
import { IEvent } from "./event";
import type { IEventNotFound } from "./eventNotFound";
import { IEventPage } from "./eventPage";
import type { IIdempotencyConflict } from "./idempotencyConflict";
import type { IInvalidPageToken } from "./invalidPageToken";
import { IStreamPosition } from "./streamPosition";
import type { IHttpApiBridge } from "conjure-client";

/** Constant reference to `undefined` that we expect to get minified and therefore reduce total code size */
const __undefined: undefined = undefined;

export interface IEventLedgerService {
    /**
     * Appends an event and assigns the next position in the stream. The Idempotency-Key is scoped to the stream.
     * @throws {IIdempotencyConflict}
     */
    appendEvent(streamId: string, idempotencyKey: string, request: IAppendEventRequest): Promise<IEvent>;
    /**
     * Retrieves an event by its unique identifier.
     * @throws {IEventNotFound}
     */
    getEvent(eventId: string): Promise<IEvent>;
    /**
     * Lists events in ascending position order. Use the returned nextPageToken to retrieve the next page.
     * @throws {IInvalidPageToken}
     */
    listEvents(streamId: string, pageSize: number, pageToken?: string | null): Promise<IEventPage>;
    /** Returns the latest position in a stream, or zero when it has no events. */
    getStreamPosition(streamId: string): Promise<IStreamPosition>;
}

export class EventLedgerService implements IEventLedgerService {
    constructor(private bridge: IHttpApiBridge) {
    }

    /**
     * Appends an event and assigns the next position in the stream. The Idempotency-Key is scoped to the stream.
     * @throws {IIdempotencyConflict}
     */
    public appendEvent(streamId: string, idempotencyKey: string, request: IAppendEventRequest): Promise<IEvent> {
        return this.bridge.call<IEvent>(
            "EventLedgerService",
            "appendEvent",
            "POST",
            "/api/streams/{streamId}/events",
            request,
            {
                "Idempotency-Key": idempotencyKey,
            },
            __undefined,
            [
                streamId,
            ],
            __undefined,
            __undefined
        );
    }

    /**
     * Retrieves an event by its unique identifier.
     * @throws {IEventNotFound}
     */
    public getEvent(eventId: string): Promise<IEvent> {
        return this.bridge.call<IEvent>(
            "EventLedgerService",
            "getEvent",
            "GET",
            "/api/events/{eventId}",
            __undefined,
            __undefined,
            __undefined,
            [
                eventId,
            ],
            __undefined,
            __undefined
        );
    }

    /**
     * Lists events in ascending position order. Use the returned nextPageToken to retrieve the next page.
     * @throws {IInvalidPageToken}
     */
    public listEvents(streamId: string, pageSize: number, pageToken?: string | null): Promise<IEventPage> {
        return this.bridge.call<IEventPage>(
            "EventLedgerService",
            "listEvents",
            "GET",
            "/api/streams/{streamId}/events",
            __undefined,
            __undefined,
            {
                "pageSize": pageSize,
                "pageToken": pageToken,
            },
            [
                streamId,
            ],
            __undefined,
            __undefined
        );
    }

    /** Returns the latest position in a stream, or zero when it has no events. */
    public getStreamPosition(streamId: string): Promise<IStreamPosition> {
        return this.bridge.call<IStreamPosition>(
            "EventLedgerService",
            "getStreamPosition",
            "GET",
            "/api/streams/{streamId}/position",
            __undefined,
            __undefined,
            __undefined,
            [
                streamId,
            ],
            __undefined,
            __undefined
        );
    }
}
