package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.core.view.l0;
import androidx.core.widget.P;
import k.a;
import r.A;
import r.J;
import r.O1;
import r.P1;
import r.Q1;

public class AppCompatImageButton extends ImageButton implements l0, P {
    public final A b;
    public final J c;
    public boolean d;

    public AppCompatImageButton(Context context0) {
        this(context0, null);
    }

    public AppCompatImageButton(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.imageButtonStyle);
    }

    public AppCompatImageButton(Context context0, AttributeSet attributeSet0, int v) {
        super(P1.wrap(context0), attributeSet0, v);
        this.d = false;
        O1.checkAppCompatTheme(this, this.getContext());
        A a0 = new A(this);
        this.b = a0;
        a0.d(attributeSet0, v);
        J j0 = new J(this);
        this.c = j0;
        j0.loadFromAttributes(attributeSet0, v);
    }

    @Override  // android.widget.ImageView
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        A a0 = this.b;
        if(a0 != null) {
            a0.a();
        }
        J j0 = this.c;
        if(j0 != null) {
            j0.a();
        }
    }

    @Override  // androidx.core.view.l0
    public ColorStateList getSupportBackgroundTintList() {
        return this.b == null ? null : this.b.b();
    }

    @Override  // androidx.core.view.l0
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return this.b == null ? null : this.b.c();
    }

    @Override  // androidx.core.widget.P
    public ColorStateList getSupportImageTintList() {
        J j0 = this.c;
        if(j0 != null) {
            return j0.b == null ? null : j0.b.mTintList;
        }
        return null;
    }

    @Override  // androidx.core.widget.P
    public PorterDuff.Mode getSupportImageTintMode() {
        J j0 = this.c;
        if(j0 != null) {
            return j0.b == null ? null : j0.b.mTintMode;
        }
        return null;
    }

    // 去混淆评级： 低(20)
    @Override  // android.widget.ImageView
    public boolean hasOverlappingRendering() {
        return !(this.c.a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        super.setBackgroundDrawable(drawable0);
        A a0 = this.b;
        if(a0 != null) {
            a0.e();
        }
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
        super.setBackgroundResource(v);
        A a0 = this.b;
        if(a0 != null) {
            a0.f(v);
        }
    }

    @Override  // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap0) {
        super.setImageBitmap(bitmap0);
        J j0 = this.c;
        if(j0 != null) {
            j0.a();
        }
    }

    @Override  // android.widget.ImageView
    public void setImageDrawable(Drawable drawable0) {
        J j0 = this.c;
        if(j0 != null && drawable0 != null && !this.d) {
            j0.c = drawable0.getLevel();
        }
        super.setImageDrawable(drawable0);
        if(j0 != null) {
            j0.a();
            if(!this.d) {
                ImageView imageView0 = j0.a;
                if(imageView0.getDrawable() != null) {
                    imageView0.getDrawable().setLevel(j0.c);
                }
            }
        }
    }

    @Override  // android.widget.ImageView
    public void setImageLevel(int v) {
        super.setImageLevel(v);
        this.d = true;
    }

    @Override  // android.widget.ImageView
    public void setImageResource(int v) {
        this.c.setImageResource(v);
    }

    @Override  // android.widget.ImageView
    public void setImageURI(Uri uri0) {
        super.setImageURI(uri0);
        J j0 = this.c;
        if(j0 != null) {
            j0.a();
        }
    }

    @Override  // androidx.core.view.l0
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
        A a0 = this.b;
        if(a0 != null) {
            a0.h(colorStateList0);
        }
    }

    @Override  // androidx.core.view.l0
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        A a0 = this.b;
        if(a0 != null) {
            a0.i(porterDuff$Mode0);
        }
    }

    @Override  // androidx.core.widget.P
    public void setSupportImageTintList(ColorStateList colorStateList0) {
        J j0 = this.c;
        if(j0 != null) {
            if(j0.b == null) {
                j0.b = new Q1();
            }
            j0.b.mTintList = colorStateList0;
            j0.b.mHasTintList = true;
            j0.a();
        }
    }

    @Override  // androidx.core.widget.P
    public void setSupportImageTintMode(PorterDuff.Mode porterDuff$Mode0) {
        J j0 = this.c;
        if(j0 != null) {
            if(j0.b == null) {
                j0.b = new Q1();
            }
            j0.b.mTintMode = porterDuff$Mode0;
            j0.b.mHasTintMode = true;
            j0.a();
        }
    }
}

