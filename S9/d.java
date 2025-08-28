package S9;

import U7.l;
import io.reactivex.disposables.b;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.comment.y;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.CommentsSearchResult;

public final class d implements l {
    public final int b;
    public final f c;

    public d(f f0, int v) {
        this.b = v;
        this.c = f0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((Throwable)object0), "e");
                this.c.b(((Throwable)object0), true);
                return L.INSTANCE;
            }
            case 1: {
                b b0 = (b)object0;
                ((y)this.c.b).showOrHideRefreshIndicator(true);
                this.c.h = true;
                return L.INSTANCE;
            }
            case 2: {
                CommentsSearchResult commentsSearchResult0 = (CommentsSearchResult)object0;
                ((y)this.c.b).showOrHideRefreshIndicator(false);
                this.c.h = false;
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((Throwable)object0), "throwable");
                this.c.b(((Throwable)object0), false);
                return L.INSTANCE;
            }
            case 4: {
                Throwable throwable1 = (Throwable)object0;
                ((y)this.c.b).showOrHideRefreshIndicator(false);
                this.c.h = false;
                return L.INSTANCE;
            }
            case 5: {
                b b1 = (b)object0;
                ((y)this.c.b).showOrHideRefreshIndicator(true);
                this.c.h = true;
                return L.INSTANCE;
            }
            case 6: {
                Comments comments0 = (Comments)object0;
                ((y)this.c.b).showOrHideRefreshIndicator(false);
                this.c.h = false;
                return L.INSTANCE;
            }
            default: {
                Throwable throwable0 = (Throwable)object0;
                ((y)this.c.b).showOrHideRefreshIndicator(false);
                this.c.h = false;
                return L.INSTANCE;
            }
        }
    }
}

