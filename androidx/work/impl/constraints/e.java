package androidx.work.impl.constraints;

public final class e {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public e(boolean z, boolean z1, boolean z2, boolean z3) {
        super();
        this.a = z;
        this.b = z1;
        this.c = z2;
        this.d = z3;
    }

    public final boolean component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final e copy(boolean z, boolean z1, boolean z2, boolean z3) {
        return new e(z, z1, z2, z3);
    }

    public static e copy$default(e e0, boolean z, boolean z1, boolean z2, boolean z3, int v, Object object0) {
        if((v & 1) != 0) {
            z = e0.a;
        }
        if((v & 2) != 0) {
            z1 = e0.b;
        }
        if((v & 4) != 0) {
            z2 = e0.c;
        }
        if((v & 8) != 0) {
            z3 = e0.d;
        }
        return e0.copy(z, z1, z2, z3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(this.a != ((e)object0).a) {
            return false;
        }
        if(this.b != ((e)object0).b) {
            return false;
        }
        return this.c == ((e)object0).c ? this.d == ((e)object0).d : false;
    }

    @Override
    public int hashCode() {
        int v = 1;
        int v1 = this.a;
        if(v1) {
            v1 = 1;
        }
        int v2 = this.b;
        if(v2) {
            v2 = 1;
        }
        int v3 = this.c;
        if(v3) {
            v3 = 1;
        }
        if(!this.d) {
            v = false;
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    public final boolean isConnected() {
        return this.a;
    }

    public final boolean isMetered() {
        return this.c;
    }

    public final boolean isNotRoaming() {
        return this.d;
    }

    public final boolean isValidated() {
        return this.b;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("NetworkState(isConnected=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", isValidated=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", isMetered=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", isNotRoaming=");
        return B.e.s(stringBuilder0, this.d, ')');
    }
}

