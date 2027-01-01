# coding=utf-8
import builtins
from conjure_python_client import (
    ConjureBeanType,
    ConjureDecoder,
    ConjureEncoder,
    ConjureFieldDefinition,
    OptionalTypeWrapper,
    Service,
)
from requests.adapters import (
    Response,
)
from typing import (
    Any,
    Dict,
    List,
    Optional,
)
from urllib.parse import (
    quote,
)

class eventledger_AppendEventRequest(ConjureBeanType):

    @builtins.classmethod
    def _fields(cls) -> Dict[str, ConjureFieldDefinition]:
        return {
            'payload': ConjureFieldDefinition('payload', eventledger_EventPayload)
        }

    __slots__: List[str] = ['_payload']

    def __init__(self, payload: Dict[str, Any]) -> None:
        self._payload = payload

    @builtins.property
    def payload(self) -> Dict[str, Any]:
        return self._payload


eventledger_AppendEventRequest.__name__ = "AppendEventRequest"
eventledger_AppendEventRequest.__qualname__ = "AppendEventRequest"
eventledger_AppendEventRequest.__module__ = "event_ledger_api.eventledger"


class eventledger_Event(ConjureBeanType):

    @builtins.classmethod
    def _fields(cls) -> Dict[str, ConjureFieldDefinition]:
        return {
            'event_id': ConjureFieldDefinition('eventId', eventledger_EventId),
            'stream_id': ConjureFieldDefinition('streamId', eventledger_StreamId),
            'position': ConjureFieldDefinition('position', int),
            'payload': ConjureFieldDefinition('payload', eventledger_EventPayload),
            'created_at': ConjureFieldDefinition('createdAt', str)
        }

    __slots__: List[str] = ['_event_id', '_stream_id', '_position', '_payload', '_created_at']

    def __init__(self, created_at: str, event_id: str, payload: Dict[str, Any], position: int, stream_id: str) -> None:
        self._event_id = event_id
        self._stream_id = stream_id
        self._position = position
        self._payload = payload
        self._created_at = created_at

    @builtins.property
    def event_id(self) -> str:
        return self._event_id

    @builtins.property
    def stream_id(self) -> str:
        return self._stream_id

    @builtins.property
    def position(self) -> int:
        return self._position

    @builtins.property
    def payload(self) -> Dict[str, Any]:
        return self._payload

    @builtins.property
    def created_at(self) -> str:
        return self._created_at


eventledger_Event.__name__ = "Event"
eventledger_Event.__qualname__ = "Event"
eventledger_Event.__module__ = "event_ledger_api.eventledger"


class eventledger_EventLedgerService(Service):

    def append_event(self, idempotency_key: str, request: "eventledger_AppendEventRequest", stream_id: str) -> "eventledger_Event":
        """Appends an event and assigns the next position in the stream. The Idempotency-Key is scoped to the stream.
        """
        _conjure_encoder = ConjureEncoder()

        _headers: Dict[str, Any] = {
            'Accept': 'application/json',
            'Content-Type': 'application/json',
            'Idempotency-Key': _conjure_encoder.default(idempotency_key),
        }

        _params: Dict[str, Any] = {
        }

        _path_params: Dict[str, str] = {
            'streamId': quote(str(_conjure_encoder.default(stream_id)), safe=''),
        }

        _json: Any = _conjure_encoder.default(request)

        _path = '/api/streams/{streamId}/events'
        _path = _path.format(**_path_params)

        _response: Response = self._request(
            'POST',
            self._uri + _path,
            params=_params,
            headers=_headers,
            json=_json)

        _decoder = ConjureDecoder()
        return _decoder.decode(_response.json(), eventledger_Event, self._return_none_for_unknown_union_types)

    def get_event(self, event_id: str) -> "eventledger_Event":
        """Retrieves an event by its unique identifier.
        """
        _conjure_encoder = ConjureEncoder()

        _headers: Dict[str, Any] = {
            'Accept': 'application/json',
        }

        _params: Dict[str, Any] = {
        }

        _path_params: Dict[str, str] = {
            'eventId': quote(str(_conjure_encoder.default(event_id)), safe=''),
        }

        _json: Any = None

        _path = '/api/events/{eventId}'
        _path = _path.format(**_path_params)

        _response: Response = self._request(
            'GET',
            self._uri + _path,
            params=_params,
            headers=_headers,
            json=_json)

        _decoder = ConjureDecoder()
        return _decoder.decode(_response.json(), eventledger_Event, self._return_none_for_unknown_union_types)

    def list_events(self, page_size: int, stream_id: str, page_token: Optional[str] = None) -> "eventledger_EventPage":
        """Lists events in ascending position order. Use the returned nextPageToken to retrieve the next page.
        """
        _conjure_encoder = ConjureEncoder()

        _headers: Dict[str, Any] = {
            'Accept': 'application/json',
        }

        _params: Dict[str, Any] = {
            'pageSize': _conjure_encoder.default(page_size),
            'pageToken': _conjure_encoder.default(page_token),
        }

        _path_params: Dict[str, str] = {
            'streamId': quote(str(_conjure_encoder.default(stream_id)), safe=''),
        }

        _json: Any = None

        _path = '/api/streams/{streamId}/events'
        _path = _path.format(**_path_params)

        _response: Response = self._request(
            'GET',
            self._uri + _path,
            params=_params,
            headers=_headers,
            json=_json)

        _decoder = ConjureDecoder()
        return _decoder.decode(_response.json(), eventledger_EventPage, self._return_none_for_unknown_union_types)

    def get_stream_position(self, stream_id: str) -> "eventledger_StreamPosition":
        """Returns the latest position in a stream, or zero when it has no events.
        """
        _conjure_encoder = ConjureEncoder()

        _headers: Dict[str, Any] = {
            'Accept': 'application/json',
        }

        _params: Dict[str, Any] = {
        }

        _path_params: Dict[str, str] = {
            'streamId': quote(str(_conjure_encoder.default(stream_id)), safe=''),
        }

        _json: Any = None

        _path = '/api/streams/{streamId}/position'
        _path = _path.format(**_path_params)

        _response: Response = self._request(
            'GET',
            self._uri + _path,
            params=_params,
            headers=_headers,
            json=_json)

        _decoder = ConjureDecoder()
        return _decoder.decode(_response.json(), eventledger_StreamPosition, self._return_none_for_unknown_union_types)


eventledger_EventLedgerService.__name__ = "EventLedgerService"
eventledger_EventLedgerService.__qualname__ = "EventLedgerService"
eventledger_EventLedgerService.__module__ = "event_ledger_api.eventledger"


class eventledger_EventPage(ConjureBeanType):

    @builtins.classmethod
    def _fields(cls) -> Dict[str, ConjureFieldDefinition]:
        return {
            'events': ConjureFieldDefinition('events', List[eventledger_Event]),
            'next_page_token': ConjureFieldDefinition('nextPageToken', OptionalTypeWrapper[str])
        }

    __slots__: List[str] = ['_events', '_next_page_token']

    def __init__(self, events: List["eventledger_Event"], next_page_token: Optional[str] = None) -> None:
        self._events = events
        self._next_page_token = next_page_token

    @builtins.property
    def events(self) -> List["eventledger_Event"]:
        return self._events

    @builtins.property
    def next_page_token(self) -> Optional[str]:
        return self._next_page_token


eventledger_EventPage.__name__ = "EventPage"
eventledger_EventPage.__qualname__ = "EventPage"
eventledger_EventPage.__module__ = "event_ledger_api.eventledger"


class eventledger_StreamPosition(ConjureBeanType):

    @builtins.classmethod
    def _fields(cls) -> Dict[str, ConjureFieldDefinition]:
        return {
            'stream_id': ConjureFieldDefinition('streamId', eventledger_StreamId),
            'position': ConjureFieldDefinition('position', int)
        }

    __slots__: List[str] = ['_stream_id', '_position']

    def __init__(self, position: int, stream_id: str) -> None:
        self._stream_id = stream_id
        self._position = position

    @builtins.property
    def stream_id(self) -> str:
        return self._stream_id

    @builtins.property
    def position(self) -> int:
        return self._position


eventledger_StreamPosition.__name__ = "StreamPosition"
eventledger_StreamPosition.__qualname__ = "StreamPosition"
eventledger_StreamPosition.__module__ = "event_ledger_api.eventledger"


eventledger_EventPayload = Dict[str, object]

eventledger_EventId = str

eventledger_StreamId = str

