package t3;

public interface s {
    void onInvalidLatency(long arg1);

    void onPositionFramesMismatch(long arg1, long arg2, long arg3, long arg4);

    void onSystemTimeUsMismatch(long arg1, long arg2, long arg3, long arg4);

    void onUnderrun(int arg1, long arg2);
}

