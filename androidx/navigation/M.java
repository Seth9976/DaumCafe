package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.internal.A;

public final class m {
    public final t0 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public m(t0 t00, boolean z, Object object0, boolean z1, boolean z2) {
        A.checkNotNullParameter(t00, "type");
        super();
        if(!t00.isNullableAllowed() && z) {
            throw new IllegalArgumentException((t00.getName() + " does not allow nullable values").toString());
        }
        if(!z && z1 && object0 == null) {
            throw new IllegalArgumentException(("Argument with type " + t00.getName() + " has null value but is not nullable.").toString());
        }
        this.a = t00;
        this.b = z;
        this.e = object0;
        this.c = z1 || z2;
        this.d = z2;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            if(!A.areEqual(m.class, class0) || this.b != ((m)object0).b) {
                return false;
            }
            if(this.c != ((m)object0).c) {
                return false;
            }
            if(!A.areEqual(this.a, ((m)object0).a)) {
                return false;
            }
            Object object1 = ((m)object0).e;
            return this.e == null ? object1 == null : A.areEqual(this.e, object1);
        }
        return false;
    }

    public final Object getDefaultValue() {
        return this.e;
    }

    public final t0 getType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = ((this.a.hashCode() * 0x1F + this.b) * 0x1F + this.c) * 0x1F;
        return this.e == null ? v : v + this.e.hashCode();
    }

    public final boolean isDefaultValuePresent() {
        return this.c;
    }

    public final boolean isDefaultValueUnknown$navigation_common_release() {
        return this.d;
    }

    public final boolean isNullable() {
        return this.b;
    }

    public final void putDefaultValue(String s, Bundle bundle0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(bundle0, "bundle");
        if(this.c) {
            Object object0 = this.e;
            if(object0 != null) {
                this.a.put(bundle0, s, object0);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(m.class.getSimpleName());
        stringBuilder0.append(" Type: " + this.a);
        stringBuilder0.append(" Nullable: " + this.b);
        if(this.c) {
            stringBuilder0.append(" DefaultValue: " + this.e);
        }
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "sb.toString()");
        return s;
    }

    public final boolean verify(String s, Bundle bundle0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(bundle0, "bundle");
        if(!this.b && bundle0.containsKey(s) && bundle0.get(s) == null) {
            return false;
        }
        try {
            this.a.get(bundle0, s);
            return true;
        }
        catch(ClassCastException unused_ex) {
            return false;
        }
    }
}

