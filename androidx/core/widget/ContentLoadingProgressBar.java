package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

public class ContentLoadingProgressBar extends ProgressBar {
    public long b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final i f;
    public final i g;

    public ContentLoadingProgressBar(Context context0) {
        this(context0, null);
    }

    public ContentLoadingProgressBar(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
        this.b = -1L;
        this.c = false;
        this.d = false;
        this.e = false;
        this.f = new i(this, 0);
        this.g = new i(this, 1);
    }

    public void hide() {
        this.post(new i(this, 3));
    }

    @Override  // android.widget.ProgressBar
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.removeCallbacks(this.f);
        this.removeCallbacks(this.g);
    }

    @Override  // android.widget.ProgressBar
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.removeCallbacks(this.f);
        this.removeCallbacks(this.g);
    }

    public void show() {
        this.post(new i(this, 2));
    }
}

