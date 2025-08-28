package androidx.core.splashscreen;

import android.content.ClipData;
import android.view.ContentInfo.Builder;
import android.view.ContentInfo;
import android.view.View;
import android.window.SplashScreenView;

public abstract class k {
    public static boolean B(View view0) {
        return view0 instanceof SplashScreenView;
    }

    public static ContentInfo.Builder i(ClipData clipData0, int v) {
        return new ContentInfo.Builder(clipData0, v);
    }

    public static ContentInfo.Builder j(ContentInfo contentInfo0) {
        return new ContentInfo.Builder(contentInfo0);
    }

    public static ContentInfo l(Object object0) [...] // Inlined contents

    public static SplashScreenView o(View view0) [...] // Inlined contents

    public static void r() {
    }
}

