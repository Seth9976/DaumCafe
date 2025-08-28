package r2;

import java.util.Arrays;
import java.util.List;
import o2.f;
import x2.a;

public abstract class p implements o {
    public final List a;

    public p(List list0) {
        super();
        this.a = list0;
    }

    @Override  // r2.o
    public abstract f createAnimation();

    @Override  // r2.o
    public List getKeyframes() {
        return this.a;
    }

    // 去混淆评级： 低(30)
    @Override  // r2.o
    public boolean isStatic() {
        return this.a.isEmpty() || this.a.size() == 1 && ((a)this.a.get(0)).isStatic();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        List list0 = this.a;
        if(!list0.isEmpty()) {
            stringBuilder0.append("values=");
            stringBuilder0.append(Arrays.toString(list0.toArray()));
        }
        return stringBuilder0.toString();
    }
}

