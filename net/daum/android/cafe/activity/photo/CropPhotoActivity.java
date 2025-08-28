package net.daum.android.cafe.activity.photo;

import Ab.r;
import Ea.c;
import G7.j;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.model.DevicePhoto;
import v7.N;
import xd.u;

public class CropPhotoActivity extends a {
    public DevicePhoto r;
    public float s;
    public c t;
    public u u;
    public static final int v;

    public CropPhotoActivity() {
        super();
    }

    public void cropImage() {
        this.u.show();
        N.fromCallable(new r(this, 7)).subscribeOn(j.io()).observeOn(y7.c.mainThread()).subscribe(new net.daum.android.cafe.activity.photo.a(this, 0), new net.daum.android.cafe.activity.photo.a(this, 1));
    }

    public final void h() {
        this.t.afterSetContentView();
        this.t.initView(this.r, this.s);
    }

    public final void i() {
        Bundle bundle0 = this.getIntent().getExtras();
        if(bundle0 != null) {
            if(bundle0.containsKey("DEVICE_PHOTO")) {
                try {
                    this.r = (DevicePhoto)bundle0.get("DEVICE_PHOTO");
                }
                catch(ClassCastException classCastException0) {
                    Log.e("CropPhotoActivity", "Could not cast extra to expected type, the field is left to its default value", classCastException0);
                }
            }
            if(bundle0.containsKey("RATIO")) {
                try {
                    this.s = (float)(((Float)bundle0.get("RATIO")));
                }
                catch(ClassCastException classCastException1) {
                    Log.e("CropPhotoActivity", "Could not cast extra to expected type, the field is left to its default value", classCastException1);
                }
            }
        }
    }

    public static b intent(Context context0) {
        return new b(context0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        this.i();
        this.u = new u(this);
        this.t = c.getInstance(this);
        super.onCreate(bundle0);
        this.setContentView(V0.activity_crop_photo);
    }

    public CropPhotoActivity ratio(float f) {
        this.s = f;
        return this;
    }

    @Override  // l.w
    public void setContentView(int v) {
        super.setContentView(v);
        this.h();
    }

    @Override  // l.w
    public void setContentView(View view0) {
        super.setContentView(view0);
        this.h();
    }

    @Override  // l.w
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super.setContentView(view0, viewGroup$LayoutParams0);
        this.h();
    }

    @Override  // android.app.Activity
    public void setIntent(Intent intent0) {
        super.setIntent(intent0);
        this.i();
    }
}

