package G5;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;

public final class l {
    public final Executor a;
    public final ArrayList b;
    public final ArrayList c;
    public j d;

    public l(Executor executor0) {
        super();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = j.NOOP;
        this.a = executor0;
    }

    public l addComponent(c c0) {
        this.c.add(c0);
        return this;
    }

    public l addComponentRegistrar(ComponentRegistrar componentRegistrar0) {
        e e0 = new e(componentRegistrar0, 1);
        this.b.add(e0);
        return this;
    }

    public l addLazyComponentRegistrars(Collection collection0) {
        this.b.addAll(collection0);
        return this;
    }

    public m build() {
        return new m(this.a, this.b, this.c, this.d);
    }

    public l setProcessor(j j0) {
        this.d = j0;
        return this;
    }
}

