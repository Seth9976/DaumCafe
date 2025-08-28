package j8;

import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader.Kind;

public final class a {
    public a(s s0) {
        super();
    }

    public final KotlinClassHeader.Kind getById(int v) {
        KotlinClassHeader.Kind kotlinClassHeader$Kind0 = (KotlinClassHeader.Kind)KotlinClassHeader.Kind.access$getEntryById$cp().get(v);
        return kotlinClassHeader$Kind0 == null ? KotlinClassHeader.Kind.UNKNOWN : kotlinClassHeader$Kind0;
    }
}

