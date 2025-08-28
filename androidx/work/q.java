package androidx.work;

import androidx.lifecycle.S;
import androidx.work.impl.z;
import com.google.common.util.concurrent.l1;
import java.util.Collections;
import java.util.List;

public abstract class Q {
    public Q() {
        super();
    }

    public abstract z a(List arg1);

    public static Q combine(List list0) {
        return ((Q)list0.get(0)).a(list0);
    }

    public abstract I enqueue();

    public abstract l1 getWorkInfos();

    public abstract S getWorkInfosLiveData();

    public final Q then(D d0) {
        return this.then(Collections.singletonList(d0));
    }

    public abstract Q then(List arg1);
}

