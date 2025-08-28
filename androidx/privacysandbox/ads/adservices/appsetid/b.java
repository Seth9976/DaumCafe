package androidx.privacysandbox.ads.adservices.appsetid;

import kotlin.jvm.internal.A;

public final class b {
    public static final a Companion = null;
    public static final int SCOPE_APP = 1;
    public static final int SCOPE_DEVELOPER = 2;
    public final String a;
    public final int b;

    static {
        b.Companion = new a(null);
    }

    public b(String s, int v) {
        A.checkNotNullParameter(s, "id");
        super();
        this.a = s;
        this.b = v;
        if(v != 1 && v != 2) {
            throw new IllegalArgumentException("Scope undefined.");
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof b ? A.areEqual(this.a, ((b)object0).a) && this.b == ((b)object0).b : false;
    }

    public final String getId() {
        return this.a;
    }

    public final int getScope() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return this.b == 1 ? androidx.compose.ui.contentcapture.a.s(new StringBuilder("AppSetId: id="), this.a, ", scope=", "SCOPE_APP") : androidx.compose.ui.contentcapture.a.s(new StringBuilder("AppSetId: id="), this.a, ", scope=", "SCOPE_DEVELOPER");
    }
}

