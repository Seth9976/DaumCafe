package okio;

import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.d;
import kotlin.reflect.e;

public final class v {
    public final boolean a;
    public final boolean b;
    public final V c;
    public final Long d;
    public final Long e;
    public final Long f;
    public final Long g;
    public final Map h;

    public v() {
        this(false, false, null, null, null, null, null, null, 0xFF, null);
    }

    public v(boolean z, boolean z1, V v0, Long long0, Long long1, Long long2, Long long3, Map map0) {
        A.checkNotNullParameter(map0, "extras");
        super();
        this.a = z;
        this.b = z1;
        this.c = v0;
        this.d = long0;
        this.e = long1;
        this.f = long2;
        this.g = long3;
        this.h = G0.toMap(map0);
    }

    public v(boolean z, boolean z1, V v0, Long long0, Long long1, Long long2, Long long3, Map map0, int v1, s s0) {
        this(((v1 & 1) == 0 ? z : false), ((v1 & 2) == 0 ? z1 : false), ((v1 & 4) == 0 ? v0 : null), ((v1 & 8) == 0 ? long0 : null), ((v1 & 16) == 0 ? long1 : null), ((v1 & 0x20) == 0 ? long2 : null), ((v1 & 0x40) == 0 ? long3 : null), ((v1 & 0x80) == 0 ? map0 : G0.emptyMap()));
    }

    public final v copy(boolean z, boolean z1, V v0, Long long0, Long long1, Long long2, Long long3, Map map0) {
        A.checkNotNullParameter(map0, "extras");
        return new v(z, z1, v0, long0, long1, long2, long3, map0);
    }

    public static v copy$default(v v0, boolean z, boolean z1, V v1, Long long0, Long long1, Long long2, Long long3, Map map0, int v2, Object object0) {
        boolean z2 = (v2 & 1) == 0 ? z : v0.a;
        boolean z3 = (v2 & 2) == 0 ? z1 : v0.b;
        V v3 = (v2 & 4) == 0 ? v1 : v0.c;
        Long long4 = (v2 & 8) == 0 ? long0 : v0.d;
        Long long5 = (v2 & 16) == 0 ? long1 : v0.e;
        Long long6 = (v2 & 0x20) == 0 ? long2 : v0.f;
        Long long7 = (v2 & 0x40) == 0 ? long3 : v0.g;
        return (v2 & 0x80) == 0 ? v0.copy(z2, z3, v3, long4, long5, long6, long7, map0) : v0.copy(z2, z3, v3, long4, long5, long6, long7, v0.h);
    }

    public final Object extra(d d0) {
        A.checkNotNullParameter(d0, "type");
        Object object0 = this.h.get(d0);
        return object0 == null ? null : e.cast(d0, object0);
    }

    public final Long getCreatedAtMillis() {
        return this.e;
    }

    public final Map getExtras() {
        return this.h;
    }

    public final Long getLastAccessedAtMillis() {
        return this.g;
    }

    public final Long getLastModifiedAtMillis() {
        return this.f;
    }

    public final Long getSize() {
        return this.d;
    }

    public final V getSymlinkTarget() {
        return this.c;
    }

    public final boolean isDirectory() {
        return this.b;
    }

    public final boolean isRegularFile() {
        return this.a;
    }

    @Override
    public String toString() {
        ArrayList arrayList0 = new ArrayList();
        if(this.a) {
            arrayList0.add("isRegularFile");
        }
        if(this.b) {
            arrayList0.add("isDirectory");
        }
        Long long0 = this.d;
        if(long0 != null) {
            arrayList0.add("byteCount=" + long0);
        }
        Long long1 = this.e;
        if(long1 != null) {
            arrayList0.add("createdAt=" + long1);
        }
        Long long2 = this.f;
        if(long2 != null) {
            arrayList0.add("lastModifiedAt=" + long2);
        }
        Long long3 = this.g;
        if(long3 != null) {
            arrayList0.add("lastAccessedAt=" + long3);
        }
        Map map0 = this.h;
        if(!map0.isEmpty()) {
            arrayList0.add("extras=" + map0);
        }
        return s0.joinToString$default(arrayList0, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }
}

