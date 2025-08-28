package me.saket.telephoto.subsamplingimage.internal;

import java.util.List;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.time.DurationUnit;
import kotlin.time.i;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;

public final class g {
    public final s a;
    public final long b;
    public final k c;
    public final P d;

    public g(V v0, s s0, long v1, int v2, kotlin.jvm.internal.s s1) {
        if((v2 & 4) != 0) {
            v1 = i.toDuration(100, DurationUnit.MILLISECONDS);
        }
        this(v0, s0, v1, null);
    }

    public g(V v0, s s0, long v1, kotlin.jvm.internal.s s1) {
        A.checkNotNullParameter(v0, "scope");
        A.checkNotNullParameter(s0, "decoder");
        super();
        this.a = s0;
        this.b = v1;
        this.c = n.Channel$default(10, null, null, 6, null);
        this.d = f0.MutableStateFlow(G0.emptyMap());
        l.launch$default(v0, null, null, new BitmapCache.1(this, null), 3, null);
    }

    public static final k access$getActiveTiles$p(g g0) {
        return g0.c;
    }

    public static final P access$getCachedBitmaps$p(g g0) {
        return g0.d;
    }

    public static final s access$getDecoder$p(g g0) {
        return g0.a;
    }

    public static final long access$getThrottleEvery$p(g g0) {
        return g0.b;
    }

    public static final h access$throttleLatest-HG0u8IE(g g0, h h0, long v) {
        g0.getClass();
        return j.flow(new BitmapCache.throttleLatest-HG0u8IE..inlined.transform.1(j.conflate(h0), null, v));
    }

    public final h cachedBitmaps() {
        return j.distinctUntilChanged(new f(this.d));
    }

    public final void loadOrUnloadForTiles(List list0) {
        A.checkNotNullParameter(list0, "tiles");
        this.c.trySend-JP2dKIU(list0);
    }
}

