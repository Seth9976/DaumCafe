package androidx.compose.foundation.text.input.internal;

import U7.l;
import U7.p;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.node.r0;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.v;
import androidx.compose.ui.w;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\f\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001F\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u000B\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u000F\u0010\u0010J\u0013\u0010\u0012\u001A\u00020\u000E*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001A\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J.\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001A\u0010\u001BJ\u0010\u0010\u001D\u001A\u00020\u001CHÖ\u0001¢\u0006\u0004\b\u001D\u0010\u001EJ\u0010\u0010 \u001A\u00020\u001FHÖ\u0001¢\u0006\u0004\b \u0010!J\u001A\u0010%\u001A\u00020$2\b\u0010#\u001A\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\'\u0010(\u001A\u0004\b)\u0010\u0015R\u0017\u0010\u0006\u001A\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001A\u0004\b,\u0010\u0017R\u0017\u0010\b\u001A\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001A\u0004\b/\u0010\u0019¨\u00060"}, d2 = {"Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifier;", "Landroidx/compose/ui/node/r0;", "Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode;", "Landroidx/compose/foundation/text/input/internal/V;", "serviceAdapter", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "legacyTextFieldState", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "textFieldSelectionManager", "<init>", "(Landroidx/compose/foundation/text/input/internal/V;Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;)V", "create", "()Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode;", "node", "Lkotlin/L;", "update", "(Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode;)V", "Landroidx/compose/ui/platform/N0;", "inspectableProperties", "(Landroidx/compose/ui/platform/N0;)V", "component1", "()Landroidx/compose/foundation/text/input/internal/V;", "component2", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", "component3", "()Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "copy", "(Landroidx/compose/foundation/text/input/internal/V;Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;)Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifier;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/foundation/text/input/internal/V;", "getServiceAdapter", "d", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "getLegacyTextFieldState", "e", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "getTextFieldSelectionManager", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class LegacyAdaptingPlatformTextInputModifier extends r0 {
    public final V c;
    public final LegacyTextFieldState d;
    public final TextFieldSelectionManager e;

    public LegacyAdaptingPlatformTextInputModifier(V v0, LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0) {
        super();
        this.c = v0;
        this.d = legacyTextFieldState0;
        this.e = textFieldSelectionManager0;
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.node.r0
    public boolean any(l l0) {
        return super.any(l0);
    }

    public final V component1() {
        return this.c;
    }

    public final LegacyTextFieldState component2() {
        return this.d;
    }

    public final TextFieldSelectionManager component3() {
        return this.e;
    }

    public final LegacyAdaptingPlatformTextInputModifier copy(V v0, LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0) {
        return new LegacyAdaptingPlatformTextInputModifier(v0, legacyTextFieldState0, textFieldSelectionManager0);
    }

    public static LegacyAdaptingPlatformTextInputModifier copy$default(LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier0, V v0, LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v0 = legacyAdaptingPlatformTextInputModifier0.c;
        }
        if((v1 & 2) != 0) {
            legacyTextFieldState0 = legacyAdaptingPlatformTextInputModifier0.d;
        }
        if((v1 & 4) != 0) {
            textFieldSelectionManager0 = legacyAdaptingPlatformTextInputModifier0.e;
        }
        return legacyAdaptingPlatformTextInputModifier0.copy(v0, legacyTextFieldState0, textFieldSelectionManager0);
    }

    public LegacyAdaptingPlatformTextInputModifierNode create() {
        return new LegacyAdaptingPlatformTextInputModifierNode(this.c, this.d, this.e);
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
        if(!(object0 instanceof LegacyAdaptingPlatformTextInputModifier)) {
            return false;
        }
        if(!A.areEqual(this.c, ((LegacyAdaptingPlatformTextInputModifier)object0).c)) {
            return false;
        }
        return A.areEqual(this.d, ((LegacyAdaptingPlatformTextInputModifier)object0).d) ? A.areEqual(this.e, ((LegacyAdaptingPlatformTextInputModifier)object0).e) : false;
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.node.r0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final LegacyTextFieldState getLegacyTextFieldState() {
        return this.d;
    }

    public final V getServiceAdapter() {
        return this.c;
    }

    public final TextFieldSelectionManager getTextFieldSelectionManager() {
        return this.e;
    }

    @Override  // androidx.compose.ui.node.r0
    public int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() + this.c.hashCode() * 0x1F) * 0x1F;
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
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.c + ", legacyTextFieldState=" + this.d + ", textFieldSelectionManager=" + this.e + ')';
    }

    public void update(LegacyAdaptingPlatformTextInputModifierNode legacyAdaptingPlatformTextInputModifierNode0) {
        legacyAdaptingPlatformTextInputModifierNode0.setServiceAdapter(this.c);
        legacyAdaptingPlatformTextInputModifierNode0.setLegacyTextFieldState(this.d);
        legacyAdaptingPlatformTextInputModifierNode0.setTextFieldSelectionManager(this.e);
    }

    @Override  // androidx.compose.ui.node.r0
    public void update(v v0) {
        this.update(((LegacyAdaptingPlatformTextInputModifierNode)v0));
    }
}

