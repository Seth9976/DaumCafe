package com.bumptech.glide.request;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class RequestCoordinator.RequestState extends Enum {
    private static final RequestCoordinator.RequestState[] $VALUES;
    public static final enum RequestCoordinator.RequestState CLEARED;
    public static final enum RequestCoordinator.RequestState FAILED;
    public static final enum RequestCoordinator.RequestState PAUSED;
    public static final enum RequestCoordinator.RequestState RUNNING;
    public static final enum RequestCoordinator.RequestState SUCCESS;
    private final boolean isComplete;

    static {
        RequestCoordinator.RequestState.RUNNING = new RequestCoordinator.RequestState("RUNNING", 0, false);
        RequestCoordinator.RequestState.PAUSED = new RequestCoordinator.RequestState("PAUSED", 1, false);
        RequestCoordinator.RequestState.CLEARED = new RequestCoordinator.RequestState("CLEARED", 2, false);
        RequestCoordinator.RequestState.SUCCESS = new RequestCoordinator.RequestState("SUCCESS", 3, true);
        RequestCoordinator.RequestState.FAILED = new RequestCoordinator.RequestState("FAILED", 4, true);
        RequestCoordinator.RequestState.$VALUES = new RequestCoordinator.RequestState[]{RequestCoordinator.RequestState.RUNNING, RequestCoordinator.RequestState.PAUSED, RequestCoordinator.RequestState.CLEARED, RequestCoordinator.RequestState.SUCCESS, RequestCoordinator.RequestState.FAILED};
    }

    private RequestCoordinator.RequestState(String s, int v, boolean z) {
        super(s, v);
        this.isComplete = z;
    }

    public boolean isComplete() {
        return this.isComplete;
    }

    public static RequestCoordinator.RequestState valueOf(String s) {
        return (RequestCoordinator.RequestState)Enum.valueOf(RequestCoordinator.RequestState.class, s);
    }

    public static RequestCoordinator.RequestState[] values() {
        return (RequestCoordinator.RequestState[])RequestCoordinator.RequestState.$VALUES.clone();
    }
}

