package androidx.navigation.fragment;

import androidx.navigation.x0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;

public final class m implements x0 {
    public final LinkedHashMap a;

    public m(Map map0) {
        A.checkNotNullParameter(map0, "sharedElements");
        super();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        this.a = linkedHashMap0;
        linkedHashMap0.putAll(map0);
    }

    public final Map getSharedElements() {
        return G0.toMap(this.a);
    }
}

