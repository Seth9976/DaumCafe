package Gc;

import android.os.Build.VERSION;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.popular.usecase.a;
import net.daum.android.cafe.activity.popular.usecase.b;
import net.daum.android.cafe.v5.domain.usecase.compat.d;
import net.daum.android.cafe.v5.domain.usecase.compat.e;
import v7.N;

public final class i implements d {
    public final int a;
    public final Object b;

    public i(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.compat.d
    public final N provideApi() {
        switch(this.a) {
            case 0: {
                N n1 = ((j)this.b).b.getEventInfo(Build.VERSION.SDK_INT, 6050101);
                A.checkNotNullExpressionValue(n1, "getEventInfo(...)");
                return n1;
            }
            case 1: {
                return ((a)this.b).b.loadDailyCategories();
            }
            case 2: {
                return ((b)this.b).b.loadArticlesList();
            }
            case 3: {
                return (N)this.b;
            }
            default: {
                N n0 = ((e)this.b).b.getCafeLists();
                A.checkNotNullExpressionValue(n0, "getCafeLists(...)");
                return n0;
            }
        }
    }
}

