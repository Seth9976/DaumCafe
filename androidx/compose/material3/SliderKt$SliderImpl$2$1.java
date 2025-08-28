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

public final class SliderKt.SliderImpl.2.1 implements n0 {
    public final SliderState a;

    public SliderKt.SliderImpl.2.1(SliderState sliderState0) {
        super();
        this.a = sliderState0;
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
            if(P.getLayoutId(m00) == SliderComponents.THUMB) {
                N0 n00 = m00.measure-BRTryo0(v);
                int v4 = list0.size();
                for(int v2 = 0; v2 < v4; ++v2) {
                    m0 m01 = (m0)list0.get(v2);
                    if(P.getLayoutId(m01) == SliderComponents.TRACK) {
                        N0 n01 = m01.measure-BRTryo0(c.copy-Zbe2FdA$default(d.offset-NN6Ew-U$default(v, -n00.getWidth(), 0, 2, null), 0, 0, 0, 0, 11, null));
                        int v5 = n00.getWidth() + n01.getWidth();
                        int v6 = Math.max(n01.getHeight(), n00.getHeight());
                        this.a.updateDimensions$material3_release(((float)n01.getHeight()), v5);
                        int v7 = W7.d.roundToInt(this.a.getCoercedValueAsFraction$material3_release() * ((float)n01.getWidth()));
                        return q0.layout$default(q00, v5, v6, null, new l(n00.getWidth() / 2, j0.g(n01, v6, 2), n00, v7, j0.g(n00, v6, 2)) {
                            final int $thumbOffsetX;
                            final int $thumbOffsetY;
                            final N0 $thumbPlaceable;
                            final int $trackOffsetX;
                            final int $trackOffsetY;
                            final N0 $trackPlaceable;

                            {
                                this.$trackPlaceable = n00;
                                this.$trackOffsetX = v;
                                this.$trackOffsetY = v1;
                                this.$thumbPlaceable = n01;
                                this.$thumbOffsetX = v2;
                                this.$thumbOffsetY = v3;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((M0)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(M0 m00) {
                                M0.placeRelative$default(m00, this.$trackPlaceable, this.$trackOffsetX, this.$trackOffsetY, 0.0f, 4, null);
                                M0.placeRelative$default(m00, this.$thumbPlaceable, this.$thumbOffsetX, this.$thumbOffsetY, 0.0f, 4, null);
                            }
                        }, 4, null);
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

