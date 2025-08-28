package me.saket.telephoto.zoomable.coil;

import O.r;
import android.content.Context;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil.i;
import coil.request.ImageRequest.Builder;
import coil.request.l;
import coil.size.d;
import coil.size.j;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import me.saket.telephoto.zoomable.u;
import me.saket.telephoto.zoomable.w;

public final class a implements w {
    public final Object a;
    public final i b;

    public a(Object object0, i i0) {
        A.checkNotNullParameter(i0, "imageLoader");
        super();
        this.a = object0;
        this.b = i0;
    }

    public static final j access$toCoilSize-uvyYCjk(a a0, long v) {
        a0.getClass();
        float f = r.getWidth-impl(v);
        d d0 = Float.isInfinite(f) || Float.isNaN(f) ? d.INSTANCE : coil.size.a.Dimension(W7.d.roundToInt(r.getWidth-impl(v)));
        float f1 = r.getHeight-impl(v);
        return Float.isInfinite(f1) || Float.isNaN(f1) ? new j(d0, d.INSTANCE) : new j(d0, coil.size.a.Dimension(W7.d.roundToInt(r.getHeight-impl(v))));
    }

    @Override  // me.saket.telephoto.zoomable.w
    public u resolve(h h0, o o0, int v) {
        A.checkNotNullParameter(h0, "canvasSize");
        ((s)o0).startReplaceableGroup(-1481980455);
        Context context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext());
        ((s)o0).startReplaceableGroup(0x44FAF204);
        boolean z = ((s)o0).changed(this);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            Object object1 = this.a;
            l l0 = object1 instanceof l ? ((l)object1) : null;
            if(l0 == null) {
                l0 = new ImageRequest.Builder(context0).data(this.a).build();
            }
            object0 = new Resolver(l0, this.b, new CoilImageSource.resolve.resolver.1.1(this, h0));
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceableGroup();
        u u0 = ((Resolver)object0).getResolved$coil_release();
        ((s)o0).endReplaceableGroup();
        return u0;
    }
}

