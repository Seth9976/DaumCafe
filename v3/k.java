package V3;

import P3.a;
import java.util.Collections;
import java.util.List;

public abstract class k implements a {
    public final String baseUri;
    public final boolean hasIndependentSegments;
    public final List tags;

    public k(String s, List list0, boolean z) {
        super();
        this.baseUri = s;
        this.tags = Collections.unmodifiableList(list0);
        this.hasIndependentSegments = z;
    }

    @Override  // P3.a
    public abstract Object copy(List arg1);
}

