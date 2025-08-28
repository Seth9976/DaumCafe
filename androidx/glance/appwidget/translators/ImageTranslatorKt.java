package androidx.glance.appwidget.translators;

import U7.p;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.os.Build.VERSION;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.compose.ui.graphics.e0;
import androidx.core.widget.C;
import androidx.glance.A;
import androidx.glance.B;
import androidx.glance.D;
import androidx.glance.ImageKt;
import androidx.glance.a;
import androidx.glance.appwidget.ApplyModifiersKt;
import androidx.glance.appwidget.G0;
import androidx.glance.appwidget.J0;
import androidx.glance.appwidget.L0;
import androidx.glance.appwidget.LayoutSelectionKt;
import androidx.glance.appwidget.LayoutType;
import androidx.glance.appwidget.a0;
import androidx.glance.g;
import androidx.glance.l;
import androidx.glance.layout.i;
import androidx.glance.layout.j;
import androidx.glance.layout.o;
import androidx.glance.layout.w;
import androidx.glance.q;
import androidx.glance.x;
import c1.f;
import f1.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class ImageTranslatorKt {
    public static final void setImageViewColorFilter-0YGnOg8(RemoteViews remoteViews0, int v, long v1, long v2) {
        C.setImageViewColorFilter(remoteViews0, v, e0.toArgb-8_81llA(v1), e0.toArgb-8_81llA(v2));
    }

    public static final void translateEmittableImage(RemoteViews remoteViews0, J0 j00, q q0) {
        boolean z1;
        LayoutType layoutType0;
        boolean z = ImageKt.isDecorative(q0);
        int v = q0.getContentScale-Ae3V0ko();
        i i0 = j.Companion;
        if(!j.equals-impl0(v, i0.getCrop-Ae3V0ko())) {
            if(!j.equals-impl0(v, i0.getFit-Ae3V0ko())) {
                if(!j.equals-impl0(v, i0.getFillBounds-Ae3V0ko())) {
                    Log.w("GlanceAppWidget", "Unsupported ContentScale user: " + j.toString-impl(q0.getContentScale-Ae3V0ko()));
                    layoutType0 = LayoutType.ImageFit;
                }
                else if(z) {
                    layoutType0 = LayoutType.ImageFillBoundsDecorative;
                }
                else {
                    layoutType0 = LayoutType.ImageFillBounds;
                }
            }
            else if(z) {
                layoutType0 = LayoutType.ImageFitDecorative;
            }
            else {
                layoutType0 = LayoutType.ImageFit;
            }
        }
        else if(z) {
            layoutType0 = LayoutType.ImageCropDecorative;
        }
        else {
            layoutType0 = LayoutType.ImageCrop;
        }
        a0 a00 = LayoutSelectionKt.insertView(remoteViews0, j00, layoutType0, q0.getModifier());
        B b0 = q0.getProvider();
        if(b0 instanceof a) {
            remoteViews0.setImageViewResource(a00.getMainViewId(), ((a)b0).getResId());
        }
        else {
            if(b0 instanceof g) {
                remoteViews0.setImageViewBitmap(a00.getMainViewId(), ((g)b0).getBitmap());
                goto label_37;
            }
            if(b0 instanceof L0) {
                remoteViews0.setImageViewUri(a00.getMainViewId(), ((L0)b0).getUri());
            }
            else if(b0 instanceof A) {
                Icon icon0 = ((A)b0).getIcon();
                f.INSTANCE.setImageViewIcon(remoteViews0, a00.getMainViewId(), icon0);
            }
            else {
                throw new IllegalArgumentException("An unsupported ImageProvider type was used.");
            }
        }
    label_37:
        l l0 = q0.getColorFilterParams();
        if(l0 != null) {
            if(l0 instanceof D) {
                f1.a a0 = ((D)l0).getColorProvider();
                if(Build.VERSION.SDK_INT >= 0x1F) {
                    c1.g.INSTANCE.applyTintColorFilter(j00, remoteViews0, a0, a00.getMainViewId());
                }
                else {
                    C.setImageViewColorFilter(remoteViews0, a00.getMainViewId(), e0.toArgb-8_81llA(a0.getColor-vNxB06k(j00.getContext())));
                }
            }
            else {
                if(!(l0 instanceof G0)) {
                    throw new IllegalArgumentException("An unsupported ColorFilter was used.");
                }
                if(Build.VERSION.SDK_INT <= 30) {
                    int v1 = e0.toArgb-8_81llA(((G0)l0).getColorProvider().getColor-vNxB06k(j00.getContext()));
                    C.setImageViewColorFilter(remoteViews0, a00.getMainViewId(), v1);
                    C.setImageViewImageAlpha(remoteViews0, a00.getMainViewId(), Color.alpha(v1));
                }
                else {
                    Log.e("GlanceAppWidget", "There is no use case yet to support this colorFilter in S+ versions.", new Throwable());
                }
            }
        }
        ApplyModifiersKt.applyModifiers(j00, remoteViews0, q0.getModifier(), a00);
        if(j.equals-impl0(q0.getContentScale-Ae3V0ko(), i0.getFit-Ae3V0ko())) {
            f1.i i1 = null;
            w w0 = (w)q0.getModifier().foldIn(null, androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.1.INSTANCE);
            h h0 = h.INSTANCE;
            if(kotlin.jvm.internal.A.areEqual((w0 == null ? null : w0.getWidth()), h0)) {
                z1 = true;
            }
            else {
                o o0 = (o)q0.getModifier().foldIn(null, androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.2.INSTANCE);
                if(o0 != null) {
                    i1 = o0.getHeight();
                }
                z1 = kotlin.jvm.internal.A.areEqual(i1, h0);
            }
        }
        else {
            z1 = false;
        }
        C.setImageViewAdjustViewBounds(remoteViews0, a00.getMainViewId(), z1);

        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001A\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "acc", "Landroidx/glance/x;", "cur", "invoke", "(Ljava/lang/Object;Landroidx/glance/x;)Ljava/lang/Object;", "androidx/glance/UtilsKt$findModifier$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.1 extends Lambda implements p {
            public static final androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.1 INSTANCE;

            static {
                androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.1.INSTANCE = new androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.1();
            }

            public androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.1() {
                super(2);
            }

            public final Object invoke(Object object0, x x0) {
                return x0 instanceof w ? x0 : object0;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((x)object1));
            }
        }


        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0007\u001A\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0001\u001A\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "acc", "Landroidx/glance/x;", "cur", "invoke", "(Ljava/lang/Object;Landroidx/glance/x;)Ljava/lang/Object;", "androidx/glance/UtilsKt$findModifier$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public final class androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.2 extends Lambda implements p {
            public static final androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.2 INSTANCE;

            static {
                androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.2.INSTANCE = new androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.2();
            }

            public androidx.glance.appwidget.translators.ImageTranslatorKt.translateEmittableImage..inlined.findModifier.2() {
                super(2);
            }

            public final Object invoke(Object object0, x x0) {
                return x0 instanceof o ? x0 : object0;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((x)object1));
            }
        }

    }
}

