package coil.compose;

import O.r;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.f;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.platform.M0;
import coil.i;
import coil.request.ImageRequest.Builder;
import coil.size.a;
import coil.size.d;
import coil.size.j;

public abstract class l {
    public static final k a;

    static {
        l.a = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static void a(String s) {
        throw new IllegalArgumentException("Unsupported type: " + s + ". " + ("If you wish to display this " + s + ", use androidx.compose.foundation.Image."));
    }

    public static final k access$getFakeTransitionTarget$p() {
        return l.a;
    }

    public static final j access$toSizeOrNull-uvyYCjk(long v) {
        if(v == r.Companion.getUnspecified-NH-jbRc()) {
            return j.ORIGINAL;
        }
        if(((double)r.getWidth-impl(v)) >= 0.5 && ((double)r.getHeight-impl(v)) >= 0.5) {
            float f = r.getWidth-impl(v);
            d d0 = Float.isInfinite(f) || Float.isNaN(f) ? d.INSTANCE : a.Dimension(W7.d.roundToInt(r.getWidth-impl(v)));
            float f1 = r.getHeight-impl(v);
            return Float.isInfinite(f1) || Float.isNaN(f1) ? new j(d0, d.INSTANCE) : new j(d0, a.Dimension(W7.d.roundToInt(r.getHeight-impl(v))));
        }
        return null;
    }

    public static final AsyncImagePainter rememberAsyncImagePainter-3HmZ8SU(Object object0, i i0, Painter painter0, Painter painter1, Painter painter2, U7.l l0, U7.l l1, U7.l l2, B b0, int v, o o0, int v1, int v2) {
        ((s)o0).startReplaceableGroup(0x7F996210);
        if((v2 & 4) != 0) {
            painter0 = null;
        }
        if((v2 & 8) != 0) {
            painter1 = null;
        }
        if((v2 & 16) != 0) {
            painter2 = painter1;
        }
        if((v2 & 0x20) != 0) {
            l0 = null;
        }
        if((v2 & 0x40) != 0) {
            l1 = null;
        }
        if((v2 & 0x80) != 0) {
            l2 = null;
        }
        if((v2 & 0x100) != 0) {
            b0 = B.Companion.getFit();
        }
        if((v2 & 0x200) != 0) {
            v = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
        }
        AsyncImagePainter asyncImagePainter0 = l.rememberAsyncImagePainter-5jETZwI(object0, i0, UtilsKt.transformOf(painter0, painter1, painter2), UtilsKt.onStateOf(l0, l1, l2), b0, v, ((s)o0), 0xE000 & v1 >> 12 | 72 | v1 >> 12 & 0x70000, 0);
        ((s)o0).endReplaceableGroup();
        return asyncImagePainter0;
    }

    public static final AsyncImagePainter rememberAsyncImagePainter-5jETZwI(Object object0, i i0, U7.l l0, U7.l l1, B b0, int v, o o0, int v1, int v2) {
        ((s)o0).startReplaceableGroup(-2020614074);
        if((v2 & 4) != 0) {
            l0 = AsyncImagePainter.Companion.getDefaultTransform();
        }
        if((v2 & 8) != 0) {
            l1 = null;
        }
        if((v2 & 16) != 0) {
            b0 = B.Companion.getFit();
        }
        if((v2 & 0x20) != 0) {
            v = DrawScope.Companion.getDefaultFilterQuality-f-v9h1I();
        }
        coil.request.l l2 = UtilsKt.requestOf(object0, ((s)o0), 8);
        Object object1 = l2.getData();
        if(object1 instanceof ImageRequest.Builder) {
            throw new IllegalArgumentException("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
        }
        if(!(object1 instanceof A0)) {
            if(!(object1 instanceof f)) {
                if(!(object1 instanceof Painter)) {
                    if(l2.getTarget() != null) {
                        throw new IllegalArgumentException("request.target must be null.");
                    }
                    ((s)o0).startReplaceableGroup(0xE2A708A4);
                    Object object2 = ((s)o0).rememberedValue();
                    if(object2 == o.Companion.getEmpty()) {
                        object2 = new AsyncImagePainter(l2, i0);
                        ((s)o0).updateRememberedValue(object2);
                    }
                    ((s)o0).endReplaceableGroup();
                    ((AsyncImagePainter)object2).setTransform$coil_compose_base_release(l0);
                    ((AsyncImagePainter)object2).setOnState$coil_compose_base_release(l1);
                    ((AsyncImagePainter)object2).setContentScale$coil_compose_base_release(b0);
                    ((AsyncImagePainter)object2).setFilterQuality-vDHp3xo$coil_compose_base_release(v);
                    ((AsyncImagePainter)object2).setPreview$coil_compose_base_release(((Boolean)((s)o0).consume(M0.getLocalInspectionMode())).booleanValue());
                    ((AsyncImagePainter)object2).setImageLoader$coil_compose_base_release(i0);
                    ((AsyncImagePainter)object2).setRequest$coil_compose_base_release(l2);
                    ((AsyncImagePainter)object2).onRemembered();
                    ((s)o0).endReplaceableGroup();
                    return (AsyncImagePainter)object2;
                }
                l.a("Painter");
                throw null;
            }
            l.a("ImageVector");
            throw null;
        }
        l.a("ImageBitmap");
        throw null;
    }
}

