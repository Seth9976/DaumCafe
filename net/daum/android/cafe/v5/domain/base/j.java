package net.daum.android.cafe.v5.domain.base;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.model.request.a;

@g
public final class j {
    public static final int $stable;
    public static final i Companion;
    public final Integer a;
    public final String b;
    public final Map c;
    public static final l[] d;
    public static final j e;

    static {
        j.Companion = new i(null);
        j.$stable = 8;
        a a0 = new a(13);
        j.d = new l[]{null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
        j.e = new j(0, "", null, 4, null);
    }

    public j(int v, Integer integer0, String s, Map map0, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, h.INSTANCE.getDescriptor());
        }
        super();
        this.a = integer0;
        this.b = s;
        if((v & 4) == 0) {
            this.c = G0.emptyMap();
            return;
        }
        this.c = map0;
    }

    public j(Integer integer0, String s, Map map0) {
        super();
        this.a = integer0;
        this.b = s;
        this.c = map0;
    }

    public j(Integer integer0, String s, Map map0, int v, s s1) {
        if((v & 4) != 0) {
            map0 = G0.emptyMap();
        }
        this(integer0, s, map0);
    }

    public static final l[] access$get$childSerializers$cp() {
        return j.d;
    }

    public static final j access$getEMPTY$cp() {
        return j.e;
    }

    public final Integer component1() {
        return this.a;
    }

    public final String component2() {
        return this.b;
    }

    public final Map component3() {
        return this.c;
    }

    public final j copy(Integer integer0, String s, Map map0) {
        return new j(integer0, s, map0);
    }

    public static j copy$default(j j0, Integer integer0, String s, Map map0, int v, Object object0) {
        if((v & 1) != 0) {
            integer0 = j0.a;
        }
        if((v & 2) != 0) {
            s = j0.b;
        }
        if((v & 4) != 0) {
            map0 = j0.c;
        }
        return j0.copy(integer0, s, map0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        if(!A.areEqual(this.a, ((j)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((j)object0).b) ? A.areEqual(this.c, ((j)object0).c) : false;
    }

    public final Integer getCode() {
        return this.a;
    }

    public static void getCode$annotations() {
    }

    public final String getMessage() {
        return this.b;
    }

    public static void getMessage$annotations() {
    }

    public final Map getMessageParam() {
        return this.c;
    }

    public static void getMessageParam$annotations() {
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        Map map0 = this.c;
        if(map0 != null) {
            v = map0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    public final Map param() {
        Map map0 = this.c;
        if(map0 != null) {
            Map map1 = G0.toMutableMap(map0);
            if(map1 != null) {
                return map1;
            }
        }
        return new LinkedHashMap();
    }

    @Override
    public String toString() {
        return "ApiError(code=" + this.a + ", message=" + this.b + ", messageParam=" + this.c + ")";
    }

    public static final void write$Self$app_prodRelease(j j0, J8.h h0, r r0) {
        h0.encodeNullableSerializableElement(r0, 0, S.INSTANCE, j0.a);
        h0.encodeNullableSerializableElement(r0, 1, I0.INSTANCE, j0.b);
        boolean z = h0.shouldEncodeElementDefault(r0, 2);
        Map map0 = j0.c;
        if(z || !A.areEqual(map0, G0.emptyMap())) {
            h0.encodeNullableSerializableElement(r0, 2, ((kotlinx.serialization.h)j.d[2].getValue()), map0);
        }
    }
}

