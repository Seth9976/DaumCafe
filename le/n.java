package le;

import B.e;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class n {
    public static final m Companion;
    public final Integer clientMaxWindowBits;
    public final boolean clientNoContextTakeover;
    public final boolean perMessageDeflate;
    public final Integer serverMaxWindowBits;
    public final boolean serverNoContextTakeover;
    public final boolean unknownValues;

    static {
        n.Companion = new m(null);
    }

    public n() {
        this(false, null, false, null, false, false, 0x3F, null);
    }

    public n(boolean z, Integer integer0, boolean z1, Integer integer1, boolean z2, boolean z3) {
        super();
        this.perMessageDeflate = z;
        this.clientMaxWindowBits = integer0;
        this.clientNoContextTakeover = z1;
        this.serverMaxWindowBits = integer1;
        this.serverNoContextTakeover = z2;
        this.unknownValues = z3;
    }

    public n(boolean z, Integer integer0, boolean z1, Integer integer1, boolean z2, boolean z3, int v, s s0) {
        this(((v & 1) == 0 ? z : false), ((v & 2) == 0 ? integer0 : null), ((v & 4) == 0 ? z1 : false), ((v & 8) == 0 ? integer1 : null), ((v & 16) == 0 ? z2 : false), ((v & 0x20) == 0 ? z3 : false));
    }

    public final boolean component1() {
        return this.perMessageDeflate;
    }

    public final Integer component2() {
        return this.clientMaxWindowBits;
    }

    public final boolean component3() {
        return this.clientNoContextTakeover;
    }

    public final Integer component4() {
        return this.serverMaxWindowBits;
    }

    public final boolean component5() {
        return this.serverNoContextTakeover;
    }

    public final boolean component6() {
        return this.unknownValues;
    }

    public final n copy(boolean z, Integer integer0, boolean z1, Integer integer1, boolean z2, boolean z3) {
        return new n(z, integer0, z1, integer1, z2, z3);
    }

    public static n copy$default(n n0, boolean z, Integer integer0, boolean z1, Integer integer1, boolean z2, boolean z3, int v, Object object0) {
        if((v & 1) != 0) {
            z = n0.perMessageDeflate;
        }
        if((v & 2) != 0) {
            integer0 = n0.clientMaxWindowBits;
        }
        if((v & 4) != 0) {
            z1 = n0.clientNoContextTakeover;
        }
        if((v & 8) != 0) {
            integer1 = n0.serverMaxWindowBits;
        }
        if((v & 16) != 0) {
            z2 = n0.serverNoContextTakeover;
        }
        if((v & 0x20) != 0) {
            z3 = n0.unknownValues;
        }
        return n0.copy(z, integer0, z1, integer1, z2, z3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n)) {
            return false;
        }
        if(this.perMessageDeflate != ((n)object0).perMessageDeflate) {
            return false;
        }
        if(!A.areEqual(this.clientMaxWindowBits, ((n)object0).clientMaxWindowBits)) {
            return false;
        }
        if(this.clientNoContextTakeover != ((n)object0).clientNoContextTakeover) {
            return false;
        }
        if(!A.areEqual(this.serverMaxWindowBits, ((n)object0).serverMaxWindowBits)) {
            return false;
        }
        return this.serverNoContextTakeover == ((n)object0).serverNoContextTakeover ? this.unknownValues == ((n)object0).unknownValues : false;
    }

    @Override
    public int hashCode() {
        int v = this.perMessageDeflate;
        int v1 = 1;
        if(v) {
            v = 1;
        }
        int v2 = 0;
        int v3 = this.clientMaxWindowBits == null ? 0 : this.clientMaxWindowBits.hashCode();
        int v4 = this.clientNoContextTakeover;
        if(v4) {
            v4 = 1;
        }
        Integer integer0 = this.serverMaxWindowBits;
        if(integer0 != null) {
            v2 = integer0.hashCode();
        }
        int v5 = this.serverNoContextTakeover;
        if(v5) {
            v5 = 1;
        }
        if(!this.unknownValues) {
            v1 = false;
        }
        return ((((v * 0x1F + v3) * 0x1F + v4) * 0x1F + v2) * 0x1F + v5) * 0x1F + v1;
    }

    // 去混淆评级： 低(20)
    public final boolean noContextTakeover(boolean z) {
        return z ? this.clientNoContextTakeover : this.serverNoContextTakeover;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("WebSocketExtensions(perMessageDeflate=");
        stringBuilder0.append(this.perMessageDeflate);
        stringBuilder0.append(", clientMaxWindowBits=");
        stringBuilder0.append(this.clientMaxWindowBits);
        stringBuilder0.append(", clientNoContextTakeover=");
        stringBuilder0.append(this.clientNoContextTakeover);
        stringBuilder0.append(", serverMaxWindowBits=");
        stringBuilder0.append(this.serverMaxWindowBits);
        stringBuilder0.append(", serverNoContextTakeover=");
        stringBuilder0.append(this.serverNoContextTakeover);
        stringBuilder0.append(", unknownValues=");
        return e.s(stringBuilder0, this.unknownValues, ')');
    }
}

