package com.google.android.material.appbar;

import O4.b;
import O4.k;
import O4.l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View.MeasureSpec;
import android.view.View;
import android.widget.ImageView.ScaleType;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.G0;
import com.google.android.material.internal.K;
import com.google.android.material.internal.M;
import q.p;
import q5.j;
import x5.a;
import y0.c;

public class MaterialToolbar extends Toolbar {
    public Integer V;
    public boolean W;
    public boolean a0;
    public ImageView.ScaleType b0;
    public Boolean c0;
    public static final int d0;
    public static final ImageView.ScaleType[] e0;

    static {
        MaterialToolbar.d0 = k.Widget_MaterialComponents_Toolbar;
        MaterialToolbar.e0 = new ImageView.ScaleType[]{ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    }

    public MaterialToolbar(Context context0) {
        this(context0, null);
    }

    public MaterialToolbar(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.toolbarStyle);
    }

    public MaterialToolbar(Context context0, AttributeSet attributeSet0, int v) {
        super(a.wrap(context0, attributeSet0, v, MaterialToolbar.d0), attributeSet0, v);
        Context context1 = this.getContext();
        TypedArray typedArray0 = K.obtainStyledAttributes(context1, attributeSet0, l.MaterialToolbar, v, MaterialToolbar.d0, new int[0]);
        if(typedArray0.hasValue(l.MaterialToolbar_navigationIconTint)) {
            this.setNavigationIconTint(typedArray0.getColor(l.MaterialToolbar_navigationIconTint, -1));
        }
        this.W = typedArray0.getBoolean(l.MaterialToolbar_titleCentered, false);
        this.a0 = typedArray0.getBoolean(l.MaterialToolbar_subtitleCentered, false);
        int v1 = typedArray0.getInt(l.MaterialToolbar_logoScaleType, -1);
        if(v1 >= 0) {
            ImageView.ScaleType[] arr_imageView$ScaleType = MaterialToolbar.e0;
            if(v1 < arr_imageView$ScaleType.length) {
                this.b0 = arr_imageView$ScaleType[v1];
            }
        }
        if(typedArray0.hasValue(l.MaterialToolbar_logoAdjustViewBounds)) {
            this.c0 = Boolean.valueOf(typedArray0.getBoolean(l.MaterialToolbar_logoAdjustViewBounds, false));
        }
        typedArray0.recycle();
        Drawable drawable0 = this.getBackground();
        ColorStateList colorStateList0 = drawable0 == null ? ColorStateList.valueOf(0) : f5.a.getColorStateListOrNull(drawable0);
        if(colorStateList0 != null) {
            j j0 = new j();
            j0.setFillColor(colorStateList0);
            j0.initializeElevationOverlay(context1);
            j0.setElevation(G0.getElevation(this));
            G0.setBackground(this, j0);
        }
    }

    public void clearNavigationIconTint() {
        this.V = null;
        Drawable drawable0 = this.getNavigationIcon();
        if(drawable0 != null) {
            c.setTintList(c.wrap(drawable0.mutate()), null);
            this.setNavigationIcon(drawable0);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.b0;
    }

    public Integer getNavigationIconTint() {
        return this.V;
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void inflateMenu(int v) {
        Menu menu0 = this.getMenu();
        if(menu0 instanceof p) {
            ((p)menu0).stopDispatchingItemsChanged();
        }
        super.inflateMenu(v);
        if(menu0 instanceof p) {
            ((p)menu0).startDispatchingItemsChanged();
        }
    }

    public boolean isLogoAdjustViewBounds() {
        return this.c0 != null && this.c0.booleanValue();
    }

    public boolean isSubtitleCentered() {
        return this.a0;
    }

    public boolean isTitleCentered() {
        return this.W;
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q5.k.setParentAbsoluteElevation(this);
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        if(this.W || this.a0) {
            TextView textView0 = M.getTitleTextView(this);
            TextView textView1 = M.getSubtitleTextView(this);
            if(textView0 != null || textView1 != null) {
                int v4 = this.getMeasuredWidth();
                int v5 = this.getPaddingLeft();
                int v6 = v4 - this.getPaddingRight();
                for(int v7 = 0; v7 < this.getChildCount(); ++v7) {
                    View view0 = this.getChildAt(v7);
                    if(view0.getVisibility() != 8 && view0 != textView0 && view0 != textView1) {
                        if(view0.getRight() < v4 / 2 && view0.getRight() > v5) {
                            v5 = view0.getRight();
                        }
                        if(view0.getLeft() > v4 / 2 && view0.getLeft() < v6) {
                            v6 = view0.getLeft();
                        }
                    }
                }
                Pair pair0 = new Pair(v5, v6);
                if(this.W && textView0 != null) {
                    this.t(textView0, pair0);
                }
                if(this.a0 && textView1 != null) {
                    this.t(textView1, pair0);
                }
            }
        }
        ImageView imageView0 = M.getLogoImageView(this);
        if(imageView0 != null) {
            Boolean boolean0 = this.c0;
            if(boolean0 != null) {
                imageView0.setAdjustViewBounds(boolean0.booleanValue());
            }
            ImageView.ScaleType imageView$ScaleType0 = this.b0;
            if(imageView$ScaleType0 != null) {
                imageView0.setScaleType(imageView$ScaleType0);
            }
        }
    }

    @Override  // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        q5.k.setElevation(this, f);
    }

    public void setLogoAdjustViewBounds(boolean z) {
        if(this.c0 == null || this.c0.booleanValue() != z) {
            this.c0 = Boolean.valueOf(z);
            this.requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType imageView$ScaleType0) {
        if(this.b0 != imageView$ScaleType0) {
            this.b0 = imageView$ScaleType0;
            this.requestLayout();
        }
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable0) {
        if(drawable0 != null && this.V != null) {
            drawable0 = c.wrap(drawable0.mutate());
            c.setTint(drawable0, ((int)this.V));
        }
        super.setNavigationIcon(drawable0);
    }

    public void setNavigationIconTint(int v) {
        this.V = v;
        Drawable drawable0 = this.getNavigationIcon();
        if(drawable0 != null) {
            this.setNavigationIcon(drawable0);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if(this.a0 != z) {
            this.a0 = z;
            this.requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if(this.W != z) {
            this.W = z;
            this.requestLayout();
        }
    }

    public final void t(TextView textView0, Pair pair0) {
        int v = this.getMeasuredWidth();
        int v1 = textView0.getMeasuredWidth();
        int v2 = v / 2 - v1 / 2;
        int v3 = v1 + v2;
        int v4 = Math.max(Math.max(((int)(((Integer)pair0.first))) - v2, 0), Math.max(v3 - ((int)(((Integer)pair0.second))), 0));
        if(v4 > 0) {
            v2 += v4;
            v3 -= v4;
            textView0.measure(View.MeasureSpec.makeMeasureSpec(v3 - v2, 0x40000000), textView0.getMeasuredHeightAndState());
        }
        textView0.layout(v2, textView0.getTop(), v3, textView0.getBottom());
    }
}

