package kotlin.text;

import kotlin.jvm.internal.s;

public final class a {
    public a(s s0) {
        super();
    }

    public final CharCategory valueOf(int v) {
        if(v >= 0 && v < 17) {
            return (CharCategory)CharCategory.getEntries().get(v);
        }
        if(18 > v || v >= 0x1F) {
            throw new IllegalArgumentException("Category #" + v + " is not defined.");
        }
        return (CharCategory)CharCategory.getEntries().get(v - 1);
    }
}

