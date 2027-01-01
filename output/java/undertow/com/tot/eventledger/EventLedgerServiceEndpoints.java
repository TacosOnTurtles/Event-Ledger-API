package com.tot.eventledger;

import com.google.common.collect.ImmutableList;
import com.palantir.conjure.java.undertow.lib.Deserializer;
import com.palantir.conjure.java.undertow.lib.Endpoint;
import com.palantir.conjure.java.undertow.lib.Serializer;
import com.palantir.conjure.java.undertow.lib.TypeMarker;
import com.palantir.conjure.java.undertow.lib.UndertowRuntime;
import com.palantir.conjure.java.undertow.lib.UndertowService;
import io.undertow.server.HttpHandler;
import io.undertow.server.HttpServerExchange;
import io.undertow.util.HeaderMap;
import io.undertow.util.HttpString;
import io.undertow.util.Methods;
import io.undertow.util.PathTemplateMatch;
import java.io.IOException;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.processing.Generated;

@Generated("com.palantir.conjure.java.services.UndertowServiceHandlerGenerator")
public final class EventLedgerServiceEndpoints implements UndertowService {
    private final EventLedgerService delegate;

    private EventLedgerServiceEndpoints(EventLedgerService delegate) {
        this.delegate = delegate;
    }

    public static UndertowService of(EventLedgerService delegate) {
        return new EventLedgerServiceEndpoints(delegate);
    }

    @Override
    public List<Endpoint> endpoints(UndertowRuntime runtime) {
        return ImmutableList.of(
                new AppendEventEndpoint(runtime, delegate),
                new GetEventEndpoint(runtime, delegate),
                new ListEventsEndpoint(runtime, delegate),
                new GetStreamPositionEndpoint(runtime, delegate));
    }

    private static final class AppendEventEndpoint implements HttpHandler, Endpoint {
        private final UndertowRuntime runtime;

        private final EventLedgerService delegate;

        private final Deserializer<AppendEventRequest> deserializer;

        private final Serializer<Event> serializer;

        AppendEventEndpoint(UndertowRuntime runtime, EventLedgerService delegate) {
            this.runtime = runtime;
            this.delegate = delegate;
            this.deserializer = runtime.bodySerDe().deserializer(new TypeMarker<AppendEventRequest>() {}, this);
            this.serializer = runtime.bodySerDe().serializer(new TypeMarker<Event>() {}, this);
        }

        @Override
        public void handleRequest(HttpServerExchange exchange)
                throws IOException, EventLedgerServerErrors.IdempotencyConflict {
            AppendEventRequest request = deserializer.deserialize(exchange);
            Map<String, String> pathParams =
                    exchange.getAttachment(PathTemplateMatch.ATTACHMENT_KEY).getParameters();
            String streamIdRaw = runtime.plainSerDe().deserializeString(pathParams.get("streamId"));
            StreamId streamId = StreamId.of(streamIdRaw);
            HeaderMap headerParams = exchange.getRequestHeaders();
            String idempotencyKey = runtime.plainSerDe().deserializeString(headerParams.get("Idempotency-Key"));
            Event result = delegate.appendEvent(idempotencyKey, streamId, request);
            serializer.serialize(result, exchange);
        }

        @Override
        public HttpString method() {
            return Methods.POST;
        }

        @Override
        public String template() {
            return "/api/streams/{streamId}/events";
        }

        @Override
        public String serviceName() {
            return "EventLedgerService";
        }

        @Override
        public String name() {
            return "appendEvent";
        }

        @Override
        public HttpHandler handler() {
            return this;
        }
    }

    private static final class GetEventEndpoint implements HttpHandler, Endpoint {
        private final UndertowRuntime runtime;

        private final EventLedgerService delegate;

        private final Serializer<Event> serializer;

        GetEventEndpoint(UndertowRuntime runtime, EventLedgerService delegate) {
            this.runtime = runtime;
            this.delegate = delegate;
            this.serializer = runtime.bodySerDe().serializer(new TypeMarker<Event>() {}, this);
        }

        @Override
        public void handleRequest(HttpServerExchange exchange)
                throws IOException, EventLedgerServerErrors.EventNotFound {
            Map<String, String> pathParams =
                    exchange.getAttachment(PathTemplateMatch.ATTACHMENT_KEY).getParameters();
            UUID eventIdRaw = runtime.plainSerDe().deserializeUuid(pathParams.get("eventId"));
            EventId eventId = EventId.of(eventIdRaw);
            Event result = delegate.getEvent(eventId);
            serializer.serialize(result, exchange);
        }

        @Override
        public HttpString method() {
            return Methods.GET;
        }

        @Override
        public String template() {
            return "/api/events/{eventId}";
        }

        @Override
        public String serviceName() {
            return "EventLedgerService";
        }

        @Override
        public String name() {
            return "getEvent";
        }

        @Override
        public HttpHandler handler() {
            return this;
        }
    }

    private static final class ListEventsEndpoint implements HttpHandler, Endpoint {
        private final UndertowRuntime runtime;

        private final EventLedgerService delegate;

        private final Serializer<EventPage> serializer;

        ListEventsEndpoint(UndertowRuntime runtime, EventLedgerService delegate) {
            this.runtime = runtime;
            this.delegate = delegate;
            this.serializer = runtime.bodySerDe().serializer(new TypeMarker<EventPage>() {}, this);
        }

        @Override
        public void handleRequest(HttpServerExchange exchange)
                throws IOException, EventLedgerServerErrors.InvalidPageToken {
            Map<String, String> pathParams =
                    exchange.getAttachment(PathTemplateMatch.ATTACHMENT_KEY).getParameters();
            String streamIdRaw = runtime.plainSerDe().deserializeString(pathParams.get("streamId"));
            StreamId streamId = StreamId.of(streamIdRaw);
            Map<String, Deque<String>> queryParams = exchange.getQueryParameters();
            int pageSize = runtime.plainSerDe().deserializeInteger(queryParams.get("pageSize"));
            Optional<String> pageToken = runtime.plainSerDe().deserializeOptionalString(queryParams.get("pageToken"));
            EventPage result = delegate.listEvents(streamId, pageSize, pageToken);
            serializer.serialize(result, exchange);
        }

        @Override
        public HttpString method() {
            return Methods.GET;
        }

        @Override
        public String template() {
            return "/api/streams/{streamId}/events";
        }

        @Override
        public String serviceName() {
            return "EventLedgerService";
        }

        @Override
        public String name() {
            return "listEvents";
        }

        @Override
        public HttpHandler handler() {
            return this;
        }
    }

    private static final class GetStreamPositionEndpoint implements HttpHandler, Endpoint {
        private final UndertowRuntime runtime;

        private final EventLedgerService delegate;

        private final Serializer<StreamPosition> serializer;

        GetStreamPositionEndpoint(UndertowRuntime runtime, EventLedgerService delegate) {
            this.runtime = runtime;
            this.delegate = delegate;
            this.serializer = runtime.bodySerDe().serializer(new TypeMarker<StreamPosition>() {}, this);
        }

        @Override
        public void handleRequest(HttpServerExchange exchange) throws IOException {
            Map<String, String> pathParams =
                    exchange.getAttachment(PathTemplateMatch.ATTACHMENT_KEY).getParameters();
            String streamIdRaw = runtime.plainSerDe().deserializeString(pathParams.get("streamId"));
            StreamId streamId = StreamId.of(streamIdRaw);
            StreamPosition result = delegate.getStreamPosition(streamId);
            serializer.serialize(result, exchange);
        }

        @Override
        public HttpString method() {
            return Methods.GET;
        }

        @Override
        public String template() {
            return "/api/streams/{streamId}/position";
        }

        @Override
        public String serviceName() {
            return "EventLedgerService";
        }

        @Override
        public String name() {
            return "getStreamPosition";
        }

        @Override
        public HttpHandler handler() {
            return this;
        }
    }
}
