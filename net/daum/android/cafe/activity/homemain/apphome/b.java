package net.daum.android.cafe.activity.homemain.apphome;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.homeedit.AppHomeDownloadResult;

public final class b extends io.reactivex.subscribers.b {
    public final AppHomeRepository c;

    public b(AppHomeRepository appHomeRepository0) {
        this.c = appHomeRepository0;
        super();
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
        this.c.d = false;
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "e");
        this.c.d = true;
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        this.onNext(((AppHomeDownloadResult)object0));
    }

    public void onNext(AppHomeDownloadResult appHomeDownloadResult0) {
        A.checkNotNullParameter(appHomeDownloadResult0, "result");
        this.c.requestUpdateAppHome(appHomeDownloadResult0);
    }
}

