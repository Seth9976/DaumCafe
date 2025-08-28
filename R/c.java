package r;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.NotFoundException;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.view.G0;
import androidx.core.widget.e;
import androidx.core.widget.h;
import k.j;
import m.a;
import y0.c;

public final class C {
    public ColorStateList a;
    public PorterDuff.Mode b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final TextView f;

    public C(TextView textView0) {
        this.a = null;
        this.b = null;
        this.c = false;
        this.d = false;
        this.f = textView0;
        super();
    }

    public void a() {
        CompoundButton compoundButton0 = (CompoundButton)this.f;
        Drawable drawable0 = h.getButtonDrawable(compoundButton0);
        if(drawable0 != null && (this.c || this.d)) {
            Drawable drawable1 = drawable0.mutate();
            if(this.c) {
                c.setTintList(drawable1, this.a);
            }
            if(this.d) {
                c.setTintMode(drawable1, this.b);
            }
            if(drawable1.isStateful()) {
                drawable1.setState(compoundButton0.getDrawableState());
            }
            compoundButton0.setButtonDrawable(drawable1);
        }
    }

    public void b() {
        B b0 = (B)this.f;
        Drawable drawable0 = e.getCheckMarkDrawable(b0);
        if(drawable0 != null && (this.c || this.d)) {
            Drawable drawable1 = drawable0.mutate();
            if(this.c) {
                c.setTintList(drawable1, this.a);
            }
            if(this.d) {
                c.setTintMode(drawable1, this.b);
            }
            if(drawable1.isStateful()) {
                drawable1.setState(b0.getDrawableState());
            }
            b0.setCheckMarkDrawable(drawable1);
        }
    }

    public void c(AttributeSet attributeSet0, int v) {
        CompoundButton compoundButton0 = (CompoundButton)this.f;
        T1 t10 = T1.obtainStyledAttributes(compoundButton0.getContext(), attributeSet0, j.CompoundButton, v, 0);
        Context context0 = ((CompoundButton)this.f).getContext();
        G0.saveAttributeDataForStyleable(((CompoundButton)this.f), context0, j.CompoundButton, attributeSet0, t10.getWrappedTypeArray(), v, 0);
        try {
            if(t10.hasValue(j.CompoundButton_buttonCompat)) {
                int v1 = t10.getResourceId(j.CompoundButton_buttonCompat, 0);
                if(v1 != 0) {
                    try {
                        compoundButton0.setButtonDrawable(a.getDrawable(compoundButton0.getContext(), v1));
                        goto label_13;
                    }
                    catch(Resources.NotFoundException unused_ex) {
                    }
                }
                goto label_9;
            }
            else {
            label_9:
                if(t10.hasValue(j.CompoundButton_android_button)) {
                    int v2 = t10.getResourceId(j.CompoundButton_android_button, 0);
                    if(v2 != 0) {
                        compoundButton0.setButtonDrawable(a.getDrawable(compoundButton0.getContext(), v2));
                    }
                }
            }
        label_13:
            if(t10.hasValue(j.CompoundButton_buttonTint)) {
                h.setButtonTintList(compoundButton0, t10.getColorStateList(j.CompoundButton_buttonTint));
            }
            if(t10.hasValue(j.CompoundButton_buttonTintMode)) {
                h.setButtonTintMode(compoundButton0, A0.parseTintMode(t10.getInt(j.CompoundButton_buttonTintMode, -1), null));
            }
        }
        catch(Throwable throwable0) {
            t10.recycle();
            throw throwable0;
        }
        t10.recycle();
    }
}

