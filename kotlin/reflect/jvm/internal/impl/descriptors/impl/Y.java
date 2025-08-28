package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.resolve.j;
import kotlin.reflect.jvm.internal.impl.resolve.u;

public final class y extends j {
    public final LinkedHashSet a;

    public y(LinkedHashSet linkedHashSet0) {
        this.a = linkedHashSet0;
        super();
    }

    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: {
                arr_object[0] = "fromSuper";
                break;
            }
            case 2: {
                arr_object[0] = "fromCurrent";
                break;
            }
            default: {
                arr_object[0] = "fakeOverride";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        arr_object[2] = v == 1 || v == 2 ? "conflict" : "addFakeOverride";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.k
    public void addFakeOverride(c c0) {
        if(c0 != null) {
            u.resolveUnknownVisibilityForMember(c0, null);
            this.a.add(c0);
            return;
        }
        y.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.j
    public final void conflict(c c0, c c1) {
        if(c0 != null) {
            if(c1 != null) {
                return;
            }
            y.a(2);
            throw null;
        }
        y.a(1);
        throw null;
    }
}

