package androidx.glance.semantics;

import U7.a;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class SemanticsConfiguration implements e {
    public static final int $stable = 8;
    public final LinkedHashMap a;

    public SemanticsConfiguration() {
        super();
        this.a = new LinkedHashMap();
    }

    public final Object get(SemanticsPropertyKey semanticsPropertyKey0) {
        Object object0 = this.a.get(semanticsPropertyKey0);
        if(object0 == null) {
            throw new IllegalStateException("Key not present: " + semanticsPropertyKey0);
        }
        return object0;
    }

    public final Object getOrElseNullable(SemanticsPropertyKey semanticsPropertyKey0, a a0) {
        Object object0 = this.a.get(semanticsPropertyKey0);
        return object0 == null ? a0.invoke() : object0;
    }

    public final Object getOrNull(SemanticsPropertyKey semanticsPropertyKey0) {
        return this.getOrElseNullable(semanticsPropertyKey0, androidx.glance.semantics.SemanticsConfiguration.getOrNull.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001A\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.semantics.SemanticsConfiguration.getOrNull.1 extends Lambda implements a {
            public static final androidx.glance.semantics.SemanticsConfiguration.getOrNull.1 INSTANCE;

            static {
                androidx.glance.semantics.SemanticsConfiguration.getOrNull.1.INSTANCE = new androidx.glance.semantics.SemanticsConfiguration.getOrNull.1();
            }

            public androidx.glance.semantics.SemanticsConfiguration.getOrNull.1() {
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                return null;
            }
        }

    }

    @Override  // androidx.glance.semantics.e
    public void set(SemanticsPropertyKey semanticsPropertyKey0, Object object0) {
        this.a.put(semanticsPropertyKey0, object0);
    }
}

