package Q3;

import android.net.Uri;
import androidx.compose.animation.j0;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import j4.Y;
import java.io.EOFException;
import x3.j;
import x3.m;
import x3.n;
import x3.o;

public final class U {
    public final m[] a;
    public m b;

    public U(m[] arr_m) {
        super();
        this.a = arr_m;
    }

    public void release() {
        m m0 = this.b;
        if(m0 != null) {
            m0.release();
            this.b = null;
        }
    }

    public m selectExtractor(n n0, o o0, Uri uri0) {
        m m0 = this.b;
        if(m0 != null) {
            return m0;
        }
        m[] arr_m = this.a;
        int v = 0;
        if(arr_m.length == 1) {
            this.b = arr_m[0];
        }
        else {
            while(v < arr_m.length) {
                m m1 = arr_m[v];
                try {
                    if(m1.sniff(n0)) {
                        this.b = m1;
                        goto label_16;
                    }
                }
                catch(EOFException throwable0) {
                    ((j)n0).resetPeekPosition();
                    throw throwable0;
                label_16:
                    ((j)n0).resetPeekPosition();
                    break;
                }
                catch(Throwable unused_ex) {
                }
                ((j)n0).resetPeekPosition();
                ++v;
            }
            if(this.b == null) {
                throw new UnrecognizedInputFormatException(j0.r(new StringBuilder("None of the available extractors ("), Y.getCommaDelimitedSimpleClassNames(arr_m), ") could read the stream."), uri0);
            }
        }
        this.b.init(o0);
        return this.b;
    }
}

