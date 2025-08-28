package net.daum.android.cafe.widget;

import Ea.d;
import Qb.m;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.l;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.util.z0;

public class PhotoGalleryImageView extends AppCompatImageView {
    public final Drawable b;
    public final Drawable c;
    public final Drawable d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public boolean i;
    public Rect j;
    public boolean k;
    public boolean l;
    public boolean m;

    public PhotoGalleryImageView(Context context0) {
        this(context0, null);
    }

    public PhotoGalleryImageView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public PhotoGalleryImageView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.i = true;
        this.m = false;
        this.b = this.getResources().getDrawable(S0.img_logo);
        this.c = this.getResources().getDrawable(S0.ico_56_gif);
        this.d = this.getResources().getDrawable(S0.ico_56_play_c);
        this.setForeground(this.getResources().getDrawable(S0.ripple_pressed_default));
        Paint paint0 = new Paint();
        this.e = paint0;
        Paint.Style paint$Style0 = Paint.Style.FILL;
        paint0.setStyle(paint$Style0);
        int v1 = this.getResources().getColor(Q0.skeleton);
        this.e.setColor(v1);
        Paint paint1 = new Paint();
        this.h = paint1;
        paint1.setStyle(paint$Style0);
        this.h.setColor(0xFF000000);
        Paint paint2 = new Paint();
        this.g = paint2;
        paint2.setStyle(paint$Style0);
        this.g.setColor(0xFF000000);
        this.g.setAlpha(76);
        Paint paint3 = new Paint();
        this.f = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        float f = (float)z0.dp2px(1.0f);
        this.f.setStrokeWidth(f);
        this.f.setColor(0xFF000000);
        this.f.setAlpha(25);
    }

    public void clear() {
        this.m = false;
        this.k = false;
        this.l = false;
        m.clearImage(this);
    }

    @Override  // android.widget.ImageView
    public final void onDraw(Canvas canvas0) {
        if(!this.m) {
            canvas0.drawRect(this.j, this.e);
            this.b.draw(canvas0);
        }
        else if(this.k) {
            canvas0.drawRect(this.j, this.h);
        }
        super.onDraw(canvas0);
        if(this.k) {
            canvas0.drawRect(this.j, this.g);
            this.d.draw(canvas0);
            return;
        }
        canvas0.drawRect(this.j, this.f);
        if(this.l) {
            this.c.draw(canvas0);
        }
    }

    @Override  // android.view.View
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        if(this.i) {
            this.j = new Rect(0, 0, v2 - v, v3 - v1);
            int v4 = z0.dp2px(61);
            int v5 = z0.dp2px(23);
            int v6 = (int)(((float)(this.j.width() - v4)) * 0.5f);
            int v7 = (int)(((float)(this.j.height() - v5)) * 0.5f);
            this.b.setBounds(v6, v7, v4 + v6, v5 + v7);
            int v8 = z0.dp2px(28);
            int v9 = z0.dp2px(12);
            int v10 = this.j.height();
            int v11 = z0.dp2px(6);
            int v12 = this.j.height();
            int v13 = z0.dp2px(8);
            int v14 = v9 + v8;
            this.c.setBounds(v9, v10 - v11 - v8, v14, v10 - v11);
            this.d.setBounds(v9, v12 - v13 - v8, v14, v12 - v13);
            this.i = false;
        }
    }

    @Override  // android.widget.ImageView
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v);
    }

    public void update(Addfile addfiles$Addfile0, l l0) {
        if(addfiles$Addfile0 == null) {
            return;
        }
        boolean z = false;
        this.m = false;
        String s = addfiles$Addfile0.getFiletype();
        this.k = "M".equals(s);
        if("I".equals(s) && addfiles$Addfile0.isGifImage()) {
            z = true;
        }
        this.l = z;
        m.loadImage(this, c.convertImageSize(addfiles$Addfile0.getDownurl(), l0), null, new d(this, 16));
    }
}

