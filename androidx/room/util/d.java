package androidx.room.util;

import android.annotation.SuppressLint;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import kotlin.jvm.internal.A;

public abstract class d {
    @SuppressLint({"LambdaLast"})
    public static final void copy(ReadableByteChannel readableByteChannel0, FileChannel fileChannel0) {
        A.checkNotNullParameter(readableByteChannel0, "input");
        A.checkNotNullParameter(fileChannel0, "output");
        try {
            fileChannel0.transferFrom(readableByteChannel0, 0L, 0x7FFFFFFFFFFFFFFFL);
            fileChannel0.force(false);
        }
        catch(Throwable throwable0) {
            readableByteChannel0.close();
            fileChannel0.close();
            throw throwable0;
        }
        readableByteChannel0.close();
        fileChannel0.close();
    }
}

