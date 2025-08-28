package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.h0;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.font.q;
import kotlin.f;

public final class d0 implements p {
    public static final int $stable = 8;
    public final Context a;

    public d0(Context context0) {
        super();
        this.a = context0;
    }

    @f
    public Typeface load(q q0) {
        if(!(q0 instanceof h0)) {
            throw new IllegalArgumentException("Unknown font type: " + q0);
        }
        int v = ((h0)q0).getResId();
        return e0.INSTANCE.create(this.a, v);
    }

    @Override  // androidx.compose.ui.text.font.p
    public Object load(q q0) {
        return this.load(q0);
    }
}

