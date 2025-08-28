package a;

import U7.a;
import androidx.lifecycle.E0;
import com.kakao.kandinsky.b;
import kotlin.L;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.l;

public final class x1 extends Lambda implements a {
    public final b a;
    public final a2.b b;

    public x1(b b0, a2.b b1) {
        this.a = b0;
        this.b = b1;
        super(0);
    }

    @Override  // U7.a
    public final Object invoke() {
        this.a.getClass();
        l.launch$default(E0.getViewModelScope(this.a), null, null, new u1(this.a, this.b.f, null), 3, null);
        a2.a a0 = new a2.a(null);
        this.a.sendEvent(a0);
        return L.INSTANCE;
    }
}

