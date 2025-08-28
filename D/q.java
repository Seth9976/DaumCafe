package d;

import D8.l;
import O.i;
import O.r;
import a.n2;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.text.style.x;
import com.kakao.kandinsky.utils.MatrixValues;
import g0.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.t;
import kotlinx.serialization.modules.f;
import kotlinx.serialization.modules.g;

public abstract class q {
    public static final f a;
    public static final b b;

    static {
        g g0 = new g();
        g0.contextual(G.getOrCreateKotlinClass(A.class), c.a);
        g0.contextual(G.getOrCreateKotlinClass(r.class), d.r.a);
        g0.contextual(G.getOrCreateKotlinClass(b0.class), a.a);
        g0.contextual(G.getOrCreateKotlinClass(x.class), s.a);
        g0.contextual(G.getOrCreateKotlinClass(i.class), n.a);
        g0.contextual(G.getOrCreateKotlinClass(l.class), d.b.a);
        g0.contextual(G.getOrCreateKotlinClass(MatrixValues.class), d.l.a);
        q.a = g0.build();
        q.b = t.Json$default(null, n2.a, 1, null);
    }
}

