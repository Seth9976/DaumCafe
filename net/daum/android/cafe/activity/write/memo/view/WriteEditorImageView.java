package net.daum.android.cafe.activity.write.memo.view;

import Bb.o;
import Bb.p;
import Bb.q;
import Cb.h;
import Qb.m;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout.LayoutParams;
import androidx.appcompat.widget.AppCompatImageView;
import net.daum.android.cafe.model.write.AttachableImage.AttachImageInfo;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.util.Z;
import net.daum.android.cafe.util.l;
import net.daum.android.cafe.util.z0;

public class WriteEditorImageView extends AppCompatImageView {
    public String b;
    public boolean c;
    public int d;
    public p e;
    public static final int f;

    public WriteEditorImageView(Context context0) {
        super(context0);
    }

    public WriteEditorImageView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    public WriteEditorImageView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    public void initImageInfo(AttachableImage attachableImage0) {
        this.b = Z.getDisplayableImageUri(attachableImage0.getWorkedPath());
        AttachImageInfo attachableImage$AttachImageInfo0 = attachableImage0.getAttachImageInfo();
        if(attachableImage$AttachImageInfo0 == null) {
            attachableImage$AttachImageInfo0 = AttachableImage.createInfo(this.b);
            attachableImage0.setAttachImageInfo(attachableImage$AttachImageInfo0);
        }
        if(attachableImage$AttachImageInfo0 != null) {
            this.setMinimumHeight(0);
            RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = (RelativeLayout.LayoutParams)this.getLayoutParams();
            if(relativeLayout$LayoutParams0 == null) {
                this.setLayoutParams(new RelativeLayout.LayoutParams(attachableImage0.getScaledWidth(), attachableImage0.getScaledHeight()));
                return;
            }
            relativeLayout$LayoutParams0.width = attachableImage0.getScaledWidth();
            relativeLayout$LayoutParams0.height = attachableImage0.getScaledHeight();
            this.setLayoutParams(relativeLayout$LayoutParams0);
            return;
        }
        this.c = true;
        int v = z0.getScreenWidth() - z0.getPx(15) * 2;
        if(v > 0) {
            this.setMaxWidth(v);
        }
        int v1 = z0.getScreenHeight() - z0.getPx(0x30) - z0.getPx(45.330002f);
        if(v1 > 0) {
            this.setMaxHeight(v1);
        }
    }

    @Override  // android.widget.ImageView
    public final void onDraw(Canvas canvas0) {
        if(this.getDrawable() instanceof BitmapDrawable) {
            Bitmap bitmap0 = ((BitmapDrawable)this.getDrawable()).getBitmap();
            if(bitmap0 == null || !bitmap0.isRecycled()) {
                super.onDraw(canvas0);
            }
        }
        else {
            super.onDraw(canvas0);
        }
    }

    public void setDefaultImgResId(int v) {
        this.d = v;
    }

    @Override  // androidx.appcompat.widget.AppCompatImageView
    public void setImageBitmap(Bitmap bitmap0) {
        if(l.isRecycledBitmap(bitmap0)) {
            return;
        }
        super.setImageBitmap(bitmap0);
    }

    public void setImageByVisibility() {
        if(this.b == null) {
            return;
        }
        if(this.c) {
            m.loadImage(this.getContext(), this.b, null, new o(this, 0), new o(this, 1));
            return;
        }
        m.loadImage(this.getContext(), this.b, null, new o(this, 2), new o(this, 3));
    }

    public void setImageUri(String s) {
        this.b = Z.getDisplayableImageUri(s);
    }

    public void setLayoutHeight(Drawable drawable0) {
        if(drawable0 == null) {
            return;
        }
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = (RelativeLayout.LayoutParams)this.getLayoutParams();
        if(relativeLayout$LayoutParams0 == null) {
            return;
        }
        if(relativeLayout$LayoutParams0.height == -2) {
            AttachImageInfo attachableImage$AttachImageInfo0 = AttachableImage.createInfo(drawable0.getIntrinsicWidth(), drawable0.getIntrinsicHeight());
            if(attachableImage$AttachImageInfo0 != null) {
                p p0 = this.e;
                if(p0 != null) {
                    ((h)p0).onImageInfoLoaded(attachableImage$AttachImageInfo0);
                }
            }
            int v = this.getWidth();
            relativeLayout$LayoutParams0.height = drawable0.getIntrinsicHeight() * v / drawable0.getIntrinsicWidth();
            this.setLayoutParams(relativeLayout$LayoutParams0);
        }
    }

    public void setOnImageInfoCallback(p p0) {
        this.e = p0;
    }

    public void setOnImageLoadFailCallback(q q0) {
    }
}

