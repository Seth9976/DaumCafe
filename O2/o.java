package o2;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.j;
import x2.a;

public final class o extends a {
    public Path h;
    public final a i;

    public o(j j0, a a0) {
        super(j0, ((PointF)a0.startValue), ((PointF)a0.endValue), a0.interpolator, a0.xInterpolator, a0.yInterpolator, a0.startFrame, a0.endFrame);
        this.i = a0;
        this.createPath();
    }

    public void createPath() {
        boolean z = this.endValue != null && (this.startValue != null && ((PointF)this.startValue).equals(((PointF)this.endValue).x, ((PointF)this.endValue).y));
        Object object0 = this.startValue;
        if(object0 != null) {
            Object object1 = this.endValue;
            if(object1 != null && !z) {
                this.h = w2.j.createPath(((PointF)object0), ((PointF)object1), this.i.pathCp1, this.i.pathCp2);
            }
        }
    }
}

