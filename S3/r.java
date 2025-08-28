package S3;

import h4.k;

public interface r {
    public static final r EMPTY;

    static {
        r.EMPTY = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    long getChunkEndTimeUs();

    long getChunkStartTimeUs();

    k getDataSpec();

    boolean isEnded();

    boolean next();

    void reset();
}

