package androidx.compose.material3;

import U7.a;
import U7.l;
import U7.q;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D0;
import androidx.compose.ui.focus.A;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.W;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.platform.r1;
import androidx.compose.ui.w;
import g0.c;
import g0.d;
import kotlin.L;

public final class ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox.scope.1.1 extends v0 {
    public final FocusRequester a;
    public final boolean b;
    public final String c;
    public final String d;
    public final String e;
    public final r1 f;
    public final D0 g;
    public final l h;
    public final A0 i;
    public final A0 j;

    public ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox.scope.1.1(FocusRequester focusRequester0, boolean z, String s, String s1, String s2, r1 r10, D0 d00, l l0, A0 a00, A0 a01) {
        this.a = focusRequester0;
        this.b = z;
        this.c = s;
        this.d = s1;
        this.e = s2;
        this.f = r10;
        this.g = d00;
        this.h = l0;
        this.i = a00;
        this.j = a01;
        super();
    }

    @Override  // androidx.compose.material3.ExposedDropdownMenuBoxScope
    public w exposedDropdownSize(w w0, boolean z) {
        return W.layout(w0, new q(this.i, this.j) {
            final A0 $anchorWidth$delegate;
            final boolean $matchTextFieldWidth;
            final A0 $menuMaxHeight$delegate;

            {
                this.$matchTextFieldWidth = z;
                this.$anchorWidth$delegate = a00;
                this.$menuMaxHeight$delegate = a01;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke-3p2s80s(((q0)object0), ((m0)object1), ((c)object2).unbox-impl());
            }

            public final o0 invoke-3p2s80s(q0 q00, m0 m00, long v) {
                int v1 = d.constrainWidth-K40F9xA(v, ExposedDropdownMenu_androidKt.access$ExposedDropdownMenuBox$lambda$5(this.$anchorWidth$delegate));
                int v2 = d.constrainHeight-K40F9xA(v, ExposedDropdownMenu_androidKt.access$ExposedDropdownMenuBox$lambda$8(this.$menuMaxHeight$delegate));
                int v3 = this.$matchTextFieldWidth ? v1 : c.getMinWidth-impl(v);
                if(!this.$matchTextFieldWidth) {
                    v1 = c.getMaxWidth-impl(v);
                }
                N0 n00 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, v3, v1, 0, v2, 4, null));
                return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l() {
                    final N0 $placeable;

                    {
                        this.$placeable = n00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((M0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(M0 m00) {
                        M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
                    }
                }, 4, null);
            }
        });
    }

    @Override  // androidx.compose.material3.ExposedDropdownMenuBoxScope
    public String getAnchorType-Mg6Rgbw$material3_release() {
        return ((Y0)this.g.getValue()).unbox-impl();
    }

    @Override  // androidx.compose.material3.ExposedDropdownMenuBoxScope
    public w menuAnchor-fsE2BvY(w w0, String s, boolean z) {
        w w1 = A.focusRequester(w0, this.a);
        if(!z) {
            return w1.then(w.Companion);
        }
        androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox.scope.1.1.menuAnchor.1 exposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$10 = new a(s, this.h, this.b) {
            final D0 $anchorTypeState;
            final boolean $expanded;
            final l $onExpandedChange;
            final String $type;

            {
                this.$anchorTypeState = d00;
                this.$type = s;
                this.$onExpandedChange = l0;
                this.$expanded = z;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                Y0 y00 = Y0.box-impl(this.$type);
                this.$anchorTypeState.setValue(y00);
                this.$onExpandedChange.invoke(Boolean.valueOf(!this.$expanded));
            }
        };
        return w1.then(ExposedDropdownMenu_androidKt.access$expandable-Gq7TBQ4(w.Companion, this.b, exposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$10, s, this.c, this.d, this.e, this.f));
    }
}

