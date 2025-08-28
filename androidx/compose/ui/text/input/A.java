package androidx.compose.ui.text.input;

import androidx.compose.ui.text.o;
import kotlin.jvm.internal.G;

public final class a implements i {
    public static final int $stable;

    public a() {
        super();
    }

    @Override  // androidx.compose.ui.text.input.i
    public void applyTo(m m0) {
        if(m0.hasComposition$ui_text_release()) {
            m0.delete$ui_text_release(m0.getCompositionStart$ui_text_release(), m0.getCompositionEnd$ui_text_release());
            return;
        }
        switch(m0.getCursor$ui_text_release()) {
            case -1: {
                m0.setCursor$ui_text_release(m0.getSelectionStart$ui_text_release());
                m0.delete$ui_text_release(m0.getSelectionStart$ui_text_release(), m0.getSelectionEnd$ui_text_release());
                return;
            }
            case 0: {
                return;
            }
            default: {
                m0.delete$ui_text_release(o.findPrecedingBreak(m0.toString(), m0.getCursor$ui_text_release()), m0.getCursor$ui_text_release());
            }
        }
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof a;
    }

    @Override
    public int hashCode() {
        return G.getOrCreateKotlinClass(a.class).hashCode();
    }

    @Override
    public String toString() {
        return "BackspaceCommand()";
    }
}

