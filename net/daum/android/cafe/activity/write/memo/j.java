package net.daum.android.cafe.activity.write.memo;

import androidx.activity.G;

public final class j extends G {
    public final WriteFragment a;

    public j(WriteFragment writeFragment0) {
        this.a = writeFragment0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        this.a.consumeBackKey();
    }
}

