package a;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class p1 extends Lambda implements p {
    public final p a;

    public p1(p p0) {
        this.a = p0;
        super(2);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((Number)object1).intValue() & 11) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        boolean z = !z.A(this.a, ((o)object0), 0);
        return L.INSTANCE;
    }
}

