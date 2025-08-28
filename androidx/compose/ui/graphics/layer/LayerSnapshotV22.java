package androidx.compose.ui.graphics.layer;

import O7.f;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.media.Image;
import android.media.ImageReader;
import android.os.Looper;
import android.view.Surface;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.graphics.e;
import androidx.core.os.m;
import g0.A;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.s;

public final class LayerSnapshotV22 implements r {
    public static final LayerSnapshotV22 INSTANCE;

    static {
        LayerSnapshotV22.INSTANCE = new LayerSnapshotV22();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.graphics.layer.r
    public Object toBitmap(GraphicsLayer graphicsLayer0, d d0) {
        Object object2;
        AutoCloseable autoCloseable0;
        androidx.compose.ui.graphics.layer.LayerSnapshotV22.toBitmap.1 layerSnapshotV22$toBitmap$10;
        if(d0 instanceof androidx.compose.ui.graphics.layer.LayerSnapshotV22.toBitmap.1) {
            layerSnapshotV22$toBitmap$10 = (androidx.compose.ui.graphics.layer.LayerSnapshotV22.toBitmap.1)d0;
            int v = layerSnapshotV22$toBitmap$10.label;
            if((v & 0x80000000) == 0) {
                layerSnapshotV22$toBitmap$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        LayerSnapshotV22.this = layerSnapshotV220;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return LayerSnapshotV22.this.toBitmap(null, this);
                    }
                };
            }
            else {
                layerSnapshotV22$toBitmap$10.label = v ^ 0x80000000;
            }
        }
        else {
            layerSnapshotV22$toBitmap$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    LayerSnapshotV22.this = layerSnapshotV220;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return LayerSnapshotV22.this.toBitmap(null, this);
                }
            };
        }
        Object object0 = layerSnapshotV22$toBitmap$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(layerSnapshotV22$toBitmap$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                long v1 = graphicsLayer0.getSize-YbymL2g();
                Looper looper0 = Looper.myLooper();
                if(looper0 == null) {
                    looper0 = Looper.getMainLooper();
                }
                ImageReader imageReader0 = ImageReader.newInstance(A.getWidth-impl(v1), A.getHeight-impl(v1), 1, 1);
                try {
                    layerSnapshotV22$toBitmap$10.L$0 = graphicsLayer0;
                    layerSnapshotV22$toBitmap$10.L$1 = looper0;
                    layerSnapshotV22$toBitmap$10.L$2 = imageReader0;
                    layerSnapshotV22$toBitmap$10.L$3 = imageReader0;
                    layerSnapshotV22$toBitmap$10.L$4 = layerSnapshotV22$toBitmap$10;
                    layerSnapshotV22$toBitmap$10.label = 1;
                    s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(layerSnapshotV22$toBitmap$10), 1);
                    s0.initCancellability();
                    imageReader0.setOnImageAvailableListener(new t(s0), m.createAsync(looper0));
                    Surface surface0 = imageReader0.getSurface();
                    Canvas canvas0 = D.INSTANCE.lockCanvas(surface0);
                    try {
                        canvas0.drawColor(e0.toArgb-8_81llA(b0.Companion.getBlack-0d7_KjU()), PorterDuff.Mode.CLEAR);
                        graphicsLayer0.draw$ui_graphics_release(e.Canvas(canvas0), null);
                    }
                    catch(Throwable throwable1) {
                        surface0.unlockCanvasAndPost(canvas0);
                        throw throwable1;
                    }
                    surface0.unlockCanvasAndPost(canvas0);
                    object0 = s0.getResult();
                    if(object0 == a.getCOROUTINE_SUSPENDED()) {
                        f.probeCoroutineSuspended(layerSnapshotV22$toBitmap$10);
                    }
                }
                catch(Throwable throwable0) {
                    autoCloseable0 = imageReader0;
                    break;
                }
                if(object0 == object1) {
                    return object1;
                }
                autoCloseable0 = imageReader0;
                object2 = w.access$toBitmap(((Image)object0));
                goto label_61;
            }
            case 1: {
                androidx.compose.ui.graphics.layer.LayerSnapshotV22.toBitmap.1 layerSnapshotV22$toBitmap$11 = (androidx.compose.ui.graphics.layer.LayerSnapshotV22.toBitmap.1)layerSnapshotV22$toBitmap$10.L$4;
                ImageReader imageReader1 = (ImageReader)layerSnapshotV22$toBitmap$10.L$3;
                autoCloseable0 = (AutoCloseable)layerSnapshotV22$toBitmap$10.L$2;
                Looper looper1 = (Looper)layerSnapshotV22$toBitmap$10.L$1;
                GraphicsLayer graphicsLayer1 = (GraphicsLayer)layerSnapshotV22$toBitmap$10.L$0;
                try {
                    kotlin.r.throwOnFailure(object0);
                    object2 = w.access$toBitmap(((Image)object0));
                    goto label_61;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable2) {
            S7.a.closeFinally(autoCloseable0, throwable0);
            throw throwable2;
        }
    label_61:
        S7.a.closeFinally(autoCloseable0, null);
        return object2;
    }
}

