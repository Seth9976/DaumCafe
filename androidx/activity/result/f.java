package androidx.activity.result;

import j.b;
import s0.r;

public abstract class f {
    public f() {
        super();
    }

    public abstract b getContract();

    public void launch(Object object0) {
        this.launch(object0, null);
    }

    public abstract void launch(Object arg1, r arg2);

    public abstract void unregister();
}

