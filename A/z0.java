package a;

import U7.l;
import a2.b;
import b.s;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.home.contract.HomeMenu;
import com.kakao.kdtracker.KDTracker;
import d.p;
import d.v;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class z0 extends Lambda implements l {
    public final KandinskyActivity a;
    public final b b;

    public z0(KandinskyActivity kandinskyActivity0, b b0) {
        this.a = kandinskyActivity0;
        this.b = b0;
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        String s1;
        A.checkNotNullParameter(((HomeMenu)object0), "it");
        this.a.getClass();
        s.c.getClass();
        s s0 = a2.s.a(((HomeMenu)object0));
        switch((s0 == null ? -1 : p.a[s0.ordinal()])) {
            case 2: {
                s1 = "size-tab";
                break;
            }
            case 3: {
                s1 = "crop-tab";
                break;
            }
            case 4: {
                s1 = "effect-tab";
                break;
            }
            case 5: {
                s1 = "sign-tab";
                break;
            }
            case 6: {
                s1 = "sticker-tab";
                break;
            }
            case 7: {
                s1 = "mosaicblur-tab";
                break;
            }
            case 8: {
                s1 = "text-tab";
                break;
            }
            case 9: {
                s1 = "frame-tab";
                break;
            }
            default: {
                s1 = "reset-button";
            }
        }
        KDTracker.clickEvent$default(KDTracker.INSTANCE, s1, null, null, null, 14, null);
        if(v.a[((HomeMenu)object0).ordinal()] == 1) {
            this.b.l.invoke();
            return L.INSTANCE;
        }
        s s2 = a2.s.a(((HomeMenu)object0));
        if(s2 != null) {
            this.b.k.invoke(s2);
        }
        return L.INSTANCE;
    }
}

