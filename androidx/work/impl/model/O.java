package androidx.work.impl.model;

import B.e;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class o {
    public final int a;
    public final int systemId;
    public final String workSpecId;

    public o(String s, int v, int v1) {
        A.checkNotNullParameter(s, "workSpecId");
        super();
        this.workSpecId = s;
        this.a = v;
        this.systemId = v1;
    }

    public final String component1() {
        return this.workSpecId;
    }

    public final int component2() {
        return this.a;
    }

    public final int component3() {
        return this.systemId;
    }

    public final o copy(String s, int v, int v1) {
        A.checkNotNullParameter(s, "workSpecId");
        return new o(s, v, v1);
    }

    public static o copy$default(o o0, String s, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            s = o0.workSpecId;
        }
        if((v2 & 2) != 0) {
            v = o0.a;
        }
        if((v2 & 4) != 0) {
            v1 = o0.systemId;
        }
        return o0.copy(s, v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(!A.areEqual(this.workSpecId, ((o)object0).workSpecId)) {
            return false;
        }
        return this.a == ((o)object0).a ? this.systemId == ((o)object0).systemId : false;
    }

    public final int getGeneration() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.systemId + j0.c(this.a, this.workSpecId.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("SystemIdInfo(workSpecId=");
        stringBuilder0.append(this.workSpecId);
        stringBuilder0.append(", generation=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", systemId=");
        return e.r(stringBuilder0, this.systemId, ')');
    }
}

