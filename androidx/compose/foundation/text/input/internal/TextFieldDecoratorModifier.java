package androidx.compose.foundation.text.input.internal;

import U7.l;
import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.text.D;
import androidx.compose.foundation.text.input.d;
import androidx.compose.foundation.text.input.g;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001A\u00020\u000B\u0012\u0006\u0010\r\u001A\u00020\u000B\u0012\u0006\u0010\u000F\u001A\u00020\u000E\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0012\u001A\u00020\u000B\u0012\u0006\u0010\u0014\u001A\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0017\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u0019\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u001B\u0010\u001CJ\u0013\u0010\u001E\u001A\u00020\u001A*\u00020\u001DH\u0016¢\u0006\u0004\b\u001E\u0010\u001FJx\u0010 \u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00072\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001A\u00020\u000B2\b\b\u0002\u0010\r\u001A\u00020\u000B2\b\b\u0002\u0010\u000F\u001A\u00020\u000E2\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001A\u00020\u000B2\b\b\u0002\u0010\u0014\u001A\u00020\u0013HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001A\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001A\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010\'J\u001A\u0010*\u001A\u00020\u000B2\b\u0010)\u001A\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+¨\u0006,"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifier;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode;", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/d;", "filter", "", "enabled", "readOnly", "Landroidx/compose/foundation/text/D;", "keyboardOptions", "Landroidx/compose/foundation/text/input/g;", "keyboardActionHandler", "singleLine", "Landroidx/compose/foundation/interaction/o;", "interactionSource", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text/input/d;ZZLandroidx/compose/foundation/text/D;Landroidx/compose/foundation/text/input/g;ZLandroidx/compose/foundation/interaction/o;)V", "create", "()Landroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "copy", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text/input/d;ZZLandroidx/compose/foundation/text/D;Landroidx/compose/foundation/text/input/g;ZLandroidx/compose/foundation/interaction/o;)Landroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifier;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TextFieldDecoratorModifier extends r0 {
    public static final int $stable;
    public final TransformedTextFieldState c;
    public final TextLayoutState d;
    public final TextFieldSelectionState e;
    public final d f;
    public final boolean g;
    public final boolean h;
    public final D i;
    public final boolean j;
    public final o k;

    public TextFieldDecoratorModifier(TransformedTextFieldState transformedTextFieldState0, TextLayoutState textLayoutState0, TextFieldSelectionState textFieldSelectionState0, d d0, boolean z, boolean z1, D d1, g g0, boolean z2, o o0) {
        super();
        this.c = transformedTextFieldState0;
        this.d = textLayoutState0;
        this.e = textFieldSelectionState0;
        this.f = d0;
        this.g = z;
        this.h = z1;
        this.i = d1;
        this.j = z2;
        this.k = o0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final TextFieldDecoratorModifier copy(TransformedTextFieldState transformedTextFieldState0, TextLayoutState textLayoutState0, TextFieldSelectionState textFieldSelectionState0, d d0, boolean z, boolean z1, D d1, g g0, boolean z2, o o0) {
        return new TextFieldDecoratorModifier(transformedTextFieldState0, textLayoutState0, textFieldSelectionState0, d0, z, z1, d1, g0, z2, o0);
    }

    public static TextFieldDecoratorModifier copy$default(TextFieldDecoratorModifier textFieldDecoratorModifier0, TransformedTextFieldState transformedTextFieldState0, TextLayoutState textLayoutState0, TextFieldSelectionState textFieldSelectionState0, d d0, boolean z, boolean z1, D d1, g g0, boolean z2, o o0, int v, Object object0) {
        g g1;
        TransformedTextFieldState transformedTextFieldState1 = (v & 1) == 0 ? transformedTextFieldState0 : textFieldDecoratorModifier0.c;
        TextLayoutState textLayoutState1 = (v & 2) == 0 ? textLayoutState0 : textFieldDecoratorModifier0.d;
        TextFieldSelectionState textFieldSelectionState1 = (v & 4) == 0 ? textFieldSelectionState0 : textFieldDecoratorModifier0.e;
        d d2 = (v & 8) == 0 ? d0 : textFieldDecoratorModifier0.f;
        boolean z3 = (v & 16) == 0 ? z : textFieldDecoratorModifier0.g;
        boolean z4 = (v & 0x20) == 0 ? z1 : textFieldDecoratorModifier0.h;
        D d3 = (v & 0x40) == 0 ? d1 : textFieldDecoratorModifier0.i;
        if((v & 0x80) == 0) {
            g1 = g0;
        }
        else {
            textFieldDecoratorModifier0.getClass();
            g1 = null;
        }
        boolean z5 = (v & 0x100) == 0 ? z2 : textFieldDecoratorModifier0.j;
        return (v & 0x200) == 0 ? textFieldDecoratorModifier0.copy(transformedTextFieldState1, textLayoutState1, textFieldSelectionState1, d2, z3, z4, d3, g1, z5, o0) : textFieldDecoratorModifier0.copy(transformedTextFieldState1, textLayoutState1, textFieldSelectionState1, d2, z3, z4, d3, g1, z5, textFieldDecoratorModifier0.k);
    }

    public TextFieldDecoratorModifierNode create() {
        return new TextFieldDecoratorModifierNode(this.c, this.d, this.e, this.f, this.g, this.h, this.i, null, this.j, this.k);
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
        if(!(object0 instanceof TextFieldDecoratorModifier)) {
            return false;
        }
        if(!A.areEqual(this.c, ((TextFieldDecoratorModifier)object0).c)) {
            return false;
        }
        if(!A.areEqual(this.d, ((TextFieldDecoratorModifier)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((TextFieldDecoratorModifier)object0).e)) {
            return false;
        }
        if(!A.areEqual(this.f, ((TextFieldDecoratorModifier)object0).f)) {
            return false;
        }
        if(this.g != ((TextFieldDecoratorModifier)object0).g) {
            return false;
        }
        if(this.h != ((TextFieldDecoratorModifier)object0).h) {
            return false;
        }
        if(!A.areEqual(this.i, ((TextFieldDecoratorModifier)object0).i)) {
            return false;
        }
        if(!A.areEqual(null, null)) {
            return false;
        }
        return this.j == ((TextFieldDecoratorModifier)object0).j ? A.areEqual(this.k, ((TextFieldDecoratorModifier)object0).k) : false;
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
        int v = this.c.hashCode();
        int v1 = this.d.hashCode();
        int v2 = this.e.hashCode();
        return this.f == null ? this.k.hashCode() + j0.f((this.i.hashCode() + j0.f(j0.f((v2 + (v1 + v * 0x1F) * 0x1F) * 961, 0x1F, this.g), 0x1F, this.h)) * 961, 0x1F, this.j) : this.k.hashCode() + j0.f((this.i.hashCode() + j0.f(j0.f(((v2 + (v1 + v * 0x1F) * 0x1F) * 0x1F + this.f.hashCode()) * 0x1F, 0x1F, this.g), 0x1F, this.h)) * 961, 0x1F, this.j);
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
        return "TextFieldDecoratorModifier(textFieldState=" + this.c + ", textLayoutState=" + this.d + ", textFieldSelectionState=" + this.e + ", filter=" + this.f + ", enabled=" + this.g + ", readOnly=" + this.h + ", keyboardOptions=" + this.i + ", keyboardActionHandler=null, singleLine=" + this.j + ", interactionSource=" + this.k + ')';
    }

    public void update(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0) {
        textFieldDecoratorModifierNode0.updateNode(this.c, this.d, this.e, this.f, this.g, this.h, this.i, null, this.j, this.k);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((TextFieldDecoratorModifierNode)v0));
    }
}

