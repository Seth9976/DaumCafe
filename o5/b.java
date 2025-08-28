package O5;

import java.util.Collections;
import java.util.Map;

public final class b {
    public b() {
        super();
    }

    public a buildHttpGetRequest(String s) {
        return this.buildHttpGetRequest(s, Collections.emptyMap());
    }

    public a buildHttpGetRequest(String s, Map map0) {
        return new a(s, map0);
    }
}

