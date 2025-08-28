package androidx.compose.foundation.selection;

import androidx.compose.foundation.Y;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.u;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.semantics.w;
import kotlin.jvm.internal.s;

public final class a extends u {
    public boolean H;

    public a(boolean z, o o0, Y y0, boolean z1, l l0, U7.a a0, s s0) {
        super(o0, y0, z1, null, l0, a0, null);
        this.H = z;
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(w w0) {
        SemanticsPropertiesKt.setSelected(w0, this.H);
    }

    @Override  // androidx.compose.foundation.u
    public boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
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

    public final void update-QzZPfjk(boolean z, o o0, Y y0, boolean z1, l l0, U7.a a0) {
        if(this.H != z) {
            this.H = z;
            g1.invalidateSemantics(this);
        }
        this.update-QzZPfjk(o0, y0, z1, null, l0, a0);
    }
}

