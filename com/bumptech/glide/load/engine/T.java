package com.bumptech.glide.load.engine;

import D2.r;
import D2.s;
import P2.e;
import android.util.Log;
import androidx.core.util.i;
import com.bumptech.glide.load.data.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class t {
    public final Class a;
    public final List b;
    public final e c;
    public final i d;
    public final String e;

    public t(Class class0, Class class1, Class class2, List list0, e e0, i i0) {
        super();
        this.a = class0;
        this.b = list0;
        this.c = e0;
        this.d = i0;
        this.e = "Failed DecodePath{" + class0.getSimpleName() + "->" + class1.getSimpleName() + "->" + class2.getSimpleName() + "}";
    }

    public final X a(g g0, int v, int v1, r r0, List list0) {
        List list1 = this.b;
        int v2 = list1.size();
        X x0 = null;
        for(int v3 = 0; v3 < v2; ++v3) {
            s s0 = (s)list1.get(v3);
            try {
                if(s0.handles(g0.rewindAndGet(), r0)) {
                    x0 = s0.decode(g0.rewindAndGet(), v, v1, r0);
                }
            }
            catch(IOException | RuntimeException | OutOfMemoryError iOException0) {
                if(Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + s0, iOException0);
                }
                list0.add(iOException0);
            }
            if(x0 != null) {
                break;
            }
        }
        if(x0 != null) {
            return x0;
        }
        ArrayList arrayList0 = new ArrayList(list0);
        throw new GlideException(this.e, arrayList0);
    }

    public X decode(g g0, int v, int v1, r r0, com.bumptech.glide.load.engine.s s0) {
        X x0;
        i i0 = this.d;
        List list0 = (List)W2.r.checkNotNull(i0.acquire());
        try {
            x0 = this.a(g0, v, v1, r0, list0);
        }
        catch(Throwable throwable0) {
            i0.release(list0);
            throw throwable0;
        }
        i0.release(list0);
        X x1 = ((n)s0).onResourceDecoded(x0);
        return this.c.transcode(x1, r0);
    }

    @Override
    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}

