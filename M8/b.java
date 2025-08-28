package m8;

import B.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class b {
    public static final a Companion;
    public final int[] a;
    public final int b;
    public final int c;
    public final int d;
    public final List e;

    static {
        b.Companion = new a(null);
    }

    public b(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "numbers");
        List list0;
        super();
        this.a = arr_v;
        Integer integer0 = b0.getOrNull(arr_v, 0);
        int v = -1;
        this.b = integer0 == null ? -1 : ((int)integer0);
        Integer integer1 = b0.getOrNull(arr_v, 1);
        this.c = integer1 == null ? -1 : ((int)integer1);
        Integer integer2 = b0.getOrNull(arr_v, 2);
        if(integer2 != null) {
            v = (int)integer2;
        }
        this.d = v;
        if(arr_v.length > 3) {
            if(arr_v.length > 0x400) {
                throw new IllegalArgumentException(e.r(new StringBuilder("BinaryVersion with length more than 1024 are not supported. Provided length "), arr_v.length, '.'));
            }
            list0 = s0.toList(G.asList(arr_v).subList(3, arr_v.length));
        }
        else {
            list0 = h0.emptyList();
        }
        this.e = list0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 != null && A.areEqual(this.getClass(), object0.getClass()) && this.b == ((b)object0).b && this.c == ((b)object0).c && this.d == ((b)object0).d && A.areEqual(this.e, ((b)object0).e);
    }

    public final int getMajor() {
        return this.b;
    }

    public final int getMinor() {
        return this.c;
    }

    // 去混淆评级： 低(40)
    @Override
    public int hashCode() {
        return this.e.hashCode() + 0x20 * this.d + 0x8000 * this.b + 0x400 * this.c;
    }

    public final boolean isAtLeast(int v, int v1, int v2) {
        int v3 = this.b;
        if(v3 > v) {
            return true;
        }
        if(v3 < v) {
            return false;
        }
        int v4 = this.c;
        if(v4 > v1) {
            return true;
        }
        return v4 >= v1 ? this.d >= v2 : false;
    }

    public final boolean isAtLeast(b b0) {
        A.checkNotNullParameter(b0, "version");
        return this.isAtLeast(b0.b, b0.c, b0.d);
    }

    public final boolean isAtMost(int v, int v1, int v2) {
        int v3 = this.b;
        if(v3 < v) {
            return true;
        }
        if(v3 > v) {
            return false;
        }
        int v4 = this.c;
        if(v4 < v1) {
            return true;
        }
        return v4 <= v1 ? this.d <= v2 : false;
    }

    public final int[] toArray() {
        return this.a;
    }

    @Override
    public String toString() {
        int[] arr_v = this.toArray();
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            if(v1 == -1) {
                break;
            }
            arrayList0.add(v1);
        }
        return arrayList0.isEmpty() ? "unknown" : s0.joinToString$default(arrayList0, ".", null, null, 0, null, null, 62, null);
    }
}

