package androidx.compose.foundation.lazy.layout;

import U7.a;
import U7.l;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.m;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;

public final class LazyLayoutSemanticsModifierNode extends v implements f1 {
    public a o;
    public e0 p;
    public Orientation q;
    public boolean r;
    public boolean s;
    public m t;
    public final l u;
    public l v;

    public LazyLayoutSemanticsModifierNode(a a0, e0 e00, Orientation orientation0, boolean z, boolean z1) {
        super();
        this.o = a0;
        this.p = e00;
        this.q = orientation0;
        this.r = z;
        this.s = z1;
        this.u = new l() {
            {
                LazyLayoutSemanticsModifierNode.this = lazyLayoutSemanticsModifierNode0;
                super(1);
            }

            public final Integer invoke(Object object0) {
                J j0 = (J)LazyLayoutSemanticsModifierNode.access$getItemProviderLambda$p(LazyLayoutSemanticsModifierNode.this).invoke();
                int v = j0.getItemCount();
                int v1;
                for(v1 = 0; true; ++v1) {
                    if(v1 >= v) {
                        v1 = -1;
                        break;
                    }
                    if(A.areEqual(j0.getKey(v1), object0)) {
                        break;
                    }
                }
                return v1;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        };
        this.b();
    }

    public static final a access$getItemProviderLambda$p(LazyLayoutSemanticsModifierNode lazyLayoutSemanticsModifierNode0) {
        return lazyLayoutSemanticsModifierNode0.o;
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        SemanticsPropertiesKt.setTraversalGroup(w0, true);
        SemanticsPropertiesKt.indexForKey(w0, this.u);
        if(this.q == Orientation.Vertical) {
            m m0 = this.t;
            if(m0 == null) {
                A.throwUninitializedPropertyAccessException("scrollAxisRange");
                m0 = null;
            }
            SemanticsPropertiesKt.setVerticalScrollAxisRange(w0, m0);
        }
        else {
            m m1 = this.t;
            if(m1 == null) {
                A.throwUninitializedPropertyAccessException("scrollAxisRange");
                m1 = null;
            }
            SemanticsPropertiesKt.setHorizontalScrollAxisRange(w0, m1);
        }
        l l0 = this.v;
        if(l0 != null) {
            SemanticsPropertiesKt.scrollToIndex$default(w0, null, l0, 1, null);
        }
        SemanticsPropertiesKt.getScrollViewportLength$default(w0, null, new a() {
            {
                LazyLayoutSemanticsModifierNode.this = lazyLayoutSemanticsModifierNode0;
                super(0);
            }

            public final Float invoke() {
                return (float)(LazyLayoutSemanticsModifierNode.this.p.getViewport() - LazyLayoutSemanticsModifierNode.this.p.getContentPadding());
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, 1, null);
        SemanticsPropertiesKt.setCollectionInfo(w0, this.p.collectionInfo());
    }

    public final void b() {
        this.t = new m(new LazyLayoutSemanticsModifierNode.updateCachedSemanticsValues.1(this), new LazyLayoutSemanticsModifierNode.updateCachedSemanticsValues.2(this), this.s);
        this.v = this.r ? new LazyLayoutSemanticsModifierNode.updateCachedSemanticsValues.3(this) : null;
    }

    @Override  // androidx.compose.ui.v
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return f1.super.getShouldMergeDescendantSemantics();
    }

    public final void update(a a0, e0 e00, Orientation orientation0, boolean z, boolean z1) {
        this.o = a0;
        this.p = e00;
        if(this.q != orientation0) {
            this.q = orientation0;
            g1.invalidateSemantics(this);
        }
        if(this.r != z || this.s != z1) {
            this.r = z;
            this.s = z1;
            this.b();
            g1.invalidateSemantics(this);
        }
    }
}

