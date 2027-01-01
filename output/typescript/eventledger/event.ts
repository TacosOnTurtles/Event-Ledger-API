export interface IEvent {
    readonly 'eventId': string;
    readonly 'streamId': string;
    readonly 'position': number;
    readonly 'payload': { readonly [key: string]: any };
    readonly 'createdAt': string;
}
