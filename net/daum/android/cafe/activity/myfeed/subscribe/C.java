package net.daum.android.cafe.activity.myfeed.subscribe;

import G1.o;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import kotlin.jvm.internal.A;

public final class c implements o, androidx.activity.result.c {
    public final w b;

    public c(w w0) {
        this.b = w0;
        super();
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        Intent intent0 = ((ActivityResult)object0).getData();
        if(intent0 != null && intent0.getBooleanExtra("RELOAD_ARTICLE_LIST", false)) {
            SubscribeViewModel.loadInit$default(this.b.m(), null, null, 3, null);
        }
    }

    @Override  // G1.o
    public void onRefresh() {
        SubscribeViewModel.loadInit$default(this.b.m(), null, null, 3, null);
    }
}

