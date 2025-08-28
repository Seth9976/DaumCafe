package androidx.compose.material3;

import U7.l;
import W7.d;
import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.E;
import androidx.compose.material3.internal.w;
import androidx.compose.runtime.D0;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import java.util.List;
import kotlin.L;

public final class NavigationDrawerKt.DismissibleNavigationDrawer.2.2.1 implements n0 {
    public final DrawerState a;
    public final D0 b;

    public NavigationDrawerKt.DismissibleNavigationDrawer.2.2.1(DrawerState drawerState0, D0 d00) {
        super();
        this.a = drawerState0;
        this.b = d00;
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
        N0 n00 = ((m0)list0.get(0)).measure-BRTryo0(v);
        N0 n01 = ((m0)list0.get(1)).measure-BRTryo0(v);
        return q0.layout$default(q00, n01.getWidth(), n01.getHeight(), null, new l(n00, n01, this.b) {
            final D0 $anchorsInitialized$delegate;
            final N0 $contentPlaceable;
            final DrawerState $drawerState;
            final N0 $sheetPlaceable;

            {
                this.$drawerState = drawerState0;
                this.$sheetPlaceable = n00;
                this.$contentPlaceable = n01;
                this.$anchorsInitialized$delegate = d00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                float f = ((E)this.$drawerState.getAnchoredDraggableState$material3_release().getAnchors()).positionOf(DrawerValue.Closed);
                float f1 = -((float)this.$sheetPlaceable.getWidth());
                if(!NavigationDrawerKt.access$DismissibleNavigationDrawer$lambda$16(this.$anchorsInitialized$delegate) || f != f1) {
                    if(!NavigationDrawerKt.access$DismissibleNavigationDrawer$lambda$16(this.$anchorsInitialized$delegate)) {
                        NavigationDrawerKt.access$DismissibleNavigationDrawer$lambda$17(this.$anchorsInitialized$delegate, true);
                    }
                    AnchoredDraggableState.updateAnchors$default(this.$drawerState.getAnchoredDraggableState$material3_release(), AnchoredDraggableKt.DraggableAnchors(new l() {
                        final float $calculatedClosedAnchor;

                        {
                            this.$calculatedClosedAnchor = f;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((w)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(w w0) {
                            w0.at(DrawerValue.Closed, this.$calculatedClosedAnchor);
                            w0.at(DrawerValue.Open, 0.0f);
                        }
                    }), null, 2, null);
                }
                int v = d.roundToInt(this.$drawerState.requireOffset$material3_release());
                M0.placeRelative$default(m00, this.$contentPlaceable, v + this.$sheetPlaceable.getWidth(), 0, 0.0f, 4, null);
                int v1 = d.roundToInt(this.$drawerState.requireOffset$material3_release());
                M0.placeRelative$default(m00, this.$sheetPlaceable, v1, 0, 0.0f, 4, null);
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

