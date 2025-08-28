package a;

import U7.p;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.designsystem.theme.Orientation;
import com.kakao.kandinsky.designsystem.theme.OrientationKt;
import kotlin.L;
import kotlin.jvm.internal.Lambda;

public final class z extends Lambda implements p {
    public final KandinskyActivity a;

    public z(KandinskyActivity kandinskyActivity0) {
        this.a = kandinskyActivity0;
        super(2);
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((Number)object1).intValue() & 11) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        Orientation orientation0 = (Orientation)((s)(((o)object0))).consume(OrientationKt.getLocalOrientation());
        EffectsKt.LaunchedEffect(orientation0, new y(this.a, orientation0, null), ((s)(((o)object0))), 0x40);
        KandinskyActivity.b(this.a, ((s)(((o)object0))), 8);
        return L.INSTANCE;
    }
}

