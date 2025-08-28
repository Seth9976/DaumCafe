package net.daum.android.cafe.activity.photo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import net.daum.android.cafe.model.DevicePhoto;

public final class b {
    public final Intent a;
    public final Context b;

    public b(Context context0) {
        super();
        this.b = context0;
        this.a = new Intent(context0, CropPhotoActivity.class);
    }

    public b devicePhoto(DevicePhoto devicePhoto0) {
        this.a.putExtra("DEVICE_PHOTO", devicePhoto0);
        return this;
    }

    public b flags(int v) {
        this.a.setFlags(v);
        return this;
    }

    public Intent get() {
        return this.a;
    }

    public b ratio(float f) {
        this.a.putExtra("RATIO", f);
        return this;
    }

    public void start() {
        this.b.startActivity(this.a);
    }

    public void startForResult(int v) {
        Context context0 = this.b;
        Intent intent0 = this.a;
        if(context0 instanceof Activity) {
            ((Activity)context0).startActivityForResult(intent0, v);
            return;
        }
        context0.startActivity(intent0);
    }
}

