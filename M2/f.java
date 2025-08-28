package M2;

import O2.e;
import W2.r;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.T;
import com.bumptech.glide.load.engine.X;

public abstract class f implements T, X {
    public final Drawable b;

    public f(Drawable drawable0) {
        super();
        this.b = (Drawable)r.checkNotNull(drawable0);
    }

    public final Drawable get() {
        Drawable.ConstantState drawable$ConstantState0 = this.b.getConstantState();
        return drawable$ConstantState0 == null ? this.b : drawable$ConstantState0.newDrawable();
    }

    @Override  // com.bumptech.glide.load.engine.X
    public Object get() {
        return this.get();
    }

    @Override  // com.bumptech.glide.load.engine.X
    public abstract Class getResourceClass();

    @Override  // com.bumptech.glide.load.engine.X
    public abstract int getSize();

    @Override  // com.bumptech.glide.load.engine.T
    public void initialize() {
        Drawable drawable0 = this.b;
        if(drawable0 instanceof BitmapDrawable) {
            ((BitmapDrawable)drawable0).getBitmap().prepareToDraw();
            return;
        }
        if(drawable0 instanceof e) {
            ((e)drawable0).getFirstFrame().prepareToDraw();
        }
    }

    @Override  // com.bumptech.glide.load.engine.X
    public abstract void recycle();
}

