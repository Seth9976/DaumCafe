package com.kakao.kandinsky.designsystem.util;

import O.i;
import O.j;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.e;
import g0.k;
import g0.m;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\u0013\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001A\u0016\u0010\b\u001A\u00020\u0005*\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001A\u0016\u0010\n\u001A\u00020\u0004*\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0007\u001A\u0016\u0010\u000E\u001A\u00020\f*\u00020\u000BH\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u000F"}, d2 = {"", "Lg0/j;", "toDp", "(FLandroidx/compose/runtime/o;I)F", "LO/i;", "Lg0/m;", "toDpOffset-9KIMszo", "(JLandroidx/compose/runtime/o;I)J", "toDpOffset", "toOffset-rOJDEFc", "toOffset", "LO/r;", "Lg0/q;", "toDpSize-Pq9zytI", "toDpSize", "designsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class DpExtensionKt {
    public static final float toDp(float f, o o0, int v) {
        ((s)o0).startReplaceGroup(2088757079);
        float f1 = ((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())).toDp-u2uoSUM(f);
        ((s)o0).endReplaceGroup();
        return f1;
    }

    public static final long toDpOffset-9KIMszo(long v, o o0, int v1) {
        ((s)o0).startReplaceGroup(0x5005CF0A);
        e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        long v2 = k.DpOffset-YgX7TsA(e0.toDp-u2uoSUM(i.getX-impl(v)), e0.toDp-u2uoSUM(i.getY-impl(v)));
        ((s)o0).endReplaceGroup();
        return v2;
    }

    public static final long toDpSize-Pq9zytI(long v, o o0, int v1) {
        ((s)o0).startReplaceGroup(2049341496);
        long v2 = ((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())).toDpSize-k-rfVVM(v);
        ((s)o0).endReplaceGroup();
        return v2;
    }

    public static final long toOffset-rOJDEFc(long v, o o0, int v1) {
        ((s)o0).startReplaceGroup(540203014);
        e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        long v2 = j.Offset(e0.toPx-0680j_4(m.getX-D9Ej5fM(v)), e0.toPx-0680j_4(m.getY-D9Ej5fM(v)));
        ((s)o0).endReplaceGroup();
        return v2;
    }
}

