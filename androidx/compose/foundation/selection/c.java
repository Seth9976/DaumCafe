package androidx.compose.foundation.selection;

import U7.a;
import androidx.compose.foundation.Y;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.u;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.internal.s;

public final class c extends u {
    public ToggleableState H;

    public c(ToggleableState toggleableState0, o o0, Y y0, boolean z, l l0, a a0, s s0) {
        super(o0, y0, z, null, l0, a0, null);
        this.H = toggleableState0;
    }

    @Override  // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(w w0) {
        SemanticsPropertiesKt.setToggleableState(w0, this.H);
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

    public final void update-QzZPfjk(ToggleableState toggleableState0, o o0, Y y0, boolean z, l l0, a a0) {
        if(this.H != toggleableState0) {
            this.H = toggleableState0;
            g1.invalidateSemantics(this);
        }
        this.update-QzZPfjk(o0, y0, z, null, l0, a0);
    }
}

