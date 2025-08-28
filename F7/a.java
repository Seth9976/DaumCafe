package f7;

import com.squareup.moshi.C;
import kotlin.jvm.internal.A;
import kotlin.reflect.m;
import kotlin.reflect.q;
import kotlin.reflect.w;

public final class a {
    public final String a;
    public final String b;
    public final C c;
    public final w d;
    public final q e;
    public final int f;

    public a(String s, String s1, C c0, w w0, q q0, int v) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(c0, "adapter");
        A.checkNotNullParameter(w0, "property");
        super();
        this.a = s;
        this.b = s1;
        this.c = c0;
        this.d = w0;
        this.e = q0;
        this.f = v;
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final C component3() {
        return this.c;
    }

    public final w component4() {
        return this.d;
    }

    public final q component5() {
        return this.e;
    }

    public final int component6() {
        return this.f;
    }

    public final a copy(String s, String s1, C c0, w w0, q q0, int v) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(c0, "adapter");
        A.checkNotNullParameter(w0, "property");
        return new a(s, s1, c0, w0, q0, v);
    }

    public static a copy$default(a a0, String s, String s1, C c0, w w0, q q0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = a0.a;
        }
        if((v1 & 2) != 0) {
            s1 = a0.b;
        }
        if((v1 & 4) != 0) {
            c0 = a0.c;
        }
        if((v1 & 8) != 0) {
            w0 = a0.d;
        }
        if((v1 & 16) != 0) {
            q0 = a0.e;
        }
        if((v1 & 0x20) != 0) {
            v = a0.f;
        }
        return a0.copy(s, s1, c0, w0, q0, v);
    }

    // 去混淆评级： 中等(60)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof a && A.areEqual(this.a, ((a)object0).a) && A.areEqual(this.b, ((a)object0).b) && A.areEqual(this.c, ((a)object0).c) && A.areEqual(this.d, ((a)object0).d) && A.areEqual(this.e, ((a)object0).e) && this.f == ((a)object0).f;
    }

    public final Object get(Object object0) {
        return this.d.get(object0);
    }

    public final C getAdapter() {
        return this.c;
    }

    public final String getJsonName() {
        return this.b;
    }

    public final String getName() {
        return this.a;
    }

    public final q getParameter() {
        return this.e;
    }

    public final w getProperty() {
        return this.d;
    }

    public final int getPropertyIndex() {
        return this.f;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        int v4 = this.d == null ? 0 : this.d.hashCode();
        q q0 = this.e;
        if(q0 != null) {
            v = q0.hashCode();
        }
        return ((((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v) * 0x1F + this.f;
    }

    public final void set(Object object0, Object object1) {
        if(object1 != e.access$getABSENT_VALUE$p()) {
            w w0 = this.d;
            if(w0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.reflect.KMutableProperty1<K, P>");
            }
            ((m)w0).set(object0, object1);
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Binding(name=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", jsonName=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", adapter=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", property=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", parameter=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", propertyIndex=");
        return B.e.l(this.f, ")", stringBuilder0);
    }
}

