package yc;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import td.i;

public final class w extends B {
    public static final int $stable = 8;

    public w(Uri uri0) {
        A.checkNotNullParameter(uri0, "uri");
        super(uri0);
    }

    @Override  // yc.B
    public MainTab getStartTab() {
        return MainTab.OCAFE;
    }

    @Override  // yc.B
    public void startActivityByScheme(Context context0) {
        A.checkNotNullParameter(context0, "context");
        i i0 = i.Companion.of(this.a);
        if(i0 != null) {
            i0.launch(context0);
        }
    }
}

