package r;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

public final class e extends Drawable {
    public final ActionBarContainer a;

    public e(ActionBarContainer actionBarContainer0) {
        super();
        this.a = actionBarContainer0;
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
        ActionBarContainer actionBarContainer0 = this.a;
        if(actionBarContainer0.i) {
            Drawable drawable0 = actionBarContainer0.h;
            if(drawable0 != null) {
                drawable0.draw(canvas0);
            }
        }
        else {
            Drawable drawable1 = actionBarContainer0.f;
            if(drawable1 != null) {
                drawable1.draw(canvas0);
            }
            Drawable drawable2 = actionBarContainer0.g;
            if(drawable2 != null && actionBarContainer0.j) {
                drawable2.draw(canvas0);
            }
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override  // android.graphics.drawable.Drawable
    public void getOutline(Outline outline0) {
        ActionBarContainer actionBarContainer0 = this.a;
        if(!actionBarContainer0.i) {
            Drawable drawable0 = actionBarContainer0.f;
            if(drawable0 != null) {
                d.getOutline(drawable0, outline0);
            }
        }
        else if(actionBarContainer0.h != null) {
            d.getOutline(actionBarContainer0.f, outline0);
        }
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }
}

