package com.tot.eventledger;

import com.google.common.collect.ListMultimap;
import com.palantir.dialogue.Endpoint;
import com.palantir.dialogue.HttpMethod;
import com.palantir.dialogue.PathTemplate;
import com.palantir.dialogue.UrlBuilder;
import java.lang.Override;
import java.lang.String;
import java.util.Optional;
import javax.annotation.processing.Generated;

@Generated("com.palantir.conjure.java.services.dialogue.DialogueEndpointsGenerator")
enum DialogueEventLedgerEndpoints implements Endpoint {
    /** Appends an event and assigns the next position in the stream. The Idempotency-Key is scoped to the stream. */
    appendEvent {
        private final PathTemplate pathTemplate = PathTemplate.builder()
                .fixed("api")
                .fixed("streams")
                .variable("streamId")
                .fixed("events")
                .build();

        @Override
        public void renderPath(ListMultimap<String, String> params, UrlBuilder url) {
            pathTemplate.fill(params, url);
        }

        @Override
        public HttpMethod httpMethod() {
            return HttpMethod.POST;
        }

        @Override
        public String serviceName() {
            return "EventLedgerService";
        }

        @Override
        public String endpointName() {
            return "appendEvent";
        }

        @Override
        public String version() {
            return VERSION;
        }
    },

    /** Retrieves an event by its unique identifier. */
    getEvent {
        private final PathTemplate pathTemplate = PathTemplate.builder()
                .fixed("api")
                .fixed("events")
                .variable("eventId")
                .build();

        @Override
        public void renderPath(ListMultimap<String, String> params, UrlBuilder url) {
            pathTemplate.fill(params, url);
        }

        @Override
        public HttpMethod httpMethod() {
            return HttpMethod.GET;
        }

        @Override
        public String serviceName() {
            return "EventLedgerService";
        }

        @Override
        public String endpointName() {
            return "getEvent";
        }

        @Override
        public String version() {
            return VERSION;
        }
    },

    /** Lists events in ascending position order. Use the returned nextPageToken to retrieve the next page. */
    listEvents {
        private final PathTemplate pathTemplate = PathTemplate.builder()
                .fixed("api")
                .fixed("streams")
                .variable("streamId")
                .fixed("events")
                .build();

        @Override
        public void renderPath(ListMultimap<String, String> params, UrlBuilder url) {
            pathTemplate.fill(params, url);
        }

        @Override
        public HttpMethod httpMethod() {
            return HttpMethod.GET;
        }

        @Override
        public String serviceName() {
            return "EventLedgerService";
        }

        @Override
        public String endpointName() {
            return "listEvents";
        }

        @Override
        public String version() {
            return VERSION;
        }
    },

    /** Returns the latest position in a stream, or zero when it has no events. */
    getStreamPosition {
        private final PathTemplate pathTemplate = PathTemplate.builder()
                .fixed("api")
                .fixed("streams")
                .variable("streamId")
                .fixed("position")
                .build();

        @Override
        public void renderPath(ListMultimap<String, String> params, UrlBuilder url) {
            pathTemplate.fill(params, url);
        }

        @Override
        public HttpMethod httpMethod() {
            return HttpMethod.GET;
        }

        @Override
        public String serviceName() {
            return "EventLedgerService";
        }

        @Override
        public String endpointName() {
            return "getStreamPosition";
        }

        @Override
        public String version() {
            return VERSION;
        }
    };

    private static final String VERSION = Optional.ofNullable(
                    DialogueEventLedgerEndpoints.class.getPackage().getImplementationVersion())
            .orElse("0.0.0");
}
