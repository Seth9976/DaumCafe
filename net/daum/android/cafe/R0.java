package net.daum.android.cafe;

import android.app.Activity;
import android.os.Bundle;
import androidx.work.B;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.appwidget.trend.TrendWorker;

public final class r0 extends d {
    public final MainApplication e;

    public r0(MainApplication mainApplication0) {
        this.e = mainApplication0;
        super();
    }

    @Override  // net.daum.android.cafe.d
    public void onActivityCreated(Activity activity0, Bundle bundle0) {
        A.checkNotNullParameter(activity0, "activity");
        super.onActivityCreated(activity0, bundle0);
        if(this.isFirstActivityCreated()) {
            this.e.getWorkManager().enqueue(new B(TrendWorker.class).build());
        }
    }
}

