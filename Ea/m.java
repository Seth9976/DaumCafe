package ea;

import android.graphics.PointF;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener;
import net.daum.android.cafe.activity.image.adapter.viewholder.PinchPhotoView;

public final class m implements OnStateChangedListener {
    public final PinchPhotoView a;

    public m(PinchPhotoView pinchPhotoView0) {
        super();
        this.a = pinchPhotoView0;
    }

    @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
    public void onCenterChanged(PointF pointF0, int v) {
    }

    @Override  // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView$OnStateChangedListener
    public void onScaleChanged(float f, int v) {
        PinchPhotoView pinchPhotoView0 = this.a;
        if(v == 4) {
            PinchPhotoView.access$onDoubleTapEvent(pinchPhotoView0, f);
        }
        PinchPhotoView.access$setScaleCache$p(pinchPhotoView0, f);
        PinchPhotoView.access$handleEventByState(pinchPhotoView0);
    }
}

