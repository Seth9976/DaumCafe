package net.daum.android.cafe.activity.photo;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.DevicePhoto;

public final class r implements n {
    public final w a;

    public r(w w0) {
        super();
        this.a = w0;
    }

    @Override  // net.daum.android.cafe.activity.photo.n
    public void onCropImage(DevicePhoto devicePhoto0, float f) {
        A.checkNotNullParameter(devicePhoto0, "devicePhoto");
        w.access$getCropImageLauncher$p(this.a).launch(CropPhotoActivity.intent(w.access$getActivity$p(this.a)).devicePhoto(devicePhoto0).ratio(f).get());
    }
}

