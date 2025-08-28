package androidx.navigation;

import android.os.Bundle;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j {
    public final int a;
    public V b;
    public Bundle c;

    public j(int v) {
        this(v, null, null, 6, null);
    }

    public j(int v, V v1) {
        this(v, v1, null, 4, null);
    }

    public j(int v, V v1, Bundle bundle0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = bundle0;
    }

    public j(int v, V v1, Bundle bundle0, int v2, s s0) {
        if((v2 & 2) != 0) {
            v1 = null;
        }
        if((v2 & 4) != 0) {
            bundle0 = null;
        }
        this(v, v1, bundle0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && object0 instanceof j && (this.a == ((j)object0).a && A.areEqual(this.b, ((j)object0).b))) {
            if(A.areEqual(this.c, ((j)object0).c)) {
                return true;
            }
            Bundle bundle0 = this.c;
            if(bundle0 != null) {
                Set set0 = bundle0.keySet();
                if(set0 != null) {
                    if(!(set0 instanceof Collection) || !set0.isEmpty()) {
                        for(Object object1: set0) {
                            String s = (String)object1;
                            Object object2 = null;
                            Object object3 = this.c == null ? null : this.c.get(s);
                            Bundle bundle1 = ((j)object0).c;
                            if(bundle1 != null) {
                                object2 = bundle1.get(s);
                            }
                            if(A.areEqual(object3, object2)) {
                                continue;
                            }
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final Bundle getDefaultArguments() {
        return this.c;
    }

    public final int getDestinationId() {
        return this.a;
    }

    public final V getNavOptions() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = this.a * 0x1F + (this.b == null ? 0 : this.b.hashCode());
        Bundle bundle0 = this.c;
        if(bundle0 != null) {
            Set set0 = bundle0.keySet();
            if(set0 != null) {
                for(Object object0: set0) {
                    Object object1 = this.c == null ? null : this.c.get(((String)object0));
                    v = v * 0x1F + (object1 == null ? 0 : object1.hashCode());
                }
            }
        }
        return v;
    }

    public final void setDefaultArguments(Bundle bundle0) {
        this.c = bundle0;
    }

    public final void setNavOptions(V v0) {
        this.b = v0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(j.class.getSimpleName());
        stringBuilder0.append("(0x");
        stringBuilder0.append(Integer.toHexString(this.a));
        stringBuilder0.append(")");
        if(this.b != null) {
            stringBuilder0.append(" navOptions=");
            stringBuilder0.append(this.b);
        }
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "sb.toString()");
        return s;
    }
}

