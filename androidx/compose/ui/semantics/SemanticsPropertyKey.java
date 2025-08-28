package androidx.compose.ui.semantics;

import U7.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.reflect.z;

public final class SemanticsPropertyKey {
    public static final int $stable = 8;
    public final String a;
    public final p b;
    public final boolean c;

    public SemanticsPropertyKey(String s, p p0) {
        super();
        this.a = s;
        this.b = p0;
    }

    public SemanticsPropertyKey(String s, p p0, int v, s s1) {
        if((v & 2) != 0) {
            p0 = androidx.compose.ui.semantics.SemanticsPropertyKey.1.INSTANCE;
        }
        this(s, p0);

        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0006\u0010\u0000\u001A\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u00012\b\u0010\u0002\u001A\u0004\u0018\u0001H\u00012\u0006\u0010\u0003\u001A\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "T", "parentValue", "childValue", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.semantics.SemanticsPropertyKey.1 extends Lambda implements p {
            public static final androidx.compose.ui.semantics.SemanticsPropertyKey.1 INSTANCE;

            static {
                androidx.compose.ui.semantics.SemanticsPropertyKey.1.INSTANCE = new androidx.compose.ui.semantics.SemanticsPropertyKey.1();
            }

            public androidx.compose.ui.semantics.SemanticsPropertyKey.1() {
                super(2);
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return object0 == null ? object1 : object0;
            }
        }

    }

    public SemanticsPropertyKey(String s, boolean z) {
        this(s, null, 2, null);
        this.c = z;
    }

    public SemanticsPropertyKey(String s, boolean z, p p0) {
        this(s, p0);
        this.c = z;
    }

    public final p getMergePolicy$ui_release() {
        return this.b;
    }

    public final String getName() {
        return this.a;
    }

    public final Object getValue(w w0, z z0) {
        return SemanticsPropertiesKt.access$throwSemanticsGetNotSupported();
    }

    public final boolean isImportantForAccessibility$ui_release() {
        return this.c;
    }

    public final Object merge(Object object0, Object object1) {
        return this.b.invoke(object0, object1);
    }

    public final void setValue(w w0, z z0, Object object0) {
        ((o)w0).set(this, object0);
    }

    @Override
    public String toString() {
        return "AccessibilityKey: " + this.a;
    }
}

