package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.content.b;
import java.util.Set;
import kotlin.collections.S0;

public abstract class o0 {
    public static final Set a;
    public static final Set b;

    static {
        o0.a = S0.setOf(b.Companion.getText());
        o0.b = S0.setOf(b.Companion.getAll());
    }

    public static final Set access$getMediaTypesAll$p() {
        return o0.b;
    }

    public static final Set access$getMediaTypesText$p() {
        return o0.a;
    }
}

