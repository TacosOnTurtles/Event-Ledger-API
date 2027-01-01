export interface IIdempotencyConflict {
    readonly 'errorCode': "CONFLICT";
    readonly 'errorInstanceId': string;
    readonly 'errorName': "EventLedger:IdempotencyConflict";
    readonly 'parameters': {
        streamId: string;
    };
}

export function isIdempotencyConflict(arg: any): arg is IIdempotencyConflict {
    return arg && arg.errorName === "EventLedger:IdempotencyConflict";
}
