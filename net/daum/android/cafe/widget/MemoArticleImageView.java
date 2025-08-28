package net.daum.android.cafe.widget;

import Ea.d;
import Qb.m;
import Qb.z;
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
import net.daum.android.cafe.model.Addfiles;
import net.daum.android.cafe.util.z0;

public class MemoArticleImageView extends AppCompatImageView {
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

    public MemoArticleImageView(Context context0) {
        this(context0, null);
    }

    public MemoArticleImageView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public MemoArticleImageView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.i = true;
        this.m = false;
        this.b = this.getResources().getDrawable(S0.img_logo);
        this.c = this.getResources().getDrawable(S0.ico_56_gif);
        this.d = this.getResources().getDrawable(S0.ico_88_play);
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
        int v2 = this.getResources().getColor(Q0.bg_only_black);
        this.h.setColor(v2);
        Paint paint2 = new Paint();
        this.f = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.f.setColor(0xFF000000);
        this.f.setAlpha(25);
        float f = (float)z0.dp2px(1);
        this.f.setStrokeWidth(f);
        Paint paint3 = new Paint();
        this.g = paint3;
        paint3.setStyle(paint$Style0);
        this.g.setColor(0xFF000000);
        this.g.setAlpha(76);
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
        }
        else {
            canvas0.drawRect(this.j, this.f);
            if(this.l) {
                this.c.draw(canvas0);
            }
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
            this.c.setBounds(v9, v10 - v11 - v8, v8 + v9, v10 - v11);
            int v12 = z0.dp2px(44);
            int v13 = (int)(((float)(this.j.width() - v12)) * 0.5f);
            int v14 = (int)(((float)(this.j.height() - v12)) * 0.5f);
            this.d.setBounds(v13, v14, v13 + v12, v12 + v14);
            this.i = false;
        }
    }

    public void update(Addfiles addfiles0, l l0) {
        if(addfiles0 == null) {
            return;
        }
        this.m = false;
        this.k = addfiles0.isHasMovie();
        this.l = addfiles0.isHasImage() && ((Addfile)addfiles0.getAddfile().get(0)).isGifImage();
        String s = c.convertImageSize(((Addfile)addfiles0.getAddfile().get(0)).getDownurl(), l0);
        z z0 = new z();
        if(!this.k) {
            z0 = z0.centerCrop();
        }
        m.loadImage(this, s, z0, new d(this, 15));
    }
}

