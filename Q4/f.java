package Q4;

import B0.a;
import android.graphics.Rect;
import android.view.View;
import androidx.core.view.G0;
import com.google.android.material.appbar.AppBarLayout;

public final class f extends e {
    public final Rect a;
    public final Rect b;

    public f() {
        super();
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override  // Q4.e
    public void onOffsetChanged(AppBarLayout appBarLayout0, View view0, float f) {
        Rect rect0 = this.a;
        view0.getDrawingRect(rect0);
        appBarLayout0.offsetDescendantRectToMyCoords(view0, rect0);
        rect0.offset(0, -appBarLayout0.getTopInset());
        float f1 = ((float)rect0.top) - Math.abs(f);
        if(f1 <= 0.0f) {
            float f2 = a.clamp(Math.abs(f1 / ((float)rect0.height())), 0.0f, 1.0f);
            float f3 = -f1 - ((float)rect0.height()) * 0.3f * (1.0f - (1.0f - f2) * (1.0f - f2));
            view0.setTranslationY(f3);
            view0.getDrawingRect(this.b);
            this.b.offset(0, ((int)(-f3)));
            G0.setClipBounds(view0, this.b);
            return;
        }
        G0.setClipBounds(view0, null);
        view0.setTranslationY(0.0f);
    }
}

