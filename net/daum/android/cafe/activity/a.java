package net.daum.android.cafe.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import androidx.activity.G;
import com.kakao.tiara.data.Meta;
import com.kakao.tiara.data.Search;
import io.reactivex.disposables.b;
import java.util.Map;
import kotlin.jvm.internal.A;
import l.w;
import net.daum.android.cafe.e;
import net.daum.android.cafe.extension.f0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.c;
import net.daum.android.cafe.external.tiara.i;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.util.z0;

public class a extends w {
    public static final int $stable = 8;
    public final e m;
    public boolean n;
    public boolean o;
    public final io.reactivex.disposables.a p;
    public long q;

    public a() {
        super();
        this.m = new e(this);
        this.n = true;
        this.p = new io.reactivex.disposables.a();
    }

    public final void addToDispose(b b0) {
        A.checkNotNullParameter(b0, "disposable");
        this.p.add(b0);
    }

    public void clearStatusBarFullScreen() {
        if(this.o) {
            Window window0 = this.getWindow();
            A.checkNotNullExpressionValue(window0, "getWindow(...)");
            f0.setStatusBarFullScreen(window0, false);
            this.o = false;
        }
    }

    public final void clickCode(Layer layer0, Search search0, i i0, Map map0) {
        A.checkNotNullParameter(layer0, "layer");
        n n0 = this.g();
        if(n0 != null) {
            t.click(n0.getSection(), n0.getPage(), layer0, search0, i0, map0);
        }
    }

    public static void clickCode$default(a a0, Layer layer0, Search search0, i i0, Map map0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clickCode");
        }
        if((v & 2) != 0) {
            search0 = null;
        }
        if((v & 4) != 0) {
            i0 = null;
        }
        if((v & 8) != 0) {
            map0 = null;
        }
        a0.clickCode(layer0, search0, i0, map0);
    }

    @Override  // android.app.Activity
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
        A.checkNotNullParameter(motionEvent0, "ev");
        try {
            return super.dispatchTouchEvent(motionEvent0);
        }
        catch(IllegalArgumentException | IllegalStateException unused_ex) {
            return false;
        }
    }

    @Override  // android.app.Activity
    public void finish() {
        super.finish();
        this.m.finish();
    }

    public n g() {
        return null;
    }

    public boolean getNeedRequestOrientationPortrait() {
        return !z0.isTablet();
    }

    public G getOnBackPressedCallback() {
        return null;
    }

    public final boolean isFirstOnResume() {
        return this.n;
    }

    public final boolean isVisible() {
        return this.m.isVisible();
    }

    @Override  // androidx.fragment.app.O
    public void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        this.m.onActivityResult(v, v1);
    }

    @Override  // androidx.fragment.app.O
    public void onCreate(Bundle bundle0) {
        if(this.getNeedRequestOrientationPortrait()) {
            this.setRequestedOrientation(1);
        }
        super.onCreate(bundle0);
        this.q = System.currentTimeMillis();
        this.m.onCreate();
        G g0 = this.getOnBackPressedCallback();
        if(g0 != null) {
            this.getOnBackPressedDispatcher().addCallback(this, g0);
        }
    }

    @Override  // l.w
    public void onDestroy() {
        super.onDestroy();
        if(this.q != 0L) {
            long v = System.currentTimeMillis() - this.q;
            n n0 = this.g();
            if(n0 != null && n0.isEnabledUsage()) {
                t.usageView$default(n0.getSection(), n0.getPage(), v, null, 8, null);
            }
            this.q = 0L;
        }
        this.m.onDestroy();
        this.p.dispose();
    }

    @Override  // androidx.activity.ComponentActivity
    public void onNewIntent(Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        super.onNewIntent(intent0);
        this.m.onNewIntent();
    }

    @Override  // androidx.fragment.app.O
    public void onPause() {
        super.onPause();
        this.m.onPause();
    }

    @Override  // l.w
    public void onPostCreate(Bundle bundle0) {
        super.onPostCreate(bundle0);
        this.m.onPostCreate();
    }

    @Override  // l.w
    public void onPostResume() {
        super.onPostResume();
        this.m.onPostResume();
    }

    @Override  // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        this.m.onRestart();
    }

    @Override  // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "savedInstanceState");
        super.onRestoreInstanceState(bundle0);
        this.m.onRestoreInstanceState();
    }

    @Override  // androidx.fragment.app.O
    public void onResume() {
        super.onResume();
        this.m.onResume();
        n n0 = this.g();
        if(n0 != null && n0.isEnabledPV() && this.n) {
            t.pageView(n0.getSection(), n0.getPage());
            this.n = false;
        }
    }

    @Override  // androidx.activity.ComponentActivity
    public void onSaveInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outState");
        super.onSaveInstanceState(bundle0);
        this.m.onSaveInstanceState();
    }

    @Override  // l.w
    public void onStart() {
        super.onStart();
        this.m.onStart();
    }

    @Override  // l.w
    public final void onStop() {
        super.onStop();
        this.m.onStop();
    }

    public final void pageView(c c0, Meta meta0) {
        n n0 = this.g();
        if(n0 != null) {
            TiaraSectionKt.pageView(n0, (c0 == null ? null : c0.toMap()), meta0);
        }
    }

    public static void pageView$default(a a0, c c0, Meta meta0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pageView");
        }
        if((v & 1) != 0) {
            c0 = null;
        }
        if((v & 2) != 0) {
            meta0 = null;
        }
        a0.pageView(c0, meta0);
    }

    public void setStatusBarFullScreen() {
        if(!this.o) {
            Window window0 = this.getWindow();
            A.checkNotNullExpressionValue(window0, "getWindow(...)");
            f0.setStatusBarFullScreen(window0, true);
            this.o = true;
        }
    }
}

