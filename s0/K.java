package s0;

import android.app.SharedElementCallback.OnSharedElementsReadyListener;
import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Parcelable;
import android.view.View;
import java.util.List;
import java.util.Map;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d;

public final class k extends SharedElementCallback {
    public final z1 a;

    public k(z1 z10) {
        super();
        this.a = z10;
    }

    @Override  // android.app.SharedElementCallback
    public Parcelable onCaptureSharedElementSnapshot(View view0, Matrix matrix0, RectF rectF0) {
        return this.a.onCaptureSharedElementSnapshot(view0, matrix0, rectF0);
    }

    @Override  // android.app.SharedElementCallback
    public View onCreateSnapshotView(Context context0, Parcelable parcelable0) {
        return this.a.onCreateSnapshotView(context0, parcelable0);
    }

    @Override  // android.app.SharedElementCallback
    public void onMapSharedElements(List list0, Map map0) {
        this.a.onMapSharedElements(list0, map0);
    }

    @Override  // android.app.SharedElementCallback
    public void onRejectSharedElements(List list0) {
        this.a.onRejectSharedElements(list0);
    }

    @Override  // android.app.SharedElementCallback
    public void onSharedElementEnd(List list0, List list1, List list2) {
        this.a.onSharedElementEnd(list0, list1, list2);
    }

    @Override  // android.app.SharedElementCallback
    public void onSharedElementStart(List list0, List list1, List list2) {
        this.a.onSharedElementStart(list0, list1, list2);
    }

    @Override  // android.app.SharedElementCallback
    public void onSharedElementsArrived(List list0, List list1, SharedElementCallback.OnSharedElementsReadyListener sharedElementCallback$OnSharedElementsReadyListener0) {
        d d0 = new d(sharedElementCallback$OnSharedElementsReadyListener0, 7);
        this.a.onSharedElementsArrived(list0, list1, d0);
    }
}

