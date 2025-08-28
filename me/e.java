package me;

import Z7.B;
import java.io.EOFException;
import kotlin.jvm.internal.A;
import okio.l;

public abstract class e {
    public static final boolean isProbablyUtf8(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        try {
            l l1 = new l();
            l0.copyTo(l1, 0L, B.coerceAtMost(l0.size(), 0x40L));
            for(int v = 0; true; ++v) {
                if(v >= 16 || l1.exhausted()) {
                    return true;
                }
                int v1 = l1.readUtf8CodePoint();
                if(Character.isISOControl(v1) && !Character.isWhitespace(v1)) {
                    break;
                }
            }
        }
        catch(EOFException unused_ex) {
        }
        return false;
    }
}

