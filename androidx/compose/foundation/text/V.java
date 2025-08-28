package androidx.compose.foundation.text;

import U7.l;

public abstract class v {
    public static final u a;

    static {
        v.a = new u(v.commonKeyMapping(KeyMappingKt.defaultKeyMapping.1.INSTANCE));
    }

    public static final s commonKeyMapping(l l0) {
        return new t(l0);
    }

    public static final s getDefaultKeyMapping() {
        return v.a;
    }
}

