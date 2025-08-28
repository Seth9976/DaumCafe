package androidx.compose.ui.text;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class q extends r {
    public static final int $stable = 8;
    public final String a;
    public final b0 b;

    public q(String s, b0 b00, s s1) {
        super(null);
        this.a = s;
        this.b = b00;
    }

    public q(String s, b0 b00, s s1, int v, kotlin.jvm.internal.s s2) {
        if((v & 2) != 0) {
            b00 = null;
        }
        if((v & 4) != 0) {
            s1 = null;
        }
        this(s, b00, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof q)) {
            return false;
        }
        if(!A.areEqual(this.a, ((q)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.getStyles(), ((q)object0).getStyles())) {
            return false;
        }
        ((q)object0).getLinkInteractionListener();
        return A.areEqual(null, null);
    }

    @Override  // androidx.compose.ui.text.r
    public s getLinkInteractionListener() [...] // Inlined contents

    @Override  // androidx.compose.ui.text.r
    public b0 getStyles() {
        return this.b;
    }

    public final String getUrl() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        b0 b00 = this.getStyles();
        return b00 == null ? v * 961 : (v * 0x1F + b00.hashCode()) * 0x1F;
    }

    @Override
    public String toString() {
        return j0.q(new StringBuilder("LinkAnnotation.Url(url="), this.a, ')');
    }
}

