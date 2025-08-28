package androidx.compose.foundation.text.modifiers;

import B.e;
import O.r;
import U7.a;
import Z7.B;
import androidx.compose.foundation.text.j0;
import androidx.compose.foundation.text.selection.I;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.foundation.text.selection.i;
import androidx.compose.foundation.text.selection.l;
import androidx.compose.foundation.text.selection.o;
import androidx.compose.runtime.p1;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.input.pointer.u;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class SelectionController implements p1 {
    public static final int $stable = 8;
    public final long b;
    public final I c;
    public final long d;
    public n e;
    public l f;
    public final w g;

    public SelectionController(long v, I i0, long v1, n n0, int v2, s s0) {
        this(v, i0, v1, ((v2 & 8) == 0 ? n0 : n.Companion.getEmpty()), null);
    }

    public SelectionController(long v, I i0, long v1, n n0, s s0) {
        super();
        this.b = v;
        this.c = i0;
        this.d = v1;
        this.e = n0;
        this.g = u.pointerHoverIcon$default(androidx.compose.foundation.text.modifiers.l.access$makeSelectionModifier(i0, v, new SelectionController.modifier.1(this)), j0.getTextPointerIcon(), false, 2, null);
    }

    public final void draw(DrawScope drawScope0) {
        o o0 = (o)((SelectionRegistrarImpl)this.c).getSubselections().get(this.b);
        if(o0 == null) {
            return;
        }
        int v = o0.getHandlesCrossed() ? o0.getEnd().getOffset() : o0.getStart().getOffset();
        int v1 = o0.getHandlesCrossed() ? o0.getStart().getOffset() : o0.getEnd().getOffset();
        if(v == v1) {
            return;
        }
        int v2 = this.f == null ? 0 : ((i)this.f).getLastVisibleOffset();
        U0 u00 = this.e.getPathForRange(B.coerceAtMost(v, v2), B.coerceAtMost(v1, v2));
        if(u00 == null) {
            return;
        }
        if(this.e.getShouldClip()) {
            float f = r.getWidth-impl(drawScope0.getSize-NH-jbRc());
            float f1 = r.getHeight-impl(drawScope0.getSize-NH-jbRc());
            int v3 = Z.Companion.getIntersect-rtfAjoo();
            b b0 = (b)drawScope0.getDrawContext();
            long v4 = b0.getSize-NH-jbRc();
            b0.getCanvas().save();
            try {
                ((d)b0.getTransform()).clipRect-N_I0leg(0.0f, 0.0f, f, f1, v3);
                DrawScope.drawPath-LG529CI$default(drawScope0, u00, this.d, 0.0f, null, null, 0, 60, null);
            }
            catch(Throwable throwable0) {
                e.A(b0, v4);
                throw throwable0;
            }
            e.A(b0, v4);
            return;
        }
        DrawScope.drawPath-LG529CI$default(drawScope0, u00, this.d, 0.0f, null, null, 0, 60, null);
    }

    public final w getModifier() {
        return this.g;
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
        l l0 = this.f;
        if(l0 != null) {
            ((SelectionRegistrarImpl)this.c).unsubscribe(l0);
            this.f = null;
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        l l0 = this.f;
        if(l0 != null) {
            ((SelectionRegistrarImpl)this.c).unsubscribe(l0);
            this.f = null;
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
        androidx.compose.foundation.text.modifiers.SelectionController.onRemembered.1 selectionController$onRemembered$10 = new a() {
            {
                SelectionController.this = selectionController0;
                super(0);
            }

            public final N invoke() {
                return SelectionController.this.e.getLayoutCoordinates();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        androidx.compose.foundation.text.modifiers.SelectionController.onRemembered.2 selectionController$onRemembered$20 = new a() {
            {
                SelectionController.this = selectionController0;
                super(0);
            }

            public final a0 invoke() {
                return SelectionController.this.e.getTextLayoutResult();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        i i0 = new i(this.b, selectionController$onRemembered$10, selectionController$onRemembered$20);
        this.f = ((SelectionRegistrarImpl)this.c).subscribe(i0);
    }

    public final void updateGlobalPosition(N n0) {
        this.e = n.copy$default(this.e, n0, null, 2, null);
        ((SelectionRegistrarImpl)this.c).notifyPositionChange(this.b);
    }

    public final void updateTextLayout(a0 a00) {
        a0 a01 = this.e.getTextLayoutResult();
        if(a01 != null && !A.areEqual(a01.getLayoutInput().getText(), a00.getLayoutInput().getText())) {
            ((SelectionRegistrarImpl)this.c).notifySelectableChange(this.b);
        }
        this.e = n.copy$default(this.e, null, a00, 1, null);
    }
}

