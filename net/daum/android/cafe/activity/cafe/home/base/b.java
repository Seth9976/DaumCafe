package net.daum.android.cafe.activity.cafe.home.base;

import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.A;

public final class b extends c {
    public static final int $stable = 8;
    public final Map a;
    public final Set b;

    public b(Map map0, Set set0) {
        A.checkNotNullParameter(map0, "blockMap");
        A.checkNotNullParameter(set0, "unblockSet");
        super(null);
        this.a = map0;
        this.b = set0;
    }

    public final Map component1() {
        return this.a;
    }

    public final Set component2() {
        return this.b;
    }

    public final b copy(Map map0, Set set0) {
        A.checkNotNullParameter(map0, "blockMap");
        A.checkNotNullParameter(set0, "unblockSet");
        return new b(map0, set0);
    }

    public static b copy$default(b b0, Map map0, Set set0, int v, Object object0) {
        if((v & 1) != 0) {
            map0 = b0.a;
        }
        if((v & 2) != 0) {
            set0 = b0.b;
        }
        return b0.copy(map0, set0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b)) {
            return false;
        }
        return A.areEqual(this.a, ((b)object0).a) ? A.areEqual(this.b, ((b)object0).b) : false;
    }

    public final Map getBlockMap() {
        return this.a;
    }

    public final Set getUnblockSet() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "UpdateBlockMap(blockMap=" + this.a + ", unblockSet=" + this.b + ")";
    }
}

