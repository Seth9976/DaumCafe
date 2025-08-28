package kotlin.io;

import java.io.File;
import java.util.ArrayDeque;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.b;
import kotlin.jvm.internal.A;

public final class l extends b {
    public final ArrayDeque d;
    public final n e;

    public l(n n0) {
        this.e = n0;
        super();
        ArrayDeque arrayDeque0 = new ArrayDeque();
        this.d = arrayDeque0;
        if(n.access$getStart$p(n0).isDirectory()) {
            arrayDeque0.push(this.b(n.access$getStart$p(n0)));
            return;
        }
        if(n.access$getStart$p(n0).isFile()) {
            arrayDeque0.push(new i(this, n.access$getStart$p(n0)));
            return;
        }
        this.b = 2;
    }

    @Override  // kotlin.collections.b
    public final void a() {
        Object object0;
        while(true) {
            ArrayDeque arrayDeque0 = this.d;
            m m0 = (m)arrayDeque0.peek();
            if(m0 == null) {
                object0 = null;
                break;
            }
            File file0 = m0.step();
            if(file0 == null) {
                arrayDeque0.pop();
            }
            else {
                if(A.areEqual(file0, m0.getRoot()) || !file0.isDirectory() || arrayDeque0.size() >= n.access$getMaxDepth$p(this.e)) {
                    object0 = file0;
                    break;
                }
                arrayDeque0.push(this.b(file0));
            }
        }
        if(object0 != null) {
            this.c = object0;
            this.b = 1;
            return;
        }
        this.b = 2;
    }

    public final g b(File file0) {
        switch(k.$EnumSwitchMapping$0[n.access$getDirection$p(this.e).ordinal()]) {
            case 1: {
                return new j(this, file0);
            }
            case 2: {
                return new h(this, file0);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

