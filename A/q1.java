package a;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import com.kakao.kandinsky.KandinskyActivity;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class q1 extends Lambda implements p {
    public final KandinskyActivity a;

    public q1(KandinskyActivity kandinskyActivity0) {
        this.a = kandinskyActivity0;
        super(2);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((Number)object1).intValue() & 11) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        KandinskyActivity.a(this.a, ((o)object0), 8);
        return L.INSTANCE;
    }
}

