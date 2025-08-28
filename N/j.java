package N;

import U7.l;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.L;

public final class j {
    public static final int $stable = 8;
    public final LinkedHashMap a;

    public j() {
        super();
        this.a = new LinkedHashMap();
    }

    public final Map getChildren() {
        return this.a;
    }

    public final L performAutofill(int v, String s) {
        i i0 = (i)this.a.get(v);
        if(i0 != null) {
            l l0 = i0.getOnFill();
            if(l0 != null) {
                l0.invoke(s);
                return L.INSTANCE;
            }
        }
        return null;
    }

    public final void plusAssign(i i0) {
        this.a.put(i0.getId(), i0);
    }
}

