package U6;

import B6.e;
import S6.b;
import S6.c;
import S6.d;
import S6.f;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build.VERSION;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.J;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.emoticon.controller.n;
import com.kakao.emoticon.ui.KeyboardDetectorLayout;
import com.kakao.emoticon.ui.KeyboardEmoticonManager.ShowType;
import com.kakao.emoticon.ui.widget.EmoticonKeyboardLayout;
import com.kakao.emoticon.util.ActionTracker;
import com.kakao.emoticon.util.ScreenUtils;
import com.kakao.emoticon.util.i;
import java.util.concurrent.ConcurrentHashMap;

public final class p implements c, l {
    public final Activity a;
    public final Activity b;
    public final J c;
    public KeyboardDetectorLayout d;
    public PopupWindow e;
    public n f;
    public FrameLayout g;
    public FrameLayout h;
    public final com.kakao.emoticon.controller.l i;
    public f j;
    public ConcurrentHashMap k;
    public KeyboardEmoticonManager.ShowType l;
    public boolean m;
    public int n;

    public p(Activity activity0, b b0) {
        super();
        this.l = KeyboardEmoticonManager.ShowType.DEFAULT;
        this.n = -1;
        if(activity0 == null) {
            throw new RuntimeException("activity is null!");
        }
        this.a = activity0;
        this.b = activity0;
        this.i = new com.kakao.emoticon.controller.l(activity0, b0);
    }

    public p(J j0, b b0) {
        super();
        this.l = KeyboardEmoticonManager.ShowType.DEFAULT;
        this.n = -1;
        if(j0 == null) {
            throw new RuntimeException("fragment is null!");
        }
        this.c = j0;
        this.a = j0.getActivity();
        this.i = new com.kakao.emoticon.controller.l(j0.getActivity(), b0);
    }

    public final void a() {
        if(ScreenUtils.INSTANCE.getOrientation() == 2) {
            int v = this.n;
            if(v > 0) {
                this.f.setKeyboardHeight(v, 2);
            }
        }
        int v1 = this.f.getKeyboardHeight();
        if(this.d.isKeyboardOn()) {
            PopupWindow popupWindow0 = this.e;
            if(popupWindow0 != null) {
                popupWindow0.setHeight(v1);
            }
        }
        else {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.h.getLayoutParams();
            if(viewGroup$LayoutParams0.height != v1) {
                viewGroup$LayoutParams0.height = v1;
                this.h.setLayoutParams(viewGroup$LayoutParams0);
            }
        }
    }

    public final void b() {
        this.a.getWindow().getDecorView().setBackgroundColor(-1);
        this.k = new ConcurrentHashMap();
        int v = (int)KakaoEmoticon.getApplication().getResources().getDimension(B6.c.emoticon_keyboard_height);
        int v1 = (int)KakaoEmoticon.getApplication().getResources().getDimension(B6.c.emoticon_keyboard_height_landscape);
        int v2 = (int)KakaoEmoticon.getApplication().getResources().getDimension(B6.c.emoticon_keyboard_min_height);
        int v3 = ScreenUtils.INSTANCE.getOrientation() == 2 ? ScreenUtils.INSTANCE.getHeight() : ScreenUtils.INSTANCE.getWidth();
        int v4 = ScreenUtils.INSTANCE.getStatusBarHeight(KakaoEmoticon.getApplication().getResources());
        n n0 = new n(this.a.getBaseContext(), v, v1, v2, v3 - v4);
        this.f = n0;
        n0.setShowType(this.l);
    }

    public final void c(View view0, View view1) {
        if(view0 != null && view1 != null) {
            KeyboardDetectorLayout keyboardDetectorLayout0 = (KeyboardDetectorLayout)view0.findViewById(e.keyboard_detector_layout);
            this.d = keyboardDetectorLayout0;
            keyboardDetectorLayout0.setKeyboardStateChangedListener(this);
            this.g = (FrameLayout)view0.findViewById(e.contents_layout);
            this.h = (FrameLayout)view0.findViewById(e.emoticon_layout);
            this.g.addView(view1);
            this.b();
        }
    }

    @Override  // U6.l
    public void clear() {
        if(this.e()) {
            this.hide();
        }
    }

    public final boolean d(View view0) {
        if(!p.isVisible(view0)) {
            return false;
        }
        for(int v = 0; v < this.h.getChildCount(); ++v) {
            if(view0 == this.h.getChildAt(v)) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        return this.e != null && this.e.isShowing();
    }

    public final void f(View view0) {
        if(this.d(view0)) {
            return;
        }
        this.h.addView(view0, -1, -1);
        int v = this.f.getKeyboardHeight();
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.h.getLayoutParams();
        if(viewGroup$LayoutParams0.height != v) {
            viewGroup$LayoutParams0.height = v;
            this.h.setLayoutParams(viewGroup$LayoutParams0);
        }
        this.h.setVisibility(0);
        com.kakao.emoticon.controller.l l0 = this.i;
        if(l0 != null) {
            l0.onViewAppear();
        }
        ActionTracker.pushLog("A001", "01", null);
        f f0 = this.j;
        if(f0 != null) {
            f0.onEmoticonTabShown();
        }
    }

    public final void g(View view0) {
        if(this.k.containsKey(view0)) {
            return;
        }
        PopupWindow popupWindow0 = new PopupWindow(view0, -1, -2, false);
        this.e = popupWindow0;
        popupWindow0.setInputMethodMode(2);
        popupWindow0.setSoftInputMode(16);
        int v = this.f.getKeyboardHeight();
        PopupWindow popupWindow1 = this.e;
        if(popupWindow1 != null) {
            popupWindow1.setHeight(v);
        }
        KeyboardDetectorLayout keyboardDetectorLayout0 = this.d;
        int v1 = this.f.getKeyboardHeight();
        int v2 = this.d == null || this.d.getRootWindowInsets().getDisplayCutout() == null ? 0 : this.d.getRootWindowInsets().getDisplayCutout().getSafeInsetTop();
        int v3 = this.d == null || Build.VERSION.SDK_INT < 29 || this.d.getRootWindowInsets().getStableInsetBottom() - this.d.getRootWindowInsets().getMandatorySystemGestureInsets().bottom == 0 ? 0 : this.d.getRootWindowInsets().getMandatorySystemGestureInsets().bottom;
        popupWindow0.showAtLocation(keyboardDetectorLayout0, 0, 0, ScreenUtils.INSTANCE.getHeight() + v2 - v1 - v3);
        popupWindow0.setOnDismissListener(new U6.n(this, popupWindow0));
        this.k.put(view0, popupWindow0);
        com.kakao.emoticon.controller.l l0 = this.i;
        if(l0 != null) {
            l0.onViewAppear();
        }
        KakaoEmoticon.getMainHandler().postDelayed(new m(this, 3), 100L);
        ActionTracker.pushLog("A001", "01", null);
        f f0 = this.j;
        if(f0 != null) {
            f0.onEmoticonTabShown();
        }
    }

    public void hide() {
        if(this.e == null || !this.e.isShowing()) {
            this.h.removeAllViews();
            this.h.setVisibility(8);
        }
        else {
            this.h.post(new m(this, 0));
        }
        com.kakao.emoticon.controller.l l0 = this.i;
        if(l0 != null) {
            l0.hideContentView();
        }
        f f0 = this.j;
        if(f0 != null) {
            f0.onEmoticonTabHidden();
        }
    }

    public View inflate(LayoutInflater layoutInflater0, int v, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(B6.f.kakao_emoticon_empty, viewGroup0, z);
        this.c(view0, layoutInflater0.inflate(v, viewGroup0, z));
        return view0;
    }

    public View inflate(LayoutInflater layoutInflater0, View view0, ViewGroup viewGroup0, boolean z) {
        View view1 = layoutInflater0.inflate(B6.f.kakao_emoticon_empty, viewGroup0, z);
        this.c(view1, view0);
        return view1;
    }

    public void inflateEmoticonLayout(EmoticonKeyboardLayout emoticonKeyboardLayout0) {
        ViewGroup viewGroup0;
        if(emoticonKeyboardLayout0 == null) {
            throw new RuntimeException("emoticonKeyboardLayout is null!!");
        }
        Activity activity0 = this.b;
        if(activity0 == null) {
            viewGroup0 = this.c == null ? null : ((ViewGroup)((ViewGroup)this.c.getView().getParent()).getChildAt(0));
        }
        else {
            viewGroup0 = (ViewGroup)((ViewGroup)activity0.findViewById(0x1020002)).getChildAt(0);
        }
        this.d = (KeyboardDetectorLayout)((LayoutInflater)this.a.getSystemService("layout_inflater")).inflate(B6.f.emoticon_sdk_keyboard_detector, null);
        if(viewGroup0 == null) {
            throw new RuntimeException("rootView is null!!");
        }
        viewGroup0.addView(this.d, 0);
        this.d.setKeyboardStateChangedListener(this);
        this.h = emoticonKeyboardLayout0;
        this.m = true;
        this.b();
    }

    // 去混淆评级： 低(20)
    public boolean isShowing() {
        return this.e() || this.h != null && this.h.getVisibility() == 0;
    }

    // 去混淆评级： 低(30)
    public boolean isShowing(View view0) {
        return this.isShowing() && (this.k.containsKey(view0) || this.d(view0));
    }

    public static boolean isVisible(View view0) {
        return view0 != null && view0.getVisibility() == 0;
    }

    @Override  // S6.c
    public void onConfigurationChanged(Configuration configuration0) {
        this.i.onConfigurationChanged();
        if(this.e() && this.f.isHeightTooSmall()) {
            this.hide();
            return;
        }
        if(this.e()) {
            this.hide();
            this.h.post(new m(this, 1));
            return;
        }
        if(this.isShowing()) {
            this.a();
        }
    }

    @Override  // S6.c
    public void onDestroy() {
        this.hide();
        this.i.onDestroy();
    }

    @Override  // U6.l
    public void onKeyboardHeightChanged(int v, int v1) {
        stringBuilder0.toString();
        if(this.f.getKeyboardHeight(v1) != v) {
            this.f.setKeyboardHeight(v, v1);
            if(this.isShowing()) {
                this.a();
            }
        }
    }

    @Override  // U6.l
    public void onKeyboardHidden() {
        if(this.e()) {
            this.hide();
        }
    }

    @Override  // U6.l
    public void onKeyboardShown() {
        if(this.h != null && this.h.getVisibility() == 0) {
            this.hide();
        }
    }

    @Override  // S6.c
    public void onPause() {
    }

    @Override  // S6.c
    public void onResume() {
    }

    public void setContentView(int v) {
        Activity activity0 = this.b;
        if(activity0 == null) {
            throw new RuntimeException("activity is null!");
        }
        activity0.setContentView(B6.f.kakao_emoticon_empty);
        this.c(((ViewGroup)((ViewGroup)activity0.findViewById(0x1020002)).getChildAt(0)), View.inflate(activity0.getBaseContext(), v, null));
    }

    public void setContentView(View view0) {
        Activity activity0 = this.b;
        if(activity0 == null) {
            throw new RuntimeException("activity is null!");
        }
        activity0.setContentView(B6.f.kakao_emoticon_empty);
        this.c(((ViewGroup)((ViewGroup)activity0.findViewById(0x1020002)).getChildAt(0)), view0);
    }

    public void setKeyboardType(KeyboardEmoticonManager.ShowType keyboardEmoticonManager$ShowType0) {
        n n0 = this.f;
        if(n0 != null) {
            n0.setShowType(keyboardEmoticonManager$ShowType0);
        }
        this.l = keyboardEmoticonManager$ShowType0;
    }

    public void setLandscapeKeyboardHeight(int v) {
        if(v >= KakaoEmoticon.getApplication().getResources().getDimensionPixelSize(B6.c.emoticon_keyboard_popup_min_height)) {
            this.n = v;
        }
    }

    public void setLoginClickListener(d d0) {
        this.i.setLoginClickListener(d0);
    }

    public void setLoginText(String s, String s1) {
        this.i.setLoginText(s, s1);
    }

    public void setOnEmoticonListener(f f0) {
        this.j = f0;
    }

    public void setOnKeyboardListener(S6.e e0) {
    }

    public void show() {
        this.h.removeAllViews();
        if(ScreenUtils.INSTANCE.getOrientation() == 2) {
            int v = this.n;
            if(v > 0) {
                this.f.setKeyboardHeight(v, 2);
                stringBuilder0.toString();
            }
        }
        if(!this.m && !this.f.isHeightTooSmall()) {
            int v1 = o.a[this.l.ordinal()];
            com.kakao.emoticon.controller.l l0 = this.i;
            switch(v1) {
                case 1: {
                    if(this.d.isKeyboardOn()) {
                        this.g(l0.getContentView());
                        return;
                    }
                    i.showSoftInput(this.h.getContext(), this.h, 1);
                    this.f(l0.getContentView());
                    break;
                }
                case 2: {
                    this.f(l0.getContentView());
                    return;
                label_13:
                    if(v1 == 3) {
                        if(this.d.isKeyboardOn()) {
                            this.g(l0.getContentView());
                            return;
                        }
                        this.f(l0.getContentView());
                        return;
                    }
                    break;
                }
                default: {
                    goto label_13;
                }
            }
            return;
        }
        this.m = false;
        i.hideSoftInput(this.h.getContext(), this.h);
        KakaoEmoticon.getMainHandler().postDelayed(new m(this, 2), 100L);
    }

    public void showOrHide() {
        if(this.isShowing()) {
            this.hide();
            return;
        }
        this.show();
    }
}

