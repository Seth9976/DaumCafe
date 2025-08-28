package kotlinx.serialization.internal;

import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;

public abstract class k0 extends J0 {
    public k0() {
        super();
    }

    public String c(String s, String s1) {
        A.checkNotNullParameter(s, "parentName");
        A.checkNotNullParameter(s1, "childName");
        return s.length() == 0 ? s1 : s + '.' + s1;
    }

    public String d(r r0, int v) {
        A.checkNotNullParameter(r0, "descriptor");
        return r0.getElementName(v);
    }

    @Override  // kotlinx.serialization.internal.J0
    public Object getTag(r r0, int v) {
        A.checkNotNullParameter(r0, "<this>");
        String s = this.d(r0, v);
        A.checkNotNullParameter(s, "nestedName");
        String s1 = (String)s0.lastOrNull(this.a);
        if(s1 == null) {
            s1 = "";
        }
        return this.c(s1, s);
    }
}

