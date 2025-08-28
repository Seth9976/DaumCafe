package androidx.compose.ui.text.input;

import kotlin.jvm.internal.G;

public final class f implements i {
    public static final int $stable;

    public f() {
        super();
    }

    @Override  // androidx.compose.ui.text.input.i
    public void applyTo(m m0) {
        m0.replace$ui_text_release(0, m0.getLength$ui_text_release(), "");
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof f;
    }

    @Override
    public int hashCode() {
        return G.getOrCreateKotlinClass(f.class).hashCode();
    }

    @Override
    public String toString() {
        return "DeleteAllCommand()";
    }
}

