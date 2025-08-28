package androidx.glance.layout;

import U7.p;
import android.content.res.Resources;
import androidx.glance.x;
import androidx.glance.y;
import g0.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class PaddingKt {
    public static final q a(int v) {
        return v == 0 ? new q(0.0f, null, 3, null) : new q(v);
    }

    public static final y absolutePadding(y y0, int v, int v1, int v2, int v3) {
        return y0.then(new s(PaddingKt.a(v), null, PaddingKt.a(v1), PaddingKt.a(v2), null, PaddingKt.a(v3), 18, null));
    }

    public static y absolutePadding$default(y y0, int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = 0;
        }
        if((v4 & 2) != 0) {
            v1 = 0;
        }
        if((v4 & 4) != 0) {
            v2 = 0;
        }
        if((v4 & 8) != 0) {
            v3 = 0;
        }
        return PaddingKt.absolutePadding(y0, v, v1, v2, v3);
    }

    public static final y absolutePadding-qDBjuR0(y y0, float f, float f1, float f2, float f3) {
        return y0.then(new s(PaddingKt.b(f), null, PaddingKt.b(f1), PaddingKt.b(f2), null, PaddingKt.b(f3), 18, null));
    }

    public static y absolutePadding-qDBjuR0$default(y y0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        if((v & 4) != 0) {
            f2 = 0.0f;
        }
        if((v & 8) != 0) {
            f3 = 0.0f;
        }
        return PaddingKt.absolutePadding-qDBjuR0(y0, f, f1, f2, f3);
    }

    public static final float access$toDp(List list0, Resources resources0) {
        float f = 0.0f;
        for(Object object0: list0) {
            f = j.constructor-impl(j.constructor-impl(resources0.getDimension(((Number)object0).intValue()) / resources0.getDisplayMetrics().density) + f);
        }
        return f;
    }

    public static final q b(float f) {
        return new q(f, null, 2, null);
    }

    public static final s collectPadding(y y0) {
        return (s)y0.foldIn(null, androidx.glance.layout.PaddingKt.collectPadding.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u0004\u0018\u00010\u00002\b\u0010\u0001\u001A\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/layout/s;", "acc", "Landroidx/glance/x;", "modifier", "invoke", "(Landroidx/glance/layout/s;Landroidx/glance/x;)Landroidx/glance/layout/s;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.layout.PaddingKt.collectPadding.1 extends Lambda implements p {
            public static final androidx.glance.layout.PaddingKt.collectPadding.1 INSTANCE;

            static {
                androidx.glance.layout.PaddingKt.collectPadding.1.INSTANCE = new androidx.glance.layout.PaddingKt.collectPadding.1();
            }

            public androidx.glance.layout.PaddingKt.collectPadding.1() {
                super(2);
            }

            public final s invoke(s s0, x x0) {
                if(x0 instanceof s) {
                    if(s0 == null) {
                        s0 = new s(null, null, null, null, null, null, 0x3F, null);
                    }
                    return s0.plus(((s)x0));
                }
                return s0;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((s)object0), ((x)object1));
            }
        }

    }

    public static final r collectPaddingInDp(y y0, Resources resources0) {
        s s0 = PaddingKt.collectPadding(y0);
        return s0 == null ? null : s0.toDp(resources0);
    }

    public static final y padding(y y0, int v) {
        q q0 = PaddingKt.a(v);
        return y0.then(new s(null, q0, q0, null, q0, q0, 9, null));
    }

    public static final y padding(y y0, int v, int v1) {
        return y0.then(new s(null, PaddingKt.a(v), PaddingKt.a(v1), null, PaddingKt.a(v), PaddingKt.a(v1), 9, null));
    }

    public static final y padding(y y0, int v, int v1, int v2, int v3) {
        return y0.then(new s(null, PaddingKt.a(v), PaddingKt.a(v1), null, PaddingKt.a(v2), PaddingKt.a(v3), 9, null));
    }

    public static y padding$default(y y0, int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = 0;
        }
        if((v4 & 2) != 0) {
            v1 = 0;
        }
        if((v4 & 4) != 0) {
            v2 = 0;
        }
        if((v4 & 8) != 0) {
            v3 = 0;
        }
        return PaddingKt.padding(y0, v, v1, v2, v3);
    }

    public static y padding$default(y y0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        return PaddingKt.padding(y0, v, v1);
    }

    public static final y padding-3ABfNKs(y y0, float f) {
        q q0 = PaddingKt.b(f);
        return y0.then(new s(null, q0, q0, null, q0, q0, 9, null));
    }

    public static final y padding-VpY3zN4(y y0, float f, float f1) {
        return y0.then(new s(null, PaddingKt.b(f), PaddingKt.b(f1), null, PaddingKt.b(f), PaddingKt.b(f1), 9, null));
    }

    public static y padding-VpY3zN4$default(y y0, float f, float f1, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        return PaddingKt.padding-VpY3zN4(y0, f, f1);
    }

    public static final y padding-qDBjuR0(y y0, float f, float f1, float f2, float f3) {
        return y0.then(new s(null, PaddingKt.b(f), PaddingKt.b(f1), null, PaddingKt.b(f2), PaddingKt.b(f3), 9, null));
    }

    public static y padding-qDBjuR0$default(y y0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        if((v & 4) != 0) {
            f2 = 0.0f;
        }
        if((v & 8) != 0) {
            f3 = 0.0f;
        }
        return PaddingKt.padding-qDBjuR0(y0, f, f1, f2, f3);
    }
}

