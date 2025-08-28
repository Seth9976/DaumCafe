package z;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

public final class b implements d {
    public static e a(c c0) {
        return (e)((a)c0).getCardBackground();
    }

    @Override  // z.d
    public ColorStateList getBackgroundColor(c c0) {
        return b.a(c0).getColor();
    }

    @Override  // z.d
    public float getElevation(c c0) {
        return ((a)c0).getCardView().getElevation();
    }

    @Override  // z.d
    public float getMaxElevation(c c0) {
        return b.a(c0).e;
    }

    @Override  // z.d
    public float getMinHeight(c c0) {
        return this.getRadius(c0) * 2.0f;
    }

    @Override  // z.d
    public float getMinWidth(c c0) {
        return this.getRadius(c0) * 2.0f;
    }

    @Override  // z.d
    public float getRadius(c c0) {
        return b.a(c0).getRadius();
    }

    @Override  // z.d
    public void initStatic() {
    }

    @Override  // z.d
    public void initialize(c c0, Context context0, ColorStateList colorStateList0, float f, float f1, float f2) {
        ((a)c0).setCardBackground(new e(f, colorStateList0));
        View view0 = ((a)c0).getCardView();
        view0.setClipToOutline(true);
        view0.setElevation(f1);
        this.setMaxElevation(((a)c0), f2);
    }

    @Override  // z.d
    public void onCompatPaddingChanged(c c0) {
        this.setMaxElevation(c0, this.getMaxElevation(c0));
    }

    @Override  // z.d
    public void onPreventCornerOverlapChanged(c c0) {
        this.setMaxElevation(c0, this.getMaxElevation(c0));
    }

    @Override  // z.d
    public void setBackgroundColor(c c0, ColorStateList colorStateList0) {
        b.a(c0).setColor(colorStateList0);
    }

    @Override  // z.d
    public void setElevation(c c0, float f) {
        ((a)c0).getCardView().setElevation(f);
    }

    @Override  // z.d
    public void setMaxElevation(c c0, float f) {
        e e0 = b.a(c0);
        boolean z = ((a)c0).getUseCompatPadding();
        boolean z1 = ((a)c0).getPreventCornerOverlap();
        if(f != e0.e || e0.f != z || e0.g != z1) {
            e0.e = f;
            e0.f = z;
            e0.g = z1;
            e0.b(null);
            e0.invalidateSelf();
        }
        this.updatePadding(((a)c0));
    }

    @Override  // z.d
    public void setRadius(c c0, float f) {
        e e0 = b.a(c0);
        if(f != e0.a) {
            e0.a = f;
            e0.b(null);
            e0.invalidateSelf();
        }
    }

    @Override  // z.d
    public void updatePadding(c c0) {
        if(!((a)c0).getUseCompatPadding()) {
            ((a)c0).setShadowPadding(0, 0, 0, 0);
            return;
        }
        float f = this.getMaxElevation(((a)c0));
        float f1 = this.getRadius(((a)c0));
        int v = (int)Math.ceil(f.a(f, f1, ((a)c0).getPreventCornerOverlap()));
        int v1 = (int)Math.ceil(f.b(f, f1, ((a)c0).getPreventCornerOverlap()));
        ((a)c0).setShadowPadding(v, v1, v, v1);
    }
}

