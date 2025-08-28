package S3;

import java.util.List;
import r3.b0;

public interface l {
    long getAdjustedSeekPositionUs(long arg1, b0 arg2);

    void getNextChunk(long arg1, long arg2, List arg3, h arg4);

    int getPreferredQueueSize(long arg1, List arg2);

    void maybeThrowError();

    void onChunkLoadCompleted(d arg1);

    boolean onChunkLoadError(d arg1, boolean arg2, Exception arg3, long arg4);
}

