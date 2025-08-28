package net.daum.android.cafe.favorite;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class FavoriteBoardAction.insertFavoriteBoard.2 extends FunctionReferenceImpl implements l {
    public FavoriteBoardAction.insertFavoriteBoard.2(Object object0) {
        super(1, object0, v.class, "onError", "onError(Ljava/lang/Throwable;)V", 0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Throwable)object0));
        return L.INSTANCE;
    }

    public final void invoke(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "p0");
        v.access$onError(((v)this.receiver), throwable0);
    }
}

