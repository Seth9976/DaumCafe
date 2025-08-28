package com.kakao.keditor.plugin;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;

public final class a implements c {
    public final int b;
    public final ActivityResultHandler c;

    public a(ActivityResultHandler activityResultHandler0, int v) {
        this.b = v;
        this.c = activityResultHandler0;
        super();
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        if(this.b != 0) {
            DefaultImpls.registerForActivityResult$lambda$1(this.c, ((ActivityResult)object0));
            return;
        }
        DefaultImpls.registerForActivityResult$lambda$0(this.c, ((ActivityResult)object0));
    }
}

