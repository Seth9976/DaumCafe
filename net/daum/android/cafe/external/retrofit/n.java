package net.daum.android.cafe.external.retrofit;

import A7.g;
import androidx.room.S;
import net.daum.android.cafe.activity.write.article.o;
import net.daum.android.cafe.schedule.edit.q;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.h;
import pc.f;

public final class n implements g {
    public final int b;
    public final Object c;

    public n(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                ((m)object1).invoke(object0);
                return;
            }
            case 1: {
                ((m)object1).invoke(object0);
                return;
            }
            case 2: {
                ((o)object1).invoke(object0);
                return;
            }
            case 3: {
                Throwable throwable0 = (Throwable)object0;
                ((q)object1).a.showNetworkError();
                ((q)object1).a.finish();
                return;
            }
            case 4: {
                ((h)object1).invoke(object0);
                return;
            }
            case 5: {
                ((S)object1).invoke(object0);
                return;
            }
            case 6: {
                ((S)object1).invoke(object0);
                return;
            }
            case 7: {
                ((S)object1).invoke(object0);
                return;
            }
            case 8: {
                ((S)object1).invoke(object0);
                return;
            }
            case 9: {
                ((f)object1).invoke(object0);
                return;
            }
            default: {
                ((f)object1).invoke(object0);
            }
        }
    }
}

