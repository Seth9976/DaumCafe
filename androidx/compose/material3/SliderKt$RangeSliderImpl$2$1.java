package androidx.compose.material3;

import U7.l;
import androidx.compose.animation.j0;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import g0.d;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.L;

public final class SliderKt.RangeSliderImpl.2.1 implements n0 {
    public final RangeSliderState a;

    public SliderKt.RangeSliderImpl.2.1(RangeSliderState rangeSliderState0) {
        super();
        this.a = rangeSliderState0;
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public final o0 measure-3p2s80s(q0 q00, List list0, long v) {
        int v1 = list0.size();
        for(int v3 = 0; v3 < v1; ++v3) {
            m0 m00 = (m0)list0.get(v3);
            if(P.getLayoutId(m00) == RangeSliderComponents.STARTTHUMB) {
                N0 n00 = m00.measure-BRTryo0(v);
                int v4 = list0.size();
                for(int v5 = 0; v5 < v4; ++v5) {
                    m0 m01 = (m0)list0.get(v5);
                    if(P.getLayoutId(m01) == RangeSliderComponents.ENDTHUMB) {
                        N0 n01 = m01.measure-BRTryo0(v);
                        int v6 = list0.size();
                        for(int v2 = 0; v2 < v6; ++v2) {
                            m0 m02 = (m0)list0.get(v2);
                            if(P.getLayoutId(m02) == RangeSliderComponents.TRACK) {
                                N0 n02 = m02.measure-BRTryo0(c.copy-Zbe2FdA$default(d.offset-NN6Ew-U$default(v, -(n01.getWidth() + n00.getWidth()) / 2, 0, 2, null), 0, 0, 0, 0, 11, null));
                                int v7 = n02.getWidth() + (n01.getWidth() + n00.getWidth()) / 2;
                                int v8 = Math.max(n02.getHeight(), Math.max(n00.getHeight(), n01.getHeight()));
                                this.a.setTrackHeight$material3_release(((float)n02.getHeight()));
                                this.a.setTotalWidth$material3_release(v7);
                                this.a.updateMinMaxPx$material3_release();
                                int v9 = W7.d.roundToInt(this.a.getCoercedActiveRangeStartAsFraction$material3_release() * ((float)n02.getWidth()));
                                int v10 = j0.C(n01, n00.getWidth(), 2);
                                int v11 = W7.d.roundToInt(this.a.getCoercedActiveRangeEndAsFraction$material3_release() * ((float)n02.getWidth()) + ((float)v10));
                                return q0.layout$default(q00, v7, v8, null, new l(n00.getWidth() / 2, j0.g(n02, v8, 2), n00, v9, j0.g(n00, v8, 2), n01, v11, j0.g(n01, v8, 2)) {
                                    final int $endThumbOffsetX;
                                    final int $endThumbOffsetY;
                                    final N0 $endThumbPlaceable;
                                    final int $startThumbOffsetX;
                                    final int $startThumbOffsetY;
                                    final N0 $startThumbPlaceable;
                                    final int $trackOffsetX;
                                    final int $trackOffsetY;
                                    final N0 $trackPlaceable;

                                    {
                                        this.$trackPlaceable = n00;
                                        this.$trackOffsetX = v;
                                        this.$trackOffsetY = v1;
                                        this.$startThumbPlaceable = n01;
                                        this.$startThumbOffsetX = v2;
                                        this.$startThumbOffsetY = v3;
                                        this.$endThumbPlaceable = n02;
                                        this.$endThumbOffsetX = v4;
                                        this.$endThumbOffsetY = v5;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((M0)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(M0 m00) {
                                        M0.placeRelative$default(m00, this.$trackPlaceable, this.$trackOffsetX, this.$trackOffsetY, 0.0f, 4, null);
                                        M0.placeRelative$default(m00, this.$startThumbPlaceable, this.$startThumbOffsetX, this.$startThumbOffsetY, 0.0f, 4, null);
                                        M0.placeRelative$default(m00, this.$endThumbPlaceable, this.$endThumbOffsetX, this.$endThumbOffsetY, 0.0f, 4, null);
                                    }
                                }, 4, null);
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.minIntrinsicWidth(k0, list0, v);
    }
}

