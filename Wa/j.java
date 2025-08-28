package Wa;

import io.reactivex.subscribers.b;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.select.SelectHotplaceActivity;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.util.x0;

public final class j extends b {
    public final SelectHotplaceActivity c;

    public j(SelectHotplaceActivity selectHotplaceActivity0) {
        this.c = selectHotplaceActivity0;
        super();
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
        x0.showToast(this.c, Z0.HotplyNotiSettingFragment_hotply_subscribed);
        this.c.setResult(-1);
        this.c.finish();
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "e");
        String s = SelectHotplaceActivity.access$getToastMsg(this.c, throwable0);
        x0.showToast(this.c, s);
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        this.onNext(((RequestResult)object0));
    }

    public void onNext(RequestResult requestResult0) {
        A.checkNotNullParameter(requestResult0, "response");
    }
}

