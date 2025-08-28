package androidx.glance.text;

import androidx.compose.animation.j0;
import java.util.ArrayList;
import kotlin.collections.s0;

public final class k {
    public static final j Companion;
    public final int a;
    public static final int b;
    public static final int c;
    public static final int d;

    static {
        k.Companion = new j(null);
        k.b = 0;
        k.c = 1;
        k.d = 2;
    }

    public k(int v) {
        super();
        this.a = v;
    }

    public static final int access$getLineThrough$cp() {
        return k.d;
    }

    public static final int access$getNone$cp() {
        return k.b;
    }

    public static final int access$getUnderline$cp() {
        return k.c;
    }

    public static final k box-impl(int v) {
        return new k(v);
    }

    public static int constructor-impl(int v) [...] // Inlined contents

    public static final boolean contains-hcOHJN8(int v, int v1) {
        return (v1 | v) == v;
    }

    @Override
    public boolean equals(Object object0) {
        return k.equals-impl(this.a, object0);
    }

    public static boolean equals-impl(int v, Object object0) {
        return object0 instanceof k ? v == ((k)object0).unbox-impl() : false;
    }

    public static final boolean equals-impl0(int v, int v1) {
        return v == v1;
    }

    @Override
    public int hashCode() {
        return k.hashCode-impl(this.a);
    }

    public static int hashCode-impl(int v) {
        return v;
    }

    public static final int plus-YG9ZKLw(int v, int v1) {
        return v | v1;
    }

    @Override
    public String toString() {
        return k.toString-impl(this.a);
    }

    public static String toString-impl(int v) {
        if(v == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList0 = new ArrayList();
        if((k.c & v) != 0) {
            arrayList0.add("Underline");
        }
        if((v & k.d) != 0) {
            arrayList0.add("LineThrough");
        }
        return arrayList0.size() == 1 ? "TextDecoration." + ((String)arrayList0.get(0)) : j0.q(new StringBuilder("TextDecoration["), s0.joinToString$default(arrayList0, ", ", null, null, 0, null, null, 62, null), ']');
    }

    public final int unbox-impl() {
        return this.a;
    }
}

