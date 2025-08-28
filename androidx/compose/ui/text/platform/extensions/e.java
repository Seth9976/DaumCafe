package androidx.compose.ui.text.platform.extensions;

import android.text.style.TtsSpan.VerbatimBuilder;
import android.text.style.TtsSpan;
import androidx.compose.ui.text.n0;
import androidx.compose.ui.text.p0;
import kotlin.NoWhenBranchMatchedException;

public abstract class e {
    public static final TtsSpan toSpan(n0 n00) {
        if(!(n00 instanceof p0)) {
            throw new NoWhenBranchMatchedException();
        }
        return e.toSpan(((p0)n00));
    }

    public static final TtsSpan toSpan(p0 p00) {
        return new TtsSpan.VerbatimBuilder(p00.getVerbatim()).build();
    }
}

