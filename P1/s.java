package P1;

import java.util.HashMap;
import java.util.Map;

public final class s {
    public final int a;
    public Map b;

    public s(int v) {
        super();
        this.a = v;
        this.b = new HashMap();
    }

    public s addOverrideRule(String s, int v) {
        this.b.put(s, v);
        return this;
    }

    public t build() {
        return new t(this);
    }

    public s setOverrideRules(Map map0) {
        this.b = map0;
        return this;
    }
}

