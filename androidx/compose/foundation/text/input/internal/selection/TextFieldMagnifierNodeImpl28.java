package androidx.compose.foundation.text.input.internal.selection;

import O.i;
import U7.l;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.MagnifierNode;
import androidx.compose.foundation.Z;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.w;
import g0.A;
import g0.B;
import g0.e;
import g0.q;
import kotlin.L;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;

public final class TextFieldMagnifierNodeImpl28 extends h implements androidx.compose.ui.node.h {
    public static final int $stable;
    public TransformedTextFieldState q;
    public TextFieldSelectionState r;
    public TextLayoutState s;
    public boolean t;
    public final D0 u;
    public final Animatable v;
    public final MagnifierNode w;
    public N0 x;

    public TextFieldMagnifierNodeImpl28(TransformedTextFieldState transformedTextFieldState0, TextFieldSelectionState textFieldSelectionState0, TextLayoutState textLayoutState0, boolean z) {
        super();
        this.q = transformedTextFieldState0;
        this.r = textFieldSelectionState0;
        this.s = textLayoutState0;
        this.t = z;
        D0 d00 = S1.mutableStateOf$default(A.box-impl(A.Companion.getZero-YbymL2g()), null, 2, null);
        this.u = d00;
        this.v = new Animatable(i.box-impl(g.calculateSelectionMagnifierCenterAndroid-hUlJWOE(this.q, this.r, this.s, ((A)d00.getValue()).unbox-impl())), SelectionMagnifierKt.getUnspecifiedSafeOffsetVectorConverter(), i.box-impl(SelectionMagnifierKt.getOffsetDisplacementThreshold()), null, 8, null);
        this.w = (MagnifierNode)this.b(new MagnifierNode(new l() {
            {
                TextFieldMagnifierNodeImpl28.this = textFieldMagnifierNodeImpl280;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return i.box-impl(this.invoke-tuRUvjQ(((e)object0)));
            }

            public final long invoke-tuRUvjQ(e e0) {
                return ((i)TextFieldMagnifierNodeImpl28.access$getAnimatable$p(TextFieldMagnifierNodeImpl28.this).getValue()).unbox-impl();
            }
        }, null, new l() {
            {
                TextFieldMagnifierNodeImpl28.this = textFieldMagnifierNodeImpl280;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-EaSLcWc(((q)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-EaSLcWc(long v) {
                e e0 = (e)androidx.compose.ui.node.i.currentValueOf(TextFieldMagnifierNodeImpl28.this, CompositionLocalsKt.getLocalDensity());
                long v1 = B.IntSize(e0.roundToPx-0680j_4(q.getWidth-D9Ej5fM(v)), e0.roundToPx-0680j_4(q.getHeight-D9Ej5fM(v)));
                TextFieldMagnifierNodeImpl28.access$setMagnifierSize-ozmzZPI(TextFieldMagnifierNodeImpl28.this, v1);
            }
        }, 0.0f, true, 0L, 0.0f, 0.0f, false, null, 1002, null));
    }

    public static final Animatable access$getAnimatable$p(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl280) {
        return textFieldMagnifierNodeImpl280.v;
    }

    public static final long access$getMagnifierSize-YbymL2g(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl280) {
        return ((A)textFieldMagnifierNodeImpl280.u.getValue()).unbox-impl();
    }

    public static final TextFieldSelectionState access$getTextFieldSelectionState$p(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl280) {
        return textFieldMagnifierNodeImpl280.r;
    }

    public static final TransformedTextFieldState access$getTextFieldState$p(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl280) {
        return textFieldMagnifierNodeImpl280.q;
    }

    public static final TextLayoutState access$getTextLayoutState$p(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl280) {
        return textFieldMagnifierNodeImpl280.s;
    }

    public static final boolean access$getVisible$p(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl280) {
        return textFieldMagnifierNodeImpl280.t;
    }

    public static final void access$setMagnifierSize-ozmzZPI(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl280, long v) {
        A a0 = A.box-impl(v);
        textFieldMagnifierNodeImpl280.u.setValue(a0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public boolean any(l l0) {
        return super.any(l0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public void applySemantics(w w0) {
        this.w.applySemantics(w0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public void draw(f f0) {
        ((Y)f0).drawContent();
        this.w.draw(((Y)f0));
    }

    public final void e() {
        N0 n00 = this.x;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.x = null;
        if(!Z.isPlatformMagnifierSupported$default(0, 1, null)) {
            return;
        }
        this.x = kotlinx.coroutines.l.launch$default(this.getCoroutineScope(), null, null, new TextFieldMagnifierNodeImpl28.restartAnimationJob.1(this, null), 3, null);
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public boolean getShouldMergeDescendantSemantics() {
        return super.getShouldMergeDescendantSemantics();
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.e();
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public void onGloballyPositioned(N n0) {
        this.w.onGloballyPositioned(n0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public void onMeasureResultChanged() {
        super.onMeasureResultChanged();
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public androidx.compose.ui.w then(androidx.compose.ui.w w0) {
        return super.then(w0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.selection.h
    public void update(TransformedTextFieldState transformedTextFieldState0, TextFieldSelectionState textFieldSelectionState0, TextLayoutState textLayoutState0, boolean z) {
        TransformedTextFieldState transformedTextFieldState1 = this.q;
        TextFieldSelectionState textFieldSelectionState1 = this.r;
        TextLayoutState textLayoutState1 = this.s;
        boolean z1 = this.t;
        this.q = transformedTextFieldState0;
        this.r = textFieldSelectionState0;
        this.s = textLayoutState0;
        this.t = z;
        if(!kotlin.jvm.internal.A.areEqual(transformedTextFieldState0, transformedTextFieldState1) || !kotlin.jvm.internal.A.areEqual(textFieldSelectionState0, textFieldSelectionState1) || !kotlin.jvm.internal.A.areEqual(textLayoutState0, textLayoutState1) || z != z1) {
            this.e();
        }
    }
}

