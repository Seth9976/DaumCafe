package me.saket.telephoto.zoomable;

import O.r;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;

public final class l implements m {
    public static final int $stable;
    public static final l INSTANCE;

    static {
        l.INSTANCE = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // me.saket.telephoto.zoomable.m
    public O.l location-TmRCtEA(long v, LayoutDirection layoutDirection0) {
        return (O.l)this.location-TmRCtEA(v, layoutDirection0);
    }

    public Void location-TmRCtEA(long v, LayoutDirection layoutDirection0) {
        A.checkNotNullParameter(layoutDirection0, "direction");
        throw new UnsupportedOperationException();
    }

    @Override  // me.saket.telephoto.zoomable.m
    public long size-E7KxVPU(long v) {
        return ((r)this.size-uvyYCjk(v)).unbox-impl();
    }

    public Void size-uvyYCjk(long v) {
        throw new UnsupportedOperationException();
    }

    @Override
    public String toString() {
        String s = G.getOrCreateKotlinClass(l.class).getSimpleName();
        A.checkNotNull(s);
        return s;
    }
}

