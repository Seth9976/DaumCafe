package I1;

import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

public final class v extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public v(Drawable.ConstantState drawable$ConstantState0) {
        super();
        this.a = drawable$ConstantState0;
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable() {
        Drawable drawable0 = new w();
        drawable0.b = (VectorDrawable)this.a.newDrawable();
        return drawable0;
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources0) {
        Drawable drawable0 = new w();
        drawable0.b = (VectorDrawable)this.a.newDrawable(resources0);
        return drawable0;
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources0, Resources.Theme resources$Theme0) {
        Drawable drawable0 = new w();
        drawable0.b = (VectorDrawable)this.a.newDrawable(resources0, resources$Theme0);
        return drawable0;
    }
}

