package com.kakao.kphotopicker;

import androidx.lifecycle.Y;
import java.util.List;

public final class g implements Y {
    public final int b;
    public final PreviewFragment c;

    public g(PreviewFragment previewFragment0, int v) {
        this.b = v;
        this.c = previewFragment0;
        super();
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        switch(this.b) {
            case 0: {
                PreviewFragment.initObserve$lambda$11$lambda$7(this.c, ((Integer)object0));
                return;
            }
            case 1: {
                PreviewFragment.initObserve$lambda$11$lambda$8(this.c, ((List)object0));
                return;
            }
            default: {
                PreviewFragment.initObserve$lambda$11$lambda$10(this.c, ((Void)object0));
            }
        }
    }
}

