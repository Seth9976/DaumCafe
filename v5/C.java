package V5;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class c {
    public final String a;
    public HashMap b;

    public c(String s) {
        super();
        this.b = null;
        this.a = s;
    }

    public d build() {
        Map map0;
        if(this.b == null) {
            map0 = Collections.emptyMap();
            return new d(this.a, map0);
        }
        map0 = Collections.unmodifiableMap(new HashMap(this.b));
        return new d(this.a, map0);
    }

    public c withProperty(Annotation annotation0) {
        if(this.b == null) {
            this.b = new HashMap();
        }
        this.b.put(annotation0.annotationType(), annotation0);
        return this;
    }
}

