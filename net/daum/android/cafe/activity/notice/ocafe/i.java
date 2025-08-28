package net.daum.android.cafe.activity.notice.ocafe;

import io.reactivex.subscribers.b;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.mynotice.NoticeOcafeActions;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class i extends b {
    public final j c;
    public final boolean d;

    public i(j j0, boolean z) {
        this.c = j0;
        this.d = z;
        super();
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
        j.access$getView$p(this.c).setRefresh(false);
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "error");
        j j0 = this.c;
        if(throwable0 instanceof Exception) {
            ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(((Exception)throwable0));
            A.checkNotNullExpressionValue(errorLayoutType0, "getErrorLayoutType(...)");
            j.access$getView$p(j0).showErrorLayout(errorLayoutType0);
        }
        j.access$getView$p(j0).setRefresh(false);
        j.access$getView$p(j0).layoutUpdateWithItemCount(0);
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        this.onNext(((NoticeOcafeActions)object0));
    }

    public void onNext(NoticeOcafeActions noticeOcafeActions0) {
        A.checkNotNullParameter(noticeOcafeActions0, "noticeCafeActions");
        j.access$getView$p(this.c).renderData(noticeOcafeActions0, this.d);
        int v = noticeOcafeActions0.getListCnt();
        j.access$getView$p(this.c).layoutUpdateWithItemCount(v);
    }
}

