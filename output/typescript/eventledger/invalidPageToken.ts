export interface IInvalidPageToken {
    readonly 'errorCode': "INVALID_ARGUMENT";
    readonly 'errorInstanceId': string;
    readonly 'errorName': "EventLedger:InvalidPageToken";
    readonly 'parameters': {
    };
}

export function isInvalidPageToken(arg: any): arg is IInvalidPageToken {
    return arg && arg.errorName === "EventLedger:InvalidPageToken";
}
