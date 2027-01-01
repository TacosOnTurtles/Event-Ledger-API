export interface IEventNotFound {
    readonly 'errorCode': "NOT_FOUND";
    readonly 'errorInstanceId': string;
    readonly 'errorName': "EventLedger:EventNotFound";
    readonly 'parameters': {
        eventId: string;
    };
}

export function isEventNotFound(arg: any): arg is IEventNotFound {
    return arg && arg.errorName === "EventLedger:EventNotFound";
}
