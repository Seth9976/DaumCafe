package androidx.glance.semantics;

import java.util.List;
import kotlin.collections.f0;

public abstract class d {
    public static final String getContentDescription(e e0) {
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly");
    }

    public static final String getTestTag(e e0) {
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly");
    }

    public static final void setContentDescription(e e0, String s) {
        List list0 = f0.listOf(s);
        ((SemanticsConfiguration)e0).set(c.INSTANCE.getContentDescription(), list0);
    }

    public static final void setTestTag(e e0, String s) {
        ((SemanticsConfiguration)e0).set(c.INSTANCE.getTestTag(), s);
    }
}

