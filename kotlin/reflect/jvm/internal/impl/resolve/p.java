package kotlin.reflect.jvm.internal.impl.resolve;

import U7.l;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;

public final class p implements l {
    public final f b;

    public p(f f0) {
        super();
        this.b = f0;
    }

    // 去混淆评级： 低(20)
    public Boolean invoke(c c0) {
        return Boolean.valueOf(!F.isPrivate(c0.getVisibility()) && F.isVisibleIgnoringReceiver(c0, this.b, false));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((c)object0));
    }
}

