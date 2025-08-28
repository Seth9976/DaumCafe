package androidx.compose.ui.layout;

import U7.p;
import androidx.compose.runtime.v;
import androidx.compose.ui.node.LayoutNode;
import kotlin.L;
import kotlin.f;

public final class SubcomposeLayoutState {
    public static final int $stable = 8;
    public final b1 a;
    public g0 b;
    public final p c;
    public final p d;
    public final p e;

    public SubcomposeLayoutState() {
        this(z0.INSTANCE);
    }

    @f
    public SubcomposeLayoutState(int v) {
        this(SubcomposeLayoutKt.SubcomposeSlotReusePolicy(v));
    }

    public SubcomposeLayoutState(b1 b10) {
        super();
        this.a = b10;
        this.c = new p() {
            {
                SubcomposeLayoutState.this = subcomposeLayoutState0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((LayoutNode)object0), ((SubcomposeLayoutState)object1));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0, SubcomposeLayoutState subcomposeLayoutState0) {
                SubcomposeLayoutState subcomposeLayoutState1 = SubcomposeLayoutState.this;
                g0 g00 = layoutNode0.getSubcompositionsState$ui_release();
                if(g00 == null) {
                    g00 = new g0(layoutNode0, SubcomposeLayoutState.access$getSlotReusePolicy$p(SubcomposeLayoutState.this));
                    layoutNode0.setSubcompositionsState$ui_release(g00);
                }
                SubcomposeLayoutState.access$set_state$p(subcomposeLayoutState1, g00);
                SubcomposeLayoutState.access$getState(SubcomposeLayoutState.this).makeSureStateIsConsistent();
                SubcomposeLayoutState.access$getState(SubcomposeLayoutState.this).setSlotReusePolicy(SubcomposeLayoutState.access$getSlotReusePolicy$p(SubcomposeLayoutState.this));
            }
        };
        this.d = new p() {
            {
                SubcomposeLayoutState.this = subcomposeLayoutState0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((LayoutNode)object0), ((v)object1));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0, v v0) {
                SubcomposeLayoutState.access$getState(SubcomposeLayoutState.this).setCompositionContext(v0);
            }
        };
        this.e = new p() {
            {
                SubcomposeLayoutState.this = subcomposeLayoutState0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((LayoutNode)object0), ((p)object1));
                return L.INSTANCE;
            }

            public final void invoke(LayoutNode layoutNode0, p p0) {
                layoutNode0.setMeasurePolicy(SubcomposeLayoutState.access$getState(SubcomposeLayoutState.this).createMeasurePolicy(p0));
            }
        };
    }

    public static final b1 access$getSlotReusePolicy$p(SubcomposeLayoutState subcomposeLayoutState0) {
        return subcomposeLayoutState0.a;
    }

    public static final g0 access$getState(SubcomposeLayoutState subcomposeLayoutState0) {
        g0 g00 = subcomposeLayoutState0.b;
        if(g00 == null) {
            throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
        }
        return g00;
    }

    public static final void access$set_state$p(SubcomposeLayoutState subcomposeLayoutState0, g0 g00) {
        subcomposeLayoutState0.b = g00;
    }

    public final void forceRecomposeChildren$ui_release() {
        g0 g00 = this.b;
        if(g00 == null) {
            throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
        }
        g00.forceRecomposeChildren();
    }

    public final p getSetCompositionContext$ui_release() {
        return this.d;
    }

    public final p getSetMeasurePolicy$ui_release() {
        return this.e;
    }

    public final p getSetRoot$ui_release() {
        return this.c;
    }

    public final Y0 precompose(Object object0, p p0) {
        g0 g00 = this.b;
        if(g00 == null) {
            throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
        }
        return g00.precompose(object0, p0);
    }
}

