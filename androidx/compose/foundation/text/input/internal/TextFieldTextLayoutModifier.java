package androidx.compose.foundation.text.input.internal;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\n\u001A\u00020\t\u0012\"\u0010\u0010\u001A\u001E\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000E0\r\u0012\u0004\u0012\u00020\u000F\u0018\u00010\u000B¢\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001A\u00020\u000F2\u0006\u0010\u0015\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001A\u00020\u000F*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001AJ^\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\n\u001A\u00020\t2$\b\u0002\u0010\u0010\u001A\u001E\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000E0\r\u0012\u0004\u0012\u00020\u000F\u0018\u00010\u000BHÆ\u0001¢\u0006\u0004\b\u001B\u0010\u001CJ\u0010\u0010\u001E\u001A\u00020\u001DHÖ\u0001¢\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010!\u001A\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001A\u0010%\u001A\u00020\t2\b\u0010$\u001A\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&¨\u0006\'"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifier;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode;", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/ui/text/k0;", "textStyle", "", "singleLine", "Lkotlin/Function2;", "Lg0/e;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/a0;", "Lkotlin/L;", "onTextLayout", "<init>", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/k0;ZLU7/p;)V", "create", "()Landroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode;", "node", "update", "(Landroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "copy", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/k0;ZLU7/p;)Landroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifier;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TextFieldTextLayoutModifier extends r0 {
    public static final int $stable;
    public final TextLayoutState c;
    public final TransformedTextFieldState d;
    public final k0 e;
    public final boolean f;
    public final p g;

    public TextFieldTextLayoutModifier(TextLayoutState textLayoutState0, TransformedTextFieldState transformedTextFieldState0, k0 k00, boolean z, p p0) {
        super();
        this.c = textLayoutState0;
        this.d = transformedTextFieldState0;
        this.e = k00;
        this.f = z;
        this.g = p0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final TextFieldTextLayoutModifier copy(TextLayoutState textLayoutState0, TransformedTextFieldState transformedTextFieldState0, k0 k00, boolean z, p p0) {
        return new TextFieldTextLayoutModifier(textLayoutState0, transformedTextFieldState0, k00, z, p0);
    }

    public static TextFieldTextLayoutModifier copy$default(TextFieldTextLayoutModifier textFieldTextLayoutModifier0, TextLayoutState textLayoutState0, TransformedTextFieldState transformedTextFieldState0, k0 k00, boolean z, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            textLayoutState0 = textFieldTextLayoutModifier0.c;
        }
        if((v & 2) != 0) {
            transformedTextFieldState0 = textFieldTextLayoutModifier0.d;
        }
        if((v & 4) != 0) {
            k00 = textFieldTextLayoutModifier0.e;
        }
        if((v & 8) != 0) {
            z = textFieldTextLayoutModifier0.f;
        }
        if((v & 16) != 0) {
            p0 = textFieldTextLayoutModifier0.g;
        }
        return textFieldTextLayoutModifier0.copy(textLayoutState0, transformedTextFieldState0, k00, z, p0);
    }

    public TextFieldTextLayoutModifierNode create() {
        return new TextFieldTextLayoutModifierNode(this.c, this.d, this.e, this.f, this.g);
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
        if(!(object0 instanceof TextFieldTextLayoutModifier)) {
            return false;
        }
        if(!A.areEqual(this.c, ((TextFieldTextLayoutModifier)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((TextFieldTextLayoutModifier)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((TextFieldTextLayoutModifier)object0).e)) {
            return false;
        }
        return this.f == ((TextFieldTextLayoutModifier)object0).f ? A.areEqual(this.g, ((TextFieldTextLayoutModifier)object0).g) : false;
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
        int v = j0.f((this.e.hashCode() + (this.d.hashCode() + this.c.hashCode() * 0x1F) * 0x1F) * 0x1F, 0x1F, this.f);
        return this.g == null ? v : v + this.g.hashCode();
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
        return "TextFieldTextLayoutModifier(textLayoutState=" + this.c + ", textFieldState=" + this.d + ", textStyle=" + this.e + ", singleLine=" + this.f + ", onTextLayout=" + this.g + ')';
    }

    public void update(TextFieldTextLayoutModifierNode textFieldTextLayoutModifierNode0) {
        textFieldTextLayoutModifierNode0.updateNode(this.c, this.d, this.e, this.f, this.g);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((TextFieldTextLayoutModifierNode)v0));
    }
}

