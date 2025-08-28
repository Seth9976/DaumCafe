package androidx.glance.semantics;

import U7.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class SemanticsPropertyKey {
    public static final int $stable;
    public final String a;
    public final p b;

    public SemanticsPropertyKey(String s, p p0) {
        super();
        this.a = s;
        this.b = p0;
    }

    public SemanticsPropertyKey(String s, p p0, int v, s s1) {
        if((v & 2) != 0) {
            p0 = androidx.glance.semantics.SemanticsPropertyKey.1.INSTANCE;
        }
        this(s, p0);

        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0006\u0010\u0000\u001A\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u00012\b\u0010\u0002\u001A\u0004\u0018\u0001H\u00012\u0006\u0010\u0003\u001A\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "T", "parentValue", "childValue", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.semantics.SemanticsPropertyKey.1 extends Lambda implements p {
            public static final androidx.glance.semantics.SemanticsPropertyKey.1 INSTANCE;

            static {
                androidx.glance.semantics.SemanticsPropertyKey.1.INSTANCE = new androidx.glance.semantics.SemanticsPropertyKey.1();
            }

            public androidx.glance.semantics.SemanticsPropertyKey.1() {
                super(2);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return object0 == null ? object1 : object0;
            }
        }

    }

    public final p getMergePolicy$glance_release() {
        return this.b;
    }

    public final String getName() {
        return this.a;
    }

    public final Object merge(Object object0, Object object1) {
        return this.b.invoke(object0, object1);
    }
}

