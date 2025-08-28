package i4;

import java.io.File;
import java.util.NavigableSet;
import java.util.Set;

public interface b {
    public static final long UID_UNSET = -1L;

    NavigableSet addListener(String arg1, a arg2);

    void applyContentMetadataMutations(String arg1, v arg2);

    void commitFile(File arg1, long arg2);

    long getCacheSpace();

    long getCachedLength(String arg1, long arg2, long arg3);

    NavigableSet getCachedSpans(String arg1);

    u getContentMetadata(String arg1);

    Set getKeys();

    long getUid();

    boolean isCached(String arg1, long arg2, long arg3);

    void release();

    void releaseHoleSpan(l arg1);

    void removeListener(String arg1, a arg2);

    void removeSpan(l arg1);

    File startFile(String arg1, long arg2, long arg3);

    l startReadWrite(String arg1, long arg2);

    l startReadWriteNonBlocking(String arg1, long arg2);
}

