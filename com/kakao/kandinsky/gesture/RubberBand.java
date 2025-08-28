package com.kakao.kandinsky.gesture;

import O.i;
import O.j;
import O.r;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\n\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/gesture/RubberBand;", "", "<init>", "()V", "LO/i;", "offset", "LO/r;", "size", "calculateBandOffset-ywzJ3js", "(JJ)J", "calculateBandOffset", "gesture_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class RubberBand {
    public static final RubberBand INSTANCE;

    static {
        RubberBand.INSTANCE = new RubberBand();
    }

    private RubberBand() {
        super();
    }

    public final long calculateBandOffset-ywzJ3js(long v, long v1) {
        int v2 = -1;
        int v3 = Float.compare(i.getX-impl(v), 0.0f) <= 0 ? -1 : 1;
        if(i.getY-impl(v) > 0.0f) {
            v2 = 1;
        }
        float f = r.getWidth-impl(v1);
        float f1 = r.getWidth-impl(v1);
        float f2 = r.getHeight-impl(v1);
        return j.Offset(f1 * (1.0f - 1.0f / (Math.abs(i.getX-impl(v)) * 0.55f / f + 1.0f)) * ((float)v3), r.getHeight-impl(v1) * (1.0f - 1.0f / (Math.abs(i.getY-impl(v)) * 0.55f / f2 + 1.0f)) * ((float)v2));
    }
}

