package androidx.room;

import B1.b;
import Id.e;
import U7.a;
import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.HomeHotPlace;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem.Recommend;
import v7.y;

public final class S implements l {
    public final int b;
    public final a c;

    public S(a a0, int v) {
        this.b = v;
        this.c = a0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        a a0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((b)object0), "it");
                return a0.invoke();
            }
            case 1: {
                A.checkNotNullParameter(object0, "it");
                return a0.invoke();
            }
            case 2: {
                Void void0 = (Void)object0;
                if(a0 != null) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((HomeHotPlace)object0), "it");
                a0.invoke();
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((Recommend)object0), "it");
                a0.invoke();
                return L.INSTANCE;
            }
            case 5: {
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_retry) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
            case 6: {
                Integer integer0 = (Integer)object0;
                a0.invoke();
                return L.INSTANCE;
            }
            case 7: {
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_retry) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
            case 8: {
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_retry) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
            case 9: {
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_retry) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
            case 10: {
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_retry) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
            case 11: {
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_retry) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
            case 12: {
                A.checkNotNullParameter(((e)object0), "dialog");
                a0.invoke();
                ((e)object0).dismiss();
                return L.INSTANCE;
            }
            case 13: {
                A.checkNotNullParameter(((e)object0), "dialog");
                if(a0 != null) {
                    a0.invoke();
                }
                ((e)object0).dismiss();
                return L.INSTANCE;
            }
            case 14: {
                Integer integer1 = (Integer)object0;
                a0.invoke();
                return L.INSTANCE;
            }
            case 15: {
                y y1 = (y)object0;
                if(a0 != null) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
            case 16: {
                y y2 = (y)object0;
                if(a0 != null) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
            case 17: {
                y y3 = (y)object0;
                if(a0 != null) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
            default: {
                y y0 = (y)object0;
                if(a0 != null) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
        }
    }
}

