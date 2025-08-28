package com.google.firebase.sessions;

import B.e;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class s {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;

    public s(String s, int v, int v1, boolean z) {
        A.checkNotNullParameter(s, "processName");
        super();
        this.a = s;
        this.b = v;
        this.c = v1;
        this.d = z;
    }

    public final String component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final s copy(String s, int v, int v1, boolean z) {
        A.checkNotNullParameter(s, "processName");
        return new s(s, v, v1, z);
    }

    public static s copy$default(s s0, String s1, int v, int v1, boolean z, int v2, Object object0) {
        if((v2 & 1) != 0) {
            s1 = s0.a;
        }
        if((v2 & 2) != 0) {
            v = s0.b;
        }
        if((v2 & 4) != 0) {
            v1 = s0.c;
        }
        if((v2 & 8) != 0) {
            z = s0.d;
        }
        return s0.copy(s1, v, v1, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof s)) {
            return false;
        }
        if(!A.areEqual(this.a, ((s)object0).a)) {
            return false;
        }
        if(this.b != ((s)object0).b) {
            return false;
        }
        return this.c == ((s)object0).c ? this.d == ((s)object0).d : false;
    }

    public final int getImportance() {
        return this.c;
    }

    public final int getPid() {
        return this.b;
    }

    public final String getProcessName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.c, j0.c(this.b, this.a.hashCode() * 0x1F, 0x1F), 0x1F);
        int v1 = this.d;
        if(v1) {
            v1 = 1;
        }
        return v + v1;
    }

    public final boolean isDefaultProcess() {
        return this.d;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ProcessDetails(processName=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", pid=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", importance=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", isDefaultProcess=");
        return e.s(stringBuilder0, this.d, ')');
    }
}

