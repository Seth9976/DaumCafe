package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.resolve.j;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;

public final class b extends j {
    public final u a;
    public final LinkedHashSet b;
    public final boolean c;

    public b(u u0, LinkedHashSet linkedHashSet0, boolean z) {
        this.a = u0;
        this.b = linkedHashSet0;
        this.c = z;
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
            case 3: {
                arr_object[0] = "member";
                break;
            }
            case 4: {
                arr_object[0] = "overridden";
                break;
            }
            default: {
                arr_object[0] = "fakeOverride";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        switch(v) {
            case 1: 
            case 2: {
                arr_object[2] = "conflict";
                break;
            }
            case 3: 
            case 4: {
                arr_object[2] = "setOverriddenDescriptors";
                break;
            }
            default: {
                arr_object[2] = "addFakeOverride";
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.k
    public void addFakeOverride(c c0) {
        if(c0 != null) {
            kotlin.reflect.jvm.internal.impl.resolve.u.resolveUnknownVisibilityForMember(c0, new a(this));
            this.b.add(c0);
            return;
        }
        b.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.j
    public void conflict(c c0, c c1) {
        if(c0 != null) {
            if(c1 != null) {
                return;
            }
            b.a(2);
            throw null;
        }
        b.a(1);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.k
    public void setOverriddenDescriptors(c c0, Collection collection0) {
        if(c0 != null) {
            if(collection0 != null) {
                if(this.c && c0.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                    return;
                }
                super.setOverriddenDescriptors(c0, collection0);
                return;
            }
            b.a(4);
            throw null;
        }
        b.a(3);
        throw null;
    }
}

