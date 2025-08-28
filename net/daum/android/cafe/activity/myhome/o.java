package net.daum.android.cafe.activity.myhome;

import io.reactivex.subscribers.b;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.FavoriteFolders;

public final class o extends b {
    public final p c;

    public o(p p0) {
        this.c = p0;
        super();
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
        p.access$getView$p(this.c).setRefresh(false);
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "error");
        p p0 = this.c;
        if(throwable0 instanceof Exception) {
            p.access$getView$p(p0).showErrorLayout(ExceptionCode.getErrorLayoutType(((Exception)throwable0)));
        }
        p.access$getView$p(p0).setRefresh(false);
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        this.onNext(((FavoriteFolders)object0));
    }

    public void onNext(FavoriteFolders favoriteFolders0) {
        A.checkNotNullParameter(favoriteFolders0, "favoriteFolders");
        p p0 = this.c;
        p.access$getView$p(p0).onUpdateData(favoriteFolders0);
        if(favoriteFolders0.isShowBizBoard()) {
            p0.loadBizBoard();
            return;
        }
        p.access$getView$p(p0).hideBizBoard();
    }
}

