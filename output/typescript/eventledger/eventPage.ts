import { IEvent } from "./event";

export interface IEventPage {
    readonly 'events': ReadonlyArray<IEvent>;
    readonly 'nextPageToken'?: string | null;
}
