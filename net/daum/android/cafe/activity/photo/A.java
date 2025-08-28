package net.daum.android.cafe.activity.photo;

import A7.g;
import android.content.Intent;
import android.graphics.Bitmap;
import java.util.ArrayList;
import net.daum.android.cafe.util.l;

public final class a implements g {
    public final int b;
    public final CropPhotoActivity c;

    public a(CropPhotoActivity cropPhotoActivity0, int v) {
        this.b = v;
        this.c = cropPhotoActivity0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(this.b != 0) {
            Throwable throwable0 = (Throwable)object0;
            this.c.u.dismiss();
            return;
        }
        CropPhotoActivity cropPhotoActivity0 = this.c;
        cropPhotoActivity0.u.dismiss();
        if(l.hasValidBitmap(((Bitmap)object0))) {
            ((Bitmap)object0).recycle();
        }
        Intent intent0 = new Intent();
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(cropPhotoActivity0.r.getCurrentPath());
        intent0.putStringArrayListExtra("RESULT", arrayList0);
        cropPhotoActivity0.setResult(-1, intent0);
        cropPhotoActivity0.finish();
    }
}

