package net.daum.android.cafe.activity.photo.view;

import Ea.d;
import Qb.m;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.model.DevicePhoto;
import net.daum.android.cafe.model.photo.ImageEditInfo;

public class CroppableView extends RelativeLayout {
    public ImageView b;
    public CropView c;
    public DevicePhoto d;
    public final float[] e;
    public final Matrix f;
    public int g;
    public int h;
    public Bitmap i;
    public float j;
    public static final int k;

    public CroppableView(Context context0) {
        super(context0);
        this.e = new float[9];
        this.f = new Matrix();
        this.j = 0.0f;
        this.a();
    }

    public CroppableView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.e = new float[9];
        this.f = new Matrix();
        this.j = 0.0f;
        this.a();
    }

    public final void a() {
        LayoutInflater.from(this.getContext()).inflate(V0.view_croppable, this, true);
        this.b = (ImageView)this.findViewById(T0.view_croppable_image);
        this.c = (CropView)this.findViewById(T0.view_croppable_cropview);
    }

    public ImageEditInfo getImageEditInfo() {
        return this.c.getImageEditInfo();
    }

    public void loadView(DevicePhoto devicePhoto0, float f) {
        if(devicePhoto0 == null) {
            return;
        }
        this.d = devicePhoto0;
        this.j = f;
        m.loadBitmap(this.getContext(), "file://" + this.d.getCurrentPath(), null, new d(this, 0));
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        if(this.c.isActive()) {
            this.showCropView();
        }
    }

    public void setLoadedData(Bitmap bitmap0) {
        this.i = bitmap0;
    }

    public boolean showCropView() {
        Drawable drawable0 = this.b.getDrawable();
        if(drawable0 != null) {
            int v = drawable0.getIntrinsicWidth();
            int v1 = drawable0.getIntrinsicHeight();
            this.f.getValues(this.e);
            float f = Math.abs(((float)v) * this.e[0]);
            float f1 = Math.abs(((float)v1) * this.e[4]);
            RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = (RelativeLayout.LayoutParams)this.b.getLayoutParams();
            RectF rectF0 = new RectF((((float)this.g) - f) / 2.0f + ((float)relativeLayout$LayoutParams0.leftMargin), (((float)this.h) - f1) / 2.0f + ((float)relativeLayout$LayoutParams0.topMargin), (((float)this.g) + f) / 2.0f + ((float)relativeLayout$LayoutParams0.rightMargin), (((float)this.h) + f1) / 2.0f + ((float)relativeLayout$LayoutParams0.bottomMargin));
            Bitmap bitmap0 = this.i;
            ImageEditInfo imageEditInfo0 = bitmap0 == null ? new ImageEditInfo(this.d, v, v1, rectF0, this.j) : new ImageEditInfo(this.d, bitmap0, rectF0, this.j);
            this.c.showCropView(imageEditInfo0);
            return true;
        }
        return false;
    }
}

