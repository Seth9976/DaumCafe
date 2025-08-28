package androidx.compose.ui.text.input;

import kotlin.jvm.internal.G;

public final class o implements i {
    public static final int $stable;

    public o() {
        super();
    }

    @Override  // androidx.compose.ui.text.input.i
    public void applyTo(m m0) {
        m0.commitComposition$ui_text_release();
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof o;
    }

    @Override
    public int hashCode() {
        return G.getOrCreateKotlinClass(o.class).hashCode();
    }

    @Override
    public String toString() {
        return "FinishComposingTextCommand()";
    }
}

