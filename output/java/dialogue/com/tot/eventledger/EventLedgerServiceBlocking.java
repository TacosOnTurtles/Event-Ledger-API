package com.tot.eventledger;

import com.palantir.conjure.java.lib.internal.ClientEndpoint;
import com.palantir.dialogue.Channel;
import com.palantir.dialogue.ConjureRuntime;
import com.palantir.dialogue.Deserializer;
import com.palantir.dialogue.DialogueService;
import com.palantir.dialogue.DialogueServiceFactory;
import com.palantir.dialogue.Endpoint;
import com.palantir.dialogue.EndpointChannel;
import com.palantir.dialogue.EndpointChannelFactory;
import com.palantir.dialogue.PlainSerDe;
import com.palantir.dialogue.Request;
import com.palantir.dialogue.Serializer;
import com.palantir.dialogue.TypeMarker;
import java.lang.Override;
import java.lang.String;
import java.util.Optional;
import javax.annotation.processing.Generated;

@Generated("com.palantir.conjure.java.services.dialogue.DialogueInterfaceGenerator")
@DialogueService(EventLedgerServiceBlocking.Factory.class)
public interface EventLedgerServiceBlocking {
    /**
     * Appends an event and assigns the next position in the stream. The Idempotency-Key is scoped to the stream.
     *
     * @apiNote {@code POST /api/streams/{streamId}/events}
     */
    @ClientEndpoint(method = "POST", path = "/api/streams/{streamId}/events")
    Event appendEvent(String idempotencyKey, StreamId streamId, AppendEventRequest request);

    /**
     * Retrieves an event by its unique identifier.
     *
     * @apiNote {@code GET /api/events/{eventId}}
     */
    @ClientEndpoint(method = "GET", path = "/api/events/{eventId}")
    Event getEvent(EventId eventId);

    /**
     * Lists events in ascending position order. Use the returned nextPageToken to retrieve the next page.
     *
     * @apiNote {@code GET /api/streams/{streamId}/events}
     */
    @ClientEndpoint(method = "GET", path = "/api/streams/{streamId}/events")
    EventPage listEvents(StreamId streamId, int pageSize, Optional<String> pageToken);

    /**
     * Returns the latest position in a stream, or zero when it has no events.
     *
     * @apiNote {@code GET /api/streams/{streamId}/position}
     */
    @ClientEndpoint(method = "GET", path = "/api/streams/{streamId}/position")
    StreamPosition getStreamPosition(StreamId streamId);

    /** Creates a synchronous/blocking client for a EventLedgerService service. */
    static EventLedgerServiceBlocking of(EndpointChannelFactory _endpointChannelFactory, ConjureRuntime _runtime) {
        return new EventLedgerServiceBlocking() {
            private final PlainSerDe _plainSerDe = _runtime.plainSerDe();

            private final Serializer<AppendEventRequest> appendEventSerializer =
                    _runtime.bodySerDe().serializer(new TypeMarker<AppendEventRequest>() {});

            private final EndpointChannel appendEventChannel =
                    _endpointChannelFactory.endpoint(DialogueEventLedgerEndpoints.appendEvent);

            private final Deserializer<Event> appendEventDeserializer =
                    _runtime.bodySerDe().deserializer(new TypeMarker<Event>() {});

            private final EndpointChannel getEventChannel =
                    _endpointChannelFactory.endpoint(DialogueEventLedgerEndpoints.getEvent);

            private final Deserializer<Event> getEventDeserializer =
                    _runtime.bodySerDe().deserializer(new TypeMarker<Event>() {});

            private final EndpointChannel listEventsChannel =
                    _endpointChannelFactory.endpoint(DialogueEventLedgerEndpoints.listEvents);

            private final Deserializer<EventPage> listEventsDeserializer =
                    _runtime.bodySerDe().deserializer(new TypeMarker<EventPage>() {});

            private final EndpointChannel getStreamPositionChannel =
                    _endpointChannelFactory.endpoint(DialogueEventLedgerEndpoints.getStreamPosition);

            private final Deserializer<StreamPosition> getStreamPositionDeserializer =
                    _runtime.bodySerDe().deserializer(new TypeMarker<StreamPosition>() {});

            @Override
            public Event appendEvent(String idempotencyKey, StreamId streamId, AppendEventRequest request) {
                Request.Builder _request = Request.builder();
                _request.putPathParams("streamId", _plainSerDe.serializeString(streamId.get()));
                _request.putHeaderParams("Idempotency-Key", _plainSerDe.serializeString(idempotencyKey));
                _request.body(appendEventSerializer.serialize(request));
                return _runtime.clients().callBlocking(appendEventChannel, _request.build(), appendEventDeserializer);
            }

            @Override
            public Event getEvent(EventId eventId) {
                Request.Builder _request = Request.builder();
                _request.putPathParams("eventId", _plainSerDe.serializeUuid(eventId.get()));
                return _runtime.clients().callBlocking(getEventChannel, _request.build(), getEventDeserializer);
            }

            @Override
            public EventPage listEvents(StreamId streamId, int pageSize, Optional<String> pageToken) {
                Request.Builder _request = Request.builder();
                _request.putPathParams("streamId", _plainSerDe.serializeString(streamId.get()));
                _request.putQueryParams("pageSize", _plainSerDe.serializeInteger(pageSize));
                if (pageToken.isPresent()) {
                    _request.putQueryParams("pageToken", _plainSerDe.serializeString(pageToken.get()));
                }
                return _runtime.clients().callBlocking(listEventsChannel, _request.build(), listEventsDeserializer);
            }

            @Override
            public StreamPosition getStreamPosition(StreamId streamId) {
                Request.Builder _request = Request.builder();
                _request.putPathParams("streamId", _plainSerDe.serializeString(streamId.get()));
                return _runtime.clients()
                        .callBlocking(getStreamPositionChannel, _request.build(), getStreamPositionDeserializer);
            }

            @Override
            public String toString() {
                return "EventLedgerServiceBlocking{_endpointChannelFactory=" + _endpointChannelFactory + ", runtime="
                        + _runtime + '}';
            }
        };
    }

    /** Creates an asynchronous/non-blocking client for a EventLedgerService service. */
    static EventLedgerServiceBlocking of(Channel _channel, ConjureRuntime _runtime) {
        if (_channel instanceof EndpointChannelFactory) {
            return of((EndpointChannelFactory) _channel, _runtime);
        }
        return of(
                new EndpointChannelFactory() {
                    @Override
                    public EndpointChannel endpoint(Endpoint endpoint) {
                        return _runtime.clients().bind(_channel, endpoint);
                    }
                },
                _runtime);
    }

    final class Factory implements DialogueServiceFactory<EventLedgerServiceBlocking> {
        @Override
        public EventLedgerServiceBlocking create(
                EndpointChannelFactory endpointChannelFactory, ConjureRuntime runtime) {
            return EventLedgerServiceBlocking.of(endpointChannelFactory, runtime);
        }
    }
}
