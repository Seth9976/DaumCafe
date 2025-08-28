package androidx.compose.material3;

import U7.l;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.E;
import androidx.compose.material3.internal.v;
import androidx.compose.material3.internal.w;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.z0;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;

public final class NavigationDrawerKt.ModalNavigationDrawer.2.6.1 implements n0 {
    public final DrawerState a;
    public final D0 b;
    public final z0 c;

    public NavigationDrawerKt.ModalNavigationDrawer.2.6.1(DrawerState drawerState0, D0 d00, z0 z00) {
        super();
        this.a = drawerState0;
        this.b = d00;
        this.c = z00;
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
        Integer integer1;
        long v1 = c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null);
        ArrayList arrayList0 = new ArrayList(list0.size());
        int v2 = list0.size();
        int v3 = 0;
        for(int v4 = 0; v4 < v2; ++v4) {
            arrayList0.add(((m0)list0.get(v4)).measure-BRTryo0(v1));
        }
        Integer integer0 = null;
        if(arrayList0.isEmpty()) {
            integer1 = null;
        }
        else {
            integer1 = ((N0)arrayList0.get(0)).getWidth();
            int v6 = h0.getLastIndex(arrayList0);
            if(1 <= v6) {
                for(int v7 = 1; true; ++v7) {
                    Integer integer2 = ((N0)arrayList0.get(v7)).getWidth();
                    if(integer2.compareTo(integer1) > 0) {
                        integer1 = integer2;
                    }
                    if(v7 == v6) {
                        break;
                    }
                }
            }
        }
        int v8 = integer1 == null ? 0 : ((int)integer1);
        if(!arrayList0.isEmpty()) {
            integer0 = ((N0)arrayList0.get(0)).getHeight();
            int v9 = h0.getLastIndex(arrayList0);
            if(1 <= v9) {
                for(int v5 = 1; true; ++v5) {
                    Integer integer3 = ((N0)arrayList0.get(v5)).getHeight();
                    if(integer3.compareTo(integer0) > 0) {
                        integer0 = integer3;
                    }
                    if(v5 == v9) {
                        break;
                    }
                }
            }
        }
        if(integer0 != null) {
            v3 = (int)integer0;
        }
        return q0.layout$default(q00, v8, v3, null, new l(v8, arrayList0, this.b, this.c, 0.0f) {
            final D0 $anchorsInitialized$delegate;
            final DrawerState $drawerState;
            final float $maxValue;
            final z0 $minValue$delegate;
            final List $placeables;
            final int $width;

            {
                this.$drawerState = drawerState0;
                this.$width = v;
                this.$placeables = list0;
                this.$anchorsInitialized$delegate = d00;
                this.$minValue$delegate = z00;
                this.$maxValue = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                float f = ((E)this.$drawerState.getAnchoredDraggableState$material3_release().getAnchors()).positionOf(DrawerValue.Closed);
                float f1 = -((float)this.$width);
                if(!NavigationDrawerKt.access$ModalNavigationDrawer_FHprtrg$lambda$2(this.$anchorsInitialized$delegate) || f != f1) {
                    if(!NavigationDrawerKt.access$ModalNavigationDrawer_FHprtrg$lambda$2(this.$anchorsInitialized$delegate)) {
                        NavigationDrawerKt.access$ModalNavigationDrawer_FHprtrg$lambda$3(this.$anchorsInitialized$delegate, true);
                    }
                    NavigationDrawerKt.access$ModalNavigationDrawer_FHprtrg$lambda$6(this.$minValue$delegate, f1);
                    v v0 = AnchoredDraggableKt.DraggableAnchors(new l(this.$minValue$delegate) {
                        final float $maxValue;
                        final z0 $minValue$delegate;

                        {
                            this.$maxValue = f;
                            this.$minValue$delegate = z00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((w)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(w w0) {
                            float f = NavigationDrawerKt.access$ModalNavigationDrawer_FHprtrg$lambda$5(this.$minValue$delegate);
                            w0.at(DrawerValue.Closed, f);
                            w0.at(DrawerValue.Open, this.$maxValue);
                        }
                    });
                    AnchoredDraggableState.updateAnchors$default(this.$drawerState.getAnchoredDraggableState$material3_release(), v0, null, 2, null);
                }
                List list0 = this.$placeables;
                int v1 = list0.size();
                for(int v2 = 0; v2 < v1; ++v2) {
                    M0.placeRelative$default(m00, ((N0)list0.get(v2)), 0, 0, 0.0f, 4, null);
                }
            }
        }, 4, null);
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

