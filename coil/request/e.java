package coil.request;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.A;

public final class e extends m {
    public final Drawable a;
    public final l b;
    public final Throwable c;

    public e(Drawable drawable0, l l0, Throwable throwable0) {
        super(null);
        this.a = drawable0;
        this.b = l0;
        this.c = throwable0;
    }

    public final e copy(Drawable drawable0, l l0, Throwable throwable0) {
        return new e(drawable0, l0, throwable0);
    }

    public static e copy$default(e e0, Drawable drawable0, l l0, Throwable throwable0, int v, Object object0) {
        if((v & 1) != 0) {
            drawable0 = e0.getDrawable();
        }
        if((v & 2) != 0) {
            l0 = e0.getRequest();
        }
        if((v & 4) != 0) {
            throwable0 = e0.c;
        }
        return e0.copy(drawable0, l0, throwable0);
    }

    // 去混淆评级： 中等(50)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof e && A.areEqual(this.getDrawable(), ((e)object0).getDrawable()) && A.areEqual(this.getRequest(), ((e)object0).getRequest()) && A.areEqual(this.c, ((e)object0).c);
    }

    @Override  // coil.request.m
    public Drawable getDrawable() {
        return this.a;
    }

    @Override  // coil.request.m
    public l getRequest() {
        return this.b;
    }

    public final Throwable getThrowable() {
        return this.c;
    }

    @Override
    public int hashCode() {
        Drawable drawable0 = this.getDrawable();
        return drawable0 == null ? this.c.hashCode() + this.getRequest().hashCode() * 0x1F : this.c.hashCode() + (this.getRequest().hashCode() + drawable0.hashCode() * 0x1F) * 0x1F;
    }
}

