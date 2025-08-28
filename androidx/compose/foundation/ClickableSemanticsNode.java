package androidx.compose.foundation;

import U7.a;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class ClickableSemanticsNode extends v implements f1 {
    public boolean o;
    public String p;
    public l q;
    public a r;
    public String s;
    public a t;

    public ClickableSemanticsNode(boolean z, String s, l l0, a a0, String s1, a a1, s s2) {
        super();
        this.o = z;
        this.p = s;
        this.q = l0;
        this.r = a0;
        this.s = s1;
        this.t = a1;
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
        l l0 = this.q;
        if(l0 != null) {
            A.checkNotNull(l0);
            SemanticsPropertiesKt.setRole-kuIjeqM(w0, l0.unbox-impl());
        }
        SemanticsPropertiesKt.onClick(w0, this.p, new a() {
            {
                ClickableSemanticsNode.this = clickableSemanticsNode0;
                super(0);
            }

            public final Boolean invoke() {
                ClickableSemanticsNode.this.r.invoke();
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        if(this.t != null) {
            SemanticsPropertiesKt.onLongClick(w0, this.s, new a() {
                {
                    ClickableSemanticsNode.this = clickableSemanticsNode0;
                    super(0);
                }

                public final Boolean invoke() {
                    a a0 = ClickableSemanticsNode.this.t;
                    if(a0 != null) {
                        a0.invoke();
                    }
                    return true;
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            });
        }
        if(!this.o) {
            SemanticsPropertiesKt.disabled(w0);
        }
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    public final void update-UMe6uN4(boolean z, String s, l l0, a a0, String s1, a a1) {
        this.o = z;
        this.p = s;
        this.q = l0;
        this.r = a0;
        this.s = s1;
        this.t = a1;
    }
}

