package qb;

import androidx.compose.animation.j0;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.t;

public final class i {
    public static final int $stable;
    public final String a;

    public i(String s) {
        A.checkNotNullParameter(s, "grpCode");
        super();
        this.a = s;
    }

    public final String component1() {
        return this.a;
    }

    public final i copy(String s) {
        A.checkNotNullParameter(s, "grpCode");
        return new i(s);
    }

    public static i copy$default(i i0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = i0.a;
        }
        return i0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof i ? A.areEqual(this.a, ((i)object0).a) : false;
    }

    public final String getGrpCode() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    public final Map schemeParams() {
        return G0.mapOf(new Pair[]{t.to("action", "cafehome"), t.to("grpcode", this.a)});
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("CafeHomeShareScheme(grpCode="), this.a, ")");
    }
}

