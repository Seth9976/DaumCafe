package me.saket.telephoto.zoomable;

import O.i;
import O.l;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.A;

public final class k implements m {
    public static final int $stable;
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // me.saket.telephoto.zoomable.m
    public l location-TmRCtEA(long v, LayoutDirection layoutDirection0) {
        A.checkNotNullParameter(layoutDirection0, "direction");
        return O.m.Rect-tz77jQw(i.Companion.getZero-F1C5BW0(), v);
    }

    @Override  // me.saket.telephoto.zoomable.m
    public long size-E7KxVPU(long v) {
        return v;
    }
}

