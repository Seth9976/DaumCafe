package net.daum.android.cafe.activity.cafe.menu;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.a;
import net.daum.android.cafe.favorite.k;
import net.daum.android.cafe.model.RequestResult;

public final class b implements l {
    public final int b;
    public final MenuViewModel c;
    public final a d;

    public b(MenuViewModel menuViewModel0, a a0, int v) {
        this.b = v;
        this.c = menuViewModel0;
        this.d = a0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((RequestResult)object0), "it");
                this.c.a(this.d);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                this.c.getClass();
                Integer integer0 = k.Companion.getErrorMessageResId(this.d, ((Throwable)object0));
                this.c.p.postValue(integer0);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                this.c.getClass();
                Integer integer1 = k.Companion.getErrorMessageResId(this.d, ((Throwable)object0));
                this.c.p.postValue(integer1);
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((RequestResult)object0), "it");
                this.c.a(this.d);
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                this.c.getClass();
                Integer integer2 = k.Companion.getErrorMessageResId(this.d, ((Throwable)object0));
                this.c.p.postValue(integer2);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((RequestResult)object0), "it");
                this.c.a(this.d);
                return L.INSTANCE;
            }
        }
    }
}

