package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.core.b;
import androidx.window.extensions.layout.DisplayFeature;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class k {
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final N translate$window_release(Activity activity0, WindowLayoutInfo windowLayoutInfo0) {
        r r0;
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(windowLayoutInfo0, "info");
        List list0 = windowLayoutInfo0.getDisplayFeatures();
        A.checkNotNullExpressionValue(list0, "info.displayFeatures");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            DisplayFeature displayFeature0 = (DisplayFeature)object0;
            if(displayFeature0 instanceof FoldingFeature) {
                A.checkNotNullExpressionValue(displayFeature0, "feature");
                r0 = k.INSTANCE.translate$window_release(activity0, ((FoldingFeature)displayFeature0));
            }
            else {
                r0 = null;
            }
            if(r0 != null) {
                arrayList0.add(r0);
            }
        }
        return new N(arrayList0);
    }

    public final r translate$window_release(Activity activity0, FoldingFeature foldingFeature0) {
        q q0;
        u u0;
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(foldingFeature0, "oemFeature");
        switch(foldingFeature0.getType()) {
            case 1: {
                u0 = u.Companion.getFOLD();
                break;
            }
            case 2: {
                u0 = u.Companion.getHINGE();
                break;
            }
            default: {
                return null;
            }
        }
        switch(foldingFeature0.getState()) {
            case 1: {
                q0 = q.FLAT;
                break;
            }
            case 2: {
                q0 = q.HALF_OPENED;
                break;
            }
            default: {
                return null;
            }
        }
        Rect rect0 = foldingFeature0.getBounds();
        A.checkNotNullExpressionValue(rect0, "oemFeature.bounds");
        b b0 = new b(rect0);
        Rect rect1 = Q.INSTANCE.computeCurrentWindowMetrics(activity0).getBounds();
        if(!b0.isZero() && (b0.getWidth() == rect1.width() || b0.getHeight() == rect1.height()) && (b0.getWidth() >= rect1.width() || b0.getHeight() >= rect1.height()) && (b0.getWidth() != rect1.width() || b0.getHeight() != rect1.height())) {
            Rect rect2 = foldingFeature0.getBounds();
            A.checkNotNullExpressionValue(rect2, "oemFeature.bounds");
            return new v(new b(rect2), u0, q0);
        }
        return null;
    }
}

