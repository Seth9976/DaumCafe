package androidx.compose.foundation.text.input.internal;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\r\u001A\u00020\f\u0012\u0006\u0010\u000E\u001A\u00020\u0003\u0012\u0006\u0010\u0010\u001A\u00020\u000F\u0012\u0006\u0010\u0012\u001A\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001A\u00020\u00182\u0006\u0010\u0017\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001AJ\u0013\u0010\u001C\u001A\u00020\u0018*\u00020\u001BH\u0016¢\u0006\u0004\b\u001C\u0010\u001DJj\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\r\u001A\u00020\f2\b\b\u0002\u0010\u000E\u001A\u00020\u00032\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\b\b\u0002\u0010\u0012\u001A\u00020\u0011HÆ\u0001¢\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010!\u001A\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001A\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001A\u0010(\u001A\u00020\u00032\b\u0010\'\u001A\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldCoreModifier;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/text/input/internal/n0;", "", "isFocused", "isDragHovered", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textFieldSelectionState", "Landroidx/compose/ui/graphics/P;", "cursorBrush", "writeable", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "<init>", "(ZZLandroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/graphics/P;ZLandroidx/compose/foundation/ScrollState;Landroidx/compose/foundation/gestures/Orientation;)V", "create", "()Landroidx/compose/foundation/text/input/internal/n0;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/text/input/internal/n0;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "copy", "(ZZLandroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/graphics/P;ZLandroidx/compose/foundation/ScrollState;Landroidx/compose/foundation/gestures/Orientation;)Landroidx/compose/foundation/text/input/internal/TextFieldCoreModifier;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TextFieldCoreModifier extends r0 {
    public static final int $stable;
    public final boolean c;
    public final boolean d;
    public final TextLayoutState e;
    public final TransformedTextFieldState f;
    public final TextFieldSelectionState g;
    public final P h;
    public final boolean i;
    public final ScrollState j;
    public final Orientation k;

    public TextFieldCoreModifier(boolean z, boolean z1, TextLayoutState textLayoutState0, TransformedTextFieldState transformedTextFieldState0, TextFieldSelectionState textFieldSelectionState0, P p0, boolean z2, ScrollState scrollState0, Orientation orientation0) {
        super();
        this.c = z;
        this.d = z1;
        this.e = textLayoutState0;
        this.f = transformedTextFieldState0;
        this.g = textFieldSelectionState0;
        this.h = p0;
        this.i = z2;
        this.j = scrollState0;
        this.k = orientation0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final TextFieldCoreModifier copy(boolean z, boolean z1, TextLayoutState textLayoutState0, TransformedTextFieldState transformedTextFieldState0, TextFieldSelectionState textFieldSelectionState0, P p0, boolean z2, ScrollState scrollState0, Orientation orientation0) {
        return new TextFieldCoreModifier(z, z1, textLayoutState0, transformedTextFieldState0, textFieldSelectionState0, p0, z2, scrollState0, orientation0);
    }

    public static TextFieldCoreModifier copy$default(TextFieldCoreModifier textFieldCoreModifier0, boolean z, boolean z1, TextLayoutState textLayoutState0, TransformedTextFieldState transformedTextFieldState0, TextFieldSelectionState textFieldSelectionState0, P p0, boolean z2, ScrollState scrollState0, Orientation orientation0, int v, Object object0) {
        boolean z3 = (v & 1) == 0 ? z : textFieldCoreModifier0.c;
        boolean z4 = (v & 2) == 0 ? z1 : textFieldCoreModifier0.d;
        TextLayoutState textLayoutState1 = (v & 4) == 0 ? textLayoutState0 : textFieldCoreModifier0.e;
        TransformedTextFieldState transformedTextFieldState1 = (v & 8) == 0 ? transformedTextFieldState0 : textFieldCoreModifier0.f;
        TextFieldSelectionState textFieldSelectionState1 = (v & 16) == 0 ? textFieldSelectionState0 : textFieldCoreModifier0.g;
        P p1 = (v & 0x20) == 0 ? p0 : textFieldCoreModifier0.h;
        boolean z5 = (v & 0x40) == 0 ? z2 : textFieldCoreModifier0.i;
        ScrollState scrollState1 = (v & 0x80) == 0 ? scrollState0 : textFieldCoreModifier0.j;
        return (v & 0x100) == 0 ? textFieldCoreModifier0.copy(z3, z4, textLayoutState1, transformedTextFieldState1, textFieldSelectionState1, p1, z5, scrollState1, orientation0) : textFieldCoreModifier0.copy(z3, z4, textLayoutState1, transformedTextFieldState1, textFieldSelectionState1, p1, z5, scrollState1, textFieldCoreModifier0.k);
    }

    public n0 create() {
        return new n0(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
    }

    @Override  // androidx.compose.ui.node.r0
    public v create() {
        return this.create();
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TextFieldCoreModifier)) {
            return false;
        }
        if(this.c != ((TextFieldCoreModifier)object0).c) {
            return false;
        }
        if(this.d != ((TextFieldCoreModifier)object0).d) {
            return false;
        }
        if(!A.areEqual(this.e, ((TextFieldCoreModifier)object0).e)) {
            return false;
        }
        if(!A.areEqual(this.f, ((TextFieldCoreModifier)object0).f)) {
            return false;
        }
        if(!A.areEqual(this.g, ((TextFieldCoreModifier)object0).g)) {
            return false;
        }
        if(!A.areEqual(this.h, ((TextFieldCoreModifier)object0).h)) {
            return false;
        }
        if(this.i != ((TextFieldCoreModifier)object0).i) {
            return false;
        }
        return A.areEqual(this.j, ((TextFieldCoreModifier)object0).j) ? this.k == ((TextFieldCoreModifier)object0).k : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.k.hashCode() + (this.j.hashCode() + j0.f((this.h.hashCode() + (this.g.hashCode() + (this.f.hashCode() + (this.e.hashCode() + j0.f(Boolean.hashCode(this.c) * 0x1F, 0x1F, this.d)) * 0x1F) * 0x1F) * 0x1F) * 0x1F, 0x1F, this.i)) * 0x1F;
    }

    @Override  // androidx.compose.ui.node.r0
    public void inspectableProperties(N0 n00) {
    }

    @Override  // androidx.compose.ui.node.r0
    public w then(w w0) {
        return super.then(w0);
    }

    @Override
    public String toString() {
        return "TextFieldCoreModifier(isFocused=" + this.c + ", isDragHovered=" + this.d + ", textLayoutState=" + this.e + ", textFieldState=" + this.f + ", textFieldSelectionState=" + this.g + ", cursorBrush=" + this.h + ", writeable=" + this.i + ", scrollState=" + this.j + ", orientation=" + this.k + ')';
    }

    public void update(n0 n00) {
        n00.updateNode(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((n0)v0));
    }
}

