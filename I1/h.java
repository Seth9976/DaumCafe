package I1;

import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;

public final class h extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public h(Drawable.ConstantState drawable$ConstantState0) {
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
        Drawable drawable0 = new i(null);
        Drawable drawable1 = this.a.newDrawable();
        drawable0.b = drawable1;
        drawable1.setCallback(drawable0.g);
        return drawable0;
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources0) {
        Drawable drawable0 = new i(null);
        Drawable drawable1 = this.a.newDrawable(resources0);
        drawable0.b = drawable1;
        drawable1.setCallback(drawable0.g);
        return drawable0;
    }

    @Override  // android.graphics.drawable.Drawable$ConstantState
    public Drawable newDrawable(Resources resources0, Resources.Theme resources$Theme0) {
        Drawable drawable0 = new i(null);
        Drawable drawable1 = this.a.newDrawable(resources0, resources$Theme0);
        drawable0.b = drawable1;
        drawable1.setCallback(drawable0.g);
        return drawable0;
    }
}

