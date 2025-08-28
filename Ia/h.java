package ia;

import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.lock.LockScreenActivity;

public final class h {
    public static final int $stable = 8;
    public final FrameLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final FrameLayout f;
    public final FrameLayout g;
    public final FrameLayout h;
    public final FrameLayout i;
    public final FrameLayout j;
    public final FrameLayout k;
    public final FrameLayout l;

    public h(LockScreenActivity lockScreenActivity0, View.OnClickListener view$OnClickListener0) {
        A.checkNotNullParameter(lockScreenActivity0, "activity");
        A.checkNotNullParameter(view$OnClickListener0, "keypadClickListener");
        super();
        View view0 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_0);
        A.checkNotNullExpressionValue(view0, "findViewById(...)");
        this.a = (FrameLayout)view0;
        View view1 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_1);
        A.checkNotNullExpressionValue(view1, "findViewById(...)");
        this.b = (FrameLayout)view1;
        View view2 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_2);
        A.checkNotNullExpressionValue(view2, "findViewById(...)");
        this.c = (FrameLayout)view2;
        View view3 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_3);
        A.checkNotNullExpressionValue(view3, "findViewById(...)");
        this.d = (FrameLayout)view3;
        View view4 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_4);
        A.checkNotNullExpressionValue(view4, "findViewById(...)");
        this.e = (FrameLayout)view4;
        View view5 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_5);
        A.checkNotNullExpressionValue(view5, "findViewById(...)");
        this.f = (FrameLayout)view5;
        View view6 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_6);
        A.checkNotNullExpressionValue(view6, "findViewById(...)");
        this.g = (FrameLayout)view6;
        View view7 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_7);
        A.checkNotNullExpressionValue(view7, "findViewById(...)");
        this.h = (FrameLayout)view7;
        View view8 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_8);
        A.checkNotNullExpressionValue(view8, "findViewById(...)");
        this.i = (FrameLayout)view8;
        View view9 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_9);
        A.checkNotNullExpressionValue(view9, "findViewById(...)");
        this.j = (FrameLayout)view9;
        View view10 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_back);
        A.checkNotNullExpressionValue(view10, "findViewById(...)");
        this.k = (FrameLayout)view10;
        View view11 = lockScreenActivity0.findViewById(T0.fl_lock_screen_button_key_cancel);
        A.checkNotNullExpressionValue(view11, "findViewById(...)");
        this.l = (FrameLayout)view11;
        FrameLayout frameLayout0 = this.a;
        FrameLayout frameLayout1 = null;
        if(frameLayout0 == null) {
            A.throwUninitializedPropertyAccessException("key0");
            frameLayout0 = null;
        }
        frameLayout0.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout2 = this.b;
        if(frameLayout2 == null) {
            A.throwUninitializedPropertyAccessException("key1");
            frameLayout2 = null;
        }
        frameLayout2.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout3 = this.c;
        if(frameLayout3 == null) {
            A.throwUninitializedPropertyAccessException("key2");
            frameLayout3 = null;
        }
        frameLayout3.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout4 = this.d;
        if(frameLayout4 == null) {
            A.throwUninitializedPropertyAccessException("key3");
            frameLayout4 = null;
        }
        frameLayout4.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout5 = this.e;
        if(frameLayout5 == null) {
            A.throwUninitializedPropertyAccessException("key4");
            frameLayout5 = null;
        }
        frameLayout5.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout6 = this.f;
        if(frameLayout6 == null) {
            A.throwUninitializedPropertyAccessException("key5");
            frameLayout6 = null;
        }
        frameLayout6.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout7 = this.g;
        if(frameLayout7 == null) {
            A.throwUninitializedPropertyAccessException("key6");
            frameLayout7 = null;
        }
        frameLayout7.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout8 = this.h;
        if(frameLayout8 == null) {
            A.throwUninitializedPropertyAccessException("key7");
            frameLayout8 = null;
        }
        frameLayout8.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout9 = this.i;
        if(frameLayout9 == null) {
            A.throwUninitializedPropertyAccessException("key8");
            frameLayout9 = null;
        }
        frameLayout9.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout10 = this.j;
        if(frameLayout10 == null) {
            A.throwUninitializedPropertyAccessException("key9");
            frameLayout10 = null;
        }
        frameLayout10.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout11 = this.k;
        if(frameLayout11 == null) {
            A.throwUninitializedPropertyAccessException("fl_key_back");
            frameLayout11 = null;
        }
        frameLayout11.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout12 = this.l;
        if(frameLayout12 == null) {
            A.throwUninitializedPropertyAccessException("key_cancel");
            frameLayout12 = null;
        }
        frameLayout12.setOnClickListener(view$OnClickListener0);
        FrameLayout frameLayout13 = this.a;
        if(frameLayout13 == null) {
            A.throwUninitializedPropertyAccessException("key0");
            frameLayout13 = null;
        }
        h.a(this, frameLayout13, "0");
        FrameLayout frameLayout14 = this.b;
        if(frameLayout14 == null) {
            A.throwUninitializedPropertyAccessException("key1");
            frameLayout14 = null;
        }
        h.a(this, frameLayout14, "1");
        FrameLayout frameLayout15 = this.c;
        if(frameLayout15 == null) {
            A.throwUninitializedPropertyAccessException("key2");
            frameLayout15 = null;
        }
        h.a(this, frameLayout15, "2");
        FrameLayout frameLayout16 = this.d;
        if(frameLayout16 == null) {
            A.throwUninitializedPropertyAccessException("key3");
            frameLayout16 = null;
        }
        h.a(this, frameLayout16, "3");
        FrameLayout frameLayout17 = this.e;
        if(frameLayout17 == null) {
            A.throwUninitializedPropertyAccessException("key4");
            frameLayout17 = null;
        }
        h.a(this, frameLayout17, "4");
        FrameLayout frameLayout18 = this.f;
        if(frameLayout18 == null) {
            A.throwUninitializedPropertyAccessException("key5");
            frameLayout18 = null;
        }
        h.a(this, frameLayout18, "5");
        FrameLayout frameLayout19 = this.g;
        if(frameLayout19 == null) {
            A.throwUninitializedPropertyAccessException("key6");
            frameLayout19 = null;
        }
        h.a(this, frameLayout19, "6");
        FrameLayout frameLayout20 = this.h;
        if(frameLayout20 == null) {
            A.throwUninitializedPropertyAccessException("key7");
            frameLayout20 = null;
        }
        h.a(this, frameLayout20, "7");
        FrameLayout frameLayout21 = this.i;
        if(frameLayout21 == null) {
            A.throwUninitializedPropertyAccessException("key8");
            frameLayout21 = null;
        }
        h.a(this, frameLayout21, "8");
        FrameLayout frameLayout22 = this.j;
        if(frameLayout22 == null) {
            A.throwUninitializedPropertyAccessException("key9");
            frameLayout22 = null;
        }
        h.a(this, frameLayout22, "9");
        FrameLayout frameLayout23 = this.l;
        if(frameLayout23 == null) {
            A.throwUninitializedPropertyAccessException("key_cancel");
            frameLayout23 = null;
        }
        String s = lockScreenActivity0.getString(Z0.cancel);
        A.checkNotNullExpressionValue(s, "getString(...)");
        if(frameLayout23.getChildCount() > 0) {
            View view12 = frameLayout23.getChildAt(0);
            TextView textView0 = view12 instanceof TextView ? ((TextView)view12) : null;
            if(textView0 != null) {
                textView0.setText(s);
            }
        }
        frameLayout23.setTag("cancel_key");
        FrameLayout frameLayout24 = this.k;
        if(frameLayout24 == null) {
            A.throwUninitializedPropertyAccessException("fl_key_back");
        }
        else {
            frameLayout1 = frameLayout24;
        }
        frameLayout1.setTag("back_key");
    }

    public static void a(h h0, FrameLayout frameLayout0, String s) {
        h0.getClass();
        if(frameLayout0.getChildCount() > 0) {
            View view0 = frameLayout0.getChildAt(0);
            TextView textView0 = view0 instanceof TextView ? ((TextView)view0) : null;
            if(textView0 != null) {
                textView0.setText(s);
            }
        }
        frameLayout0.setTag(s);
    }

    public final void initView(boolean z) {
        FrameLayout frameLayout0 = this.l;
        if(frameLayout0 == null) {
            A.throwUninitializedPropertyAccessException("key_cancel");
            frameLayout0 = null;
        }
        frameLayout0.setVisibility((z ? 0 : 4));
    }
}

