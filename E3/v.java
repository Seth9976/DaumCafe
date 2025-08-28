package e3;

import V5.a;
import X5.e;
import java.util.List;

public abstract class v {
    public v() {
        super();
    }

    public static v create(List list0) {
        return new l(list0);
    }

    public static a createDataEncoder() {
        return new e().configureWith(i.CONFIG).ignoreNullValues(true).build();
    }

    public abstract List getLogRequests();
}

