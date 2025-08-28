package bc;

import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.log.Logger.Tag;

public final class b {
    public static final int $stable = 8;
    public boolean a;
    public int b;
    public String c;
    public String d;
    public Set e;
    public Set f;

    public b() {
        super();
        this.b = 2;
        this.c = Logger.Tag.DEFAULT.getTag();
        this.e = new HashSet();
        this.f = new HashSet();
    }

    public final d build() {
        d d0 = new d();
        d.access$setDefaultTag$p(d0, this.c);
        d.access$setDebuggable$p(d0, this.a);
        d.access$setLoggerLevel$p(d0, this.b);
        d.access$setStackPrefix$p(d0, this.d);
        d.access$setIgnoreStackSet$p(d0, this.e);
        d.access$setIgnoreTag$p(d0, this.f);
        return d0;
    }

    public final b setDebuggable(boolean z) {
        this.a = z;
        return this;
    }

    public final b setDefaultTag(String s) {
        A.checkNotNullParameter(s, "tag");
        this.c = s;
        return this;
    }

    public final b setIgnoreSet(Set set0) {
        if(set0 != null) {
            this.e = set0;
        }
        return this;
    }

    public final b setIgnoreTag(Set set0) {
        if(set0 != null) {
            this.f = set0;
        }
        return this;
    }

    public final b setLoggerLevel(int v) {
        this.b = v;
        return this;
    }

    public final b setStackPrefix(String s) {
        this.d = s;
        return this;
    }
}

