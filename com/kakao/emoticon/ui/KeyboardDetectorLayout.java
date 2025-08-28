package com.kakao.emoticon.ui;

import U6.k;
import U6.l;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.os.Build.VERSION;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.kakao.emoticon.util.ScreenUtils;

public class KeyboardDetectorLayout extends FrameLayout {
    public boolean b;
    public boolean c;
    public k d;

    public KeyboardDetectorLayout(Context context0) {
        this(context0, null, 0);
    }

    public KeyboardDetectorLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public KeyboardDetectorLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    public Activity getActivity(Context context0) {
        while(context0 instanceof ContextWrapper) {
            if(context0 instanceof Activity) {
                return (Activity)context0;
            }
            context0 = ((ContextWrapper)context0).getBaseContext();
        }
        return null;
    }

    public boolean isKeyboardOn() {
        return this.b;
    }

    @Override  // android.view.View
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        this.c = true;
    }

    @Override  // android.widget.FrameLayout
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        int v2 = Build.VERSION.SDK_INT;
        int v3 = this.getRootWindowInsets().getSystemWindowInsetBottom() - this.getRootWindowInsets().getStableInsetBottom();
        if(v2 >= 29 && this.getRootWindowInsets().getStableInsetBottom() - this.getRootWindowInsets().getMandatorySystemGestureInsets().bottom != 0) {
            v3 -= this.getRootWindowInsets().getMandatorySystemGestureInsets().bottom;
        }
        if(v3 <= 0) {
            v3 = 0;
        }
        int v4 = 2;
        if(v3 > 100) {
            if(!this.b) {
                this.b = true;
                this.c = false;
                this.d.removeMessages(2);
                this.d.sendMessageDelayed(Message.obtain(this.d, 2, ((int)this.b), 0), 300L);
            }
            this.d.removeMessages(3);
            Context context0 = this.getContext();
            int v5 = ScreenUtils.INSTANCE.getHeight(context0);
            Context context1 = this.getContext();
            if(v5 >= ScreenUtils.INSTANCE.getWidth(context1)) {
                v4 = 1;
            }
            this.d.sendMessageDelayed(Message.obtain(this.d, 3, v3, v4), 300L);
            return;
        }
        if(this.b) {
            this.b = false;
            this.d.removeMessages(2);
            if(this.c) {
                this.c = false;
                this.d.sendMessageDelayed(Message.obtain(this.d, 2, ((int)this.b), 0), 500L);
                return;
            }
            this.d.sendMessageDelayed(Message.obtain(this.d, 2, ((int)this.b), 0), ((long)(v2 < 29 ? 300 : 0)));
        }
    }

    public void setKeyboardStateChangedListener(l l0) {
        if(this.d == null) {
            k k0 = new k();  // 初始化器: Landroid/os/Handler;-><init>()V
            k0.a = l0;
            this.d = k0;
        }
    }
}

