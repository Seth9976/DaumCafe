package androidx.compose.foundation;

import B.e;
import U7.l;
import U7.p;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.SurfaceView;
import android.view.TextureView.SurfaceTextureListener;
import android.view.TextureView;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.I0;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.w;
import g0.A;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.V;

public abstract class AndroidExternalSurface_androidKt {
    public static final void AndroidEmbeddedExternalSurface-sv6N_fY(w w0, boolean z, long v, float[] arr_f, l l0, o o0, int v1, int v2) {
        w w1;
        float[] arr_f1;
        float[] arr_f2;
        int v7;
        w w2;
        int v5;
        long v4;
        boolean z1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xCF76AC2);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
            z1 = z;
        }
        else if((v1 & 0x30) == 0) {
            z1 = z;
            v3 |= (((s)o1).changed(z1) ? 0x20 : 16);
        }
        else {
            z1 = z;
        }
        if((v1 & 0x180) == 0) {
            if((v2 & 4) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x100 : 0x80;
            }
            else {
                v4 = v;
                v5 = 0x80;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance((arr_f == null ? null : I0.box-impl(arr_f))) ? 0x800 : 0x400);
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
        }
        else if((v1 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            int v6 = 1;
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 2) != 0) {
                    z1 = true;
                }
                if((v2 & 4) != 0) {
                    v3 &= -897;
                    v4 = A.Companion.getZero-YbymL2g();
                }
                v7 = v3;
                arr_f2 = (v2 & 8) == 0 ? arr_f : null;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 4) != 0) {
                    v3 &= -897;
                }
                w2 = w0;
                v7 = v3;
                arr_f2 = arr_f;
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v8 = ((I)object0).getCoroutineScope();
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new b(v8);
                ((s)o1).updateRememberedValue(object1);
            }
            androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.1 androidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$10 = androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.1.INSTANCE;
            androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.2 androidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$20 = androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.2.INSTANCE;
            boolean z2 = (v7 & 0x380 ^ 0x180) > 0x100 && ((s)o1).changed(v4) || (v7 & 0x180) == 0x100;
            boolean z3 = ((s)o1).changedInstance(((b)object1));
            if((v7 & 0x70) != 0x20) {
                v6 = 0;
            }
            boolean z4 = ((s)o1).changedInstance((arr_f2 == null ? null : I0.box-impl(arr_f2)));
            Object object2 = ((s)o1).rememberedValue();
            if((((0xE000 & v7) == 0x4000 ? 1 : 0) | (z2 | z3) | v6 | z4) != 0 || object2 == n0.getEmpty()) {
                object2 = new l(v4, ((b)object1), l0, z1, arr_f2) {
                    final boolean $isOpaque;
                    final l $onInit;
                    final b $state;
                    final long $surfaceSize;
                    final float[] $transform;

                    {
                        this.$surfaceSize = v;
                        this.$state = b0;
                        this.$onInit = l0;
                        this.$isOpaque = z;
                        this.$transform = arr_f;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((TextureView)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(TextureView textureView0) {
                        Matrix matrix0;
                        long v = A.Companion.getZero-YbymL2g();
                        if(!A.equals-impl0(this.$surfaceSize, v)) {
                            SurfaceTexture surfaceTexture0 = textureView0.getSurfaceTexture();
                            if(surfaceTexture0 != null) {
                                surfaceTexture0.setDefaultBufferSize(A.getWidth-impl(this.$surfaceSize), A.getHeight-impl(this.$surfaceSize));
                            }
                        }
                        this.$state.setSurfaceSize-ozmzZPI(this.$surfaceSize);
                        TextureView.SurfaceTextureListener textureView$SurfaceTextureListener0 = textureView0.getSurfaceTextureListener();
                        b b0 = this.$state;
                        if(textureView$SurfaceTextureListener0 != b0) {
                            this.$onInit.invoke(b0);
                            textureView0.setSurfaceTextureListener(this.$state);
                        }
                        textureView0.setOpaque(this.$isOpaque);
                        float[] arr_f = this.$transform;
                        if(arr_f == null) {
                            matrix0 = null;
                        }
                        else {
                            matrix0 = this.$state.getMatrix();
                            androidx.compose.ui.graphics.n.setFrom-EL8BTi8(matrix0, arr_f);
                        }
                        textureView0.setTransform(matrix0);
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            AndroidView_androidKt.AndroidView(androidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$10, w2, androidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$20, null, ((l)object2), ((s)o1), v7 << 3 & 0x70 | 390, 8);
            w1 = w2;
            arr_f1 = arr_f2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            arr_f1 = arr_f;
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, z1, v4, arr_f1, l0, v1, v2) {
                final int $$changed;
                final int $$default;
                final boolean $isOpaque;
                final w $modifier;
                final l $onInit;
                final long $surfaceSize;
                final float[] $transform;

                {
                    this.$modifier = w0;
                    this.$isOpaque = z;
                    this.$surfaceSize = v;
                    this.$transform = arr_f;
                    this.$onInit = l0;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface-sv6N_fY(this.$modifier, this.$isOpaque, this.$surfaceSize, this.$transform, this.$onInit, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroid/view/TextureView;", "it", "Landroid/content/Context;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.1 extends Lambda implements l {
            public static final androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.1 INSTANCE;

            static {
                androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.1.INSTANCE = new androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.1();
            }

            public androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.1() {
                super(1);
            }

            public final TextureView invoke(Context context0) {
                return new TextureView(context0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Context)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/TextureView;", "it", "Lkotlin/L;", "invoke", "(Landroid/view/TextureView;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.2 extends Lambda implements l {
            public static final androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.2 INSTANCE;

            static {
                androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.2.INSTANCE = new androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.2();
            }

            public androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidEmbeddedExternalSurface.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((TextureView)object0));
                return L.INSTANCE;
            }

            public final void invoke(TextureView textureView0) {
            }
        }

    }

    public static final void AndroidExternalSurface-58FFMhA(w w0, boolean z, long v, int v1, boolean z1, l l0, o o0, int v2, int v3) {
        w w1;
        w w2;
        boolean z3;
        int v7;
        int v6;
        long v5;
        boolean z2;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x2633308E);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
            z2 = z;
        }
        else if((v2 & 0x30) == 0) {
            z2 = z;
            v4 |= (((s)o1).changed(z2) ? 0x20 : 16);
        }
        else {
            z2 = z;
        }
        if((v2 & 0x180) == 0) {
            if((v3 & 4) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x100 : 0x80;
            }
            else {
                v5 = v;
                v6 = 0x80;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
            v7 = v1;
        }
        else if((v2 & 0xC00) == 0) {
            v7 = v1;
            v4 |= (((s)o1).changed(v7) ? 0x800 : 0x400);
        }
        else {
            v7 = v1;
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
            z3 = z1;
        }
        else if((v2 & 0x6000) == 0) {
            z3 = z1;
            v4 |= (((s)o1).changed(z3) ? 0x4000 : 0x2000);
        }
        else {
            z3 = z1;
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((v2 & 0x30000) == 0) {
            v4 |= (((s)o1).changedInstance(l0) ? 0x20000 : 0x10000);
        }
        if((74899 & v4) != 74898 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v3 & 1) == 0 ? w0 : w.Companion;
                if((v3 & 2) != 0) {
                    z2 = true;
                }
                if((v3 & 4) != 0) {
                    v4 &= -897;
                    v5 = A.Companion.getZero-YbymL2g();
                }
                if((v3 & 8) != 0) {
                    v7 = f.Companion.getBehind-B_4ceCc();
                }
                if((v3 & 16) != 0) {
                    z3 = false;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 4) != 0) {
                    v4 &= -897;
                }
                w2 = w0;
            }
            ((s)o1).endDefaults();
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v8 = ((I)object0).getCoroutineScope();
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new d(v8);
                ((s)o1).updateRememberedValue(object1);
            }
            boolean z4 = ((s)o1).changedInstance(((d)object1));
            Object object2 = ((s)o1).rememberedValue();
            if(((0x70000 & v4) == 0x20000 | z4) != 0 || object2 == n0.getEmpty()) {
                object2 = new l(l0, ((d)object1)) {
                    final l $onInit;
                    final d $state;

                    {
                        this.$onInit = l0;
                        this.$state = d0;
                        super(1);
                    }

                    public final SurfaceView invoke(Context context0) {
                        SurfaceView surfaceView0 = new SurfaceView(context0);
                        this.$onInit.invoke(this.$state);
                        surfaceView0.getHolder().addCallback(this.$state);
                        return surfaceView0;
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((Context)object0));
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidExternalSurface.2 androidExternalSurface_androidKt$AndroidExternalSurface$20 = androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidExternalSurface.2.INSTANCE;
            int v9 = ((v4 & 0x380 ^ 0x180) <= 0x100 || !((s)o1).changed(v5)) && (v4 & 0x180) != 0x100 ? 0 : 1;
            Object object3 = ((s)o1).rememberedValue();
            if((((v4 & 0x70) == 0x20 ? 1 : 0) | v9 | ((v4 & 0x1C00) == 0x800 ? 1 : 0) | ((0xE000 & v4) == 0x4000 ? 1 : 0)) != 0 || object3 == n0.getEmpty()) {
                object3 = new l(v5, z2, v7, z3) {
                    final boolean $isOpaque;
                    final boolean $isSecure;
                    final long $surfaceSize;
                    final int $zOrder;

                    {
                        this.$surfaceSize = v;
                        this.$isOpaque = z;
                        this.$zOrder = v1;
                        this.$isSecure = z1;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((SurfaceView)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(SurfaceView surfaceView0) {
                        long v = A.Companion.getZero-YbymL2g();
                        if(A.equals-impl0(this.$surfaceSize, v)) {
                            surfaceView0.getHolder().setSizeFromLayout();
                        }
                        else {
                            surfaceView0.getHolder().setFixedSize(A.getWidth-impl(this.$surfaceSize), A.getHeight-impl(this.$surfaceSize));
                        }
                        surfaceView0.getHolder().setFormat((this.$isOpaque ? -1 : -3));
                        int v1 = this.$zOrder;
                        androidx.compose.foundation.e e0 = f.Companion;
                        if(f.equals-impl0(v1, e0.getBehind-B_4ceCc())) {
                            surfaceView0.setZOrderOnTop(false);
                        }
                        else if(f.equals-impl0(v1, e0.getMediaOverlay-B_4ceCc())) {
                            surfaceView0.setZOrderMediaOverlay(true);
                        }
                        else if(f.equals-impl0(v1, e0.getOnTop-B_4ceCc())) {
                            surfaceView0.setZOrderOnTop(true);
                        }
                        surfaceView0.setSecure(this.$isSecure);
                    }
                };
                ((s)o1).updateRememberedValue(object3);
            }
            AndroidView_androidKt.AndroidView(((l)object2), w2, androidExternalSurface_androidKt$AndroidExternalSurface$20, null, ((l)object3), ((s)o1), v4 << 3 & 0x70 | 0x180, 8);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, z2, v5, v7, z3, l0, v2, v3) {
                final int $$changed;
                final int $$default;
                final boolean $isOpaque;
                final boolean $isSecure;
                final w $modifier;
                final l $onInit;
                final long $surfaceSize;
                final int $zOrder;

                {
                    this.$modifier = w0;
                    this.$isOpaque = z;
                    this.$surfaceSize = v;
                    this.$zOrder = v1;
                    this.$isSecure = z1;
                    this.$onInit = l0;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    AndroidExternalSurface_androidKt.AndroidExternalSurface-58FFMhA(this.$modifier, this.$isOpaque, this.$surfaceSize, this.$zOrder, this.$isSecure, this.$onInit, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/SurfaceView;", "it", "Lkotlin/L;", "invoke", "(Landroid/view/SurfaceView;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidExternalSurface.2 extends Lambda implements l {
            public static final androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidExternalSurface.2 INSTANCE;

            static {
                androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidExternalSurface.2.INSTANCE = new androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidExternalSurface.2();
            }

            public androidx.compose.foundation.AndroidExternalSurface_androidKt.AndroidExternalSurface.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((SurfaceView)object0));
                return L.INSTANCE;
            }

            public final void invoke(SurfaceView surfaceView0) {
            }
        }

    }
}

