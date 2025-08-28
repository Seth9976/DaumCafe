package a;

import U7.p;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.designsystem.theme.ThemeKt;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class a0 extends Lambda implements p {
    public final KandinskyActivity a;

    public a0(KandinskyActivity kandinskyActivity0) {
        this.a = kandinskyActivity0;
        super(2);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((Number)object1).intValue() & 11) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        ThemeKt.KandinskyTheme(b.rememberComposableLambda(0xDF8777B, true, new z(this.a), ((o)object0), 54), ((o)object0), 6);
        return L.INSTANCE;
    }
}

