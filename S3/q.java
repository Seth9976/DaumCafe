package S3;

import h4.k;
import java.util.NoSuchElementException;

public final class q implements r {
    @Override  // S3.r
    public long getChunkEndTimeUs() {
        throw new NoSuchElementException();
    }

    @Override  // S3.r
    public long getChunkStartTimeUs() {
        throw new NoSuchElementException();
    }

    @Override  // S3.r
    public k getDataSpec() {
        throw new NoSuchElementException();
    }

    @Override  // S3.r
    public boolean isEnded() {
        return true;
    }

    @Override  // S3.r
    public boolean next() {
        return false;
    }

    @Override  // S3.r
    public void reset() {
    }
}

