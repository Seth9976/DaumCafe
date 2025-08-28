package z;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.cardview.widget.CardView;

public final class a implements c {
    public Drawable a;
    public final CardView b;

    public a(CardView cardView0) {
        super();
        this.b = cardView0;
    }

    @Override  // z.c
    public Drawable getCardBackground() {
        return this.a;
    }

    @Override  // z.c
    public View getCardView() {
        return this.b;
    }

    @Override  // z.c
    public boolean getPreventCornerOverlap() {
        return this.b.getPreventCornerOverlap();
    }

    @Override  // z.c
    public boolean getUseCompatPadding() {
        return this.b.getUseCompatPadding();
    }

    @Override  // z.c
    public void setCardBackground(Drawable drawable0) {
        this.a = drawable0;
        this.b.setBackgroundDrawable(drawable0);
    }

    @Override  // z.c
    public void setMinWidthHeightInternal(int v, int v1) {
        CardView cardView0 = this.b;
        if(v > cardView0.d) {
            cardView0.super.setMinimumWidth(v);
        }
        if(v1 > cardView0.e) {
            cardView0.super.setMinimumHeight(v1);
        }
    }

    @Override  // z.c
    public void setShadowPadding(int v, int v1, int v2, int v3) {
        this.b.g.set(v, v1, v2, v3);
        this.b.super.setPadding(v + this.b.f.left, v1 + this.b.f.top, v2 + this.b.f.right, v3 + this.b.f.bottom);
    }
}

