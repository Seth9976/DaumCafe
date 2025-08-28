package S9;

import A7.o;
import Ac.c;
import F9.d;
import U7.l;
import androidx.room.support.f;
import bd.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.CommentsSearchResult;

public final class e implements o {
    public final int b;
    public final l c;

    public e(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // A7.o
    public final Object apply(Object object0) {
        l l0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(object0, "p0");
                return (CommentsSearchResult)((d)l0).invoke(object0);
            }
            case 1: {
                A.checkNotNullParameter(object0, "p0");
                return (Comments)((d)l0).invoke(object0);
            }
            case 2: {
                A.checkNotNullParameter(object0, "p0");
                return (Articles)((c)l0).invoke(object0);
            }
            case 3: {
                A.checkNotNullParameter(object0, "p0");
                return (Articles)((f)l0).invoke(object0);
            }
            case 4: {
                A.checkNotNullParameter(object0, "p0");
                return (Articles)((a)l0).invoke(object0);
            }
            default: {
                A.checkNotNullParameter(object0, "p0");
                return (Comments)((a)l0).invoke(object0);
            }
        }
    }
}

