package coil.decode;

import android.os.Build.VERSION;
import coil.request.p;
import kotlin.jvm.internal.s;
import okio.n;

public final class v implements i {
    public final boolean a;

    public v() {
        this(false, 1, null);
    }

    public v(boolean z) {
        super();
        this.a = z;
    }

    public v(boolean z, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        this(z);
    }

    @Override  // coil.decode.i
    public j create(coil.fetch.v v0, p p0, coil.i i0) {
        n n0 = v0.getSource().source();
        return !t.isGif(h.INSTANCE, n0) && !t.isAnimatedWebP(h.INSTANCE, n0) && (Build.VERSION.SDK_INT < 30 || !t.isAnimatedHeif(h.INSTANCE, n0)) ? null : new ImageDecoderDecoder(v0.getSource(), p0, this.a);
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof v;
    }

    @Override
    public int hashCode() {
        return v.class.hashCode();
    }
}

