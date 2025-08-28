package androidx.compose.foundation.selection;

import U7.a;
import U7.l;
import androidx.compose.foundation.Y;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.u;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import kotlin.jvm.internal.s;

public final class b extends u {
    public boolean H;
    public l I;
    public final a J;

    public b(boolean z, o o0, Y y0, boolean z1, androidx.compose.ui.semantics.l l0, l l1, s s0) {
        super(o0, y0, z1, null, l0, new ToggleableNode.1(l1, z), null);
        this.H = z;
        this.I = l1;
        this.J = new ToggleableNode._onClick.1(this);
    }

    public static final l access$getOnValueChange$p(b b0) {
        return b0.I;
    }

    public static final boolean access$getValue$p(b b0) {
        return b0.H;
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(w w0) {
        SemanticsPropertiesKt.setToggleableState(w0, a0.a.ToggleableState(this.H));
    }

    @Override  // androidx.compose.foundation.u
    public boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    public final a get_onClick() {
        return this.J;
    }

    @Override  // androidx.compose.foundation.u
    public boolean interceptOutOfBoundsChildEvents() {
        return super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.foundation.u
    public void onDensityChange() {
        super.onDensityChange();
    }

    @Override  // androidx.compose.foundation.u
    public void onViewConfigurationChange() {
        super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.foundation.u
    public boolean sharePointerInputWithSiblings() {
        return super.sharePointerInputWithSiblings();
    }

    public final void update-QzZPfjk(boolean z, o o0, Y y0, boolean z1, androidx.compose.ui.semantics.l l0, l l1) {
        if(this.H != z) {
            this.H = z;
            g1.invalidateSemantics(this);
        }
        this.I = l1;
        this.update-QzZPfjk(o0, y0, z1, null, l0, this.J);
    }
}

