package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import k.a;
import r.O1;
import r.S;

public class AppCompatSeekBar extends SeekBar {
    public final S b;

    public AppCompatSeekBar(Context context0) {
        this(context0, null);
    }

    public AppCompatSeekBar(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.seekBarStyle);
    }

    public AppCompatSeekBar(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        O1.checkAppCompatTheme(this, this.getContext());
        S s0 = new S(this);
        this.b = s0;
        s0.a(attributeSet0, v);
    }

    @Override  // android.widget.AbsSeekBar
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        S s0 = this.b;
        Drawable drawable0 = s0.e;
        if(drawable0 != null && drawable0.isStateful()) {
            AppCompatSeekBar appCompatSeekBar0 = s0.d;
            if(drawable0.setState(appCompatSeekBar0.getDrawableState())) {
                appCompatSeekBar0.invalidateDrawable(drawable0);
            }
        }
    }

    @Override  // android.widget.AbsSeekBar
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable0 = this.b.e;
        if(drawable0 != null) {
            drawable0.jumpToCurrentState();
        }
    }

    @Override  // android.widget.AbsSeekBar
    public final void onDraw(Canvas canvas0) {
        __monitor_enter(this);
        try {
            super.onDraw(canvas0);
            this.b.d(canvas0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

