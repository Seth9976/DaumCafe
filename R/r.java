package r;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.b;
import k.a;
import y0.c;

public final class r extends AppCompatImageView implements u {
    public final b b;

    public r(b b0, Context context0) {
        this.b = b0;
        super(context0, null, a.actionOverflowButtonStyle);
        this.setClickable(true);
        this.setFocusable(true);
        this.setVisibility(0);
        this.setEnabled(true);
        h2.setTooltipText(this, this.getContentDescription());
        this.setOnTouchListener(new q(this, this));
    }

    @Override  // r.u
    public boolean needsDividerAfter() {
        return false;
    }

    @Override  // r.u
    public boolean needsDividerBefore() {
        return false;
    }

    @Override  // android.view.View
    public boolean performClick() {
        if(super.performClick()) {
            return true;
        }
        this.playSoundEffect(0);
        this.b.showOverflowMenu();
        return true;
    }

    @Override  // android.widget.ImageView
    public final boolean setFrame(int v, int v1, int v2, int v3) {
        boolean z = super.setFrame(v, v1, v2, v3);
        Drawable drawable0 = this.getDrawable();
        Drawable drawable1 = this.getBackground();
        if(drawable0 != null && drawable1 != null) {
            int v4 = this.getWidth();
            int v5 = this.getHeight();
            int v6 = Math.max(v4, v5);
            int v7 = (v4 + (this.getPaddingLeft() - this.getPaddingRight())) / 2;
            int v8 = (v5 + (this.getPaddingTop() - this.getPaddingBottom())) / 2;
            c.setHotspotBounds(drawable1, v7 - v6 / 2, v8 - v6 / 2, v7 + v6 / 2, v8 + v6 / 2);
        }
        return z;
    }
}

