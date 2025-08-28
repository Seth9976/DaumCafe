package androidx.compose.foundation.text.input.internal.selection;

import U7.l;
import U7.p;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.layout.A0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.f1;
import androidx.compose.ui.node.m;
import androidx.compose.ui.node.r;
import androidx.compose.ui.semantics.w;

public abstract class h extends m implements A0, f1, r {
    public static final int $stable;

    public h() {
        super();
    }

    @Override  // androidx.compose.ui.layout.A0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.layout.A0
    public boolean any(l l0) {
        return super.any(l0);
    }

    @Override  // androidx.compose.ui.node.f1
    public void applySemantics(w w0) {
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
    }

    @Override  // androidx.compose.ui.layout.A0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.A0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldClearDescendantSemantics() {
        return f1.super.getShouldClearDescendantSemantics();
    }

    @Override  // androidx.compose.ui.node.f1
    public boolean getShouldMergeDescendantSemantics() {
        return f1.super.getShouldMergeDescendantSemantics();
    }

    @Override  // androidx.compose.ui.layout.A0
    public void onGloballyPositioned(N n0) {
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    @Override  // androidx.compose.ui.layout.A0
    public androidx.compose.ui.w then(androidx.compose.ui.w w0) {
        return super.then(w0);
    }

    public abstract void update(TransformedTextFieldState arg1, TextFieldSelectionState arg2, TextLayoutState arg3, boolean arg4);
}

