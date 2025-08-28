package androidx.compose.ui.graphics.layer;

import Q3.k;
import android.graphics.Canvas;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import androidx.collection.ScatterSet;
import androidx.collection.c0;
import androidx.collection.o0;
import androidx.collection.y0;
import androidx.compose.ui.graphics.U;
import androidx.compose.ui.graphics.d;
import androidx.core.os.m;
import java.util.Locale;
import kotlin.jvm.internal.A;

public final class q {
    public static final p Companion;
    public final U a;
    public final o0 b;
    public ImageReader c;
    public final Handler d;
    public c0 e;
    public boolean f;
    public static final boolean g;

    static {
        q.Companion = new p(null);
        String s = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        q.g = A.areEqual(s, "robolectric");
    }

    public q(U u0) {
        super();
        this.a = u0;
        this.b = y0.mutableScatterSetOf();
        this.d = m.createAsync(Looper.getMainLooper(), new k(this, 1));
    }

    public final void a(ScatterSet scatterSet0) {
        if(scatterSet0.isNotEmpty() && !q.g) {
            ImageReader imageReader0 = this.c;
            if(imageReader0 == null) {
                imageReader0 = ImageReader.newInstance(1, 1, 1, 3);
                imageReader0.setOnImageAvailableListener(new o(), this.d);  // 初始化器: Ljava/lang/Object;-><init>()V
                this.c = imageReader0;
            }
            Surface surface0 = imageReader0.getSurface();
            Canvas canvas0 = x.INSTANCE.lockHardwareCanvas(surface0);
            this.f = true;
            U u0 = this.a;
            Canvas canvas1 = u0.getAndroidCanvas().getInternalCanvas();
            u0.getAndroidCanvas().setInternalCanvas(canvas0);
            d d0 = u0.getAndroidCanvas();
            canvas0.save();
            canvas0.clipRect(0, 0, 1, 1);
            Object[] arr_object = scatterSet0.elements;
            long[] arr_v = scatterSet0.metadata;
            int v = arr_v.length - 2;
            if(v >= 0) {
                int v1 = 0;
                while(true) {
                    long v2 = arr_v[v1];
                    if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_31;
                    }
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((v2 & 0xFFL) < 0x80L) {
                            ((GraphicsLayer)arr_object[(v1 << 3) + v4]).drawForPersistence$ui_graphics_release(d0);
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                    label_31:
                        if(v1 != v) {
                            ++v1;
                            continue;
                        }
                    }
                    goto label_34;
                }
            }
            else {
            label_34:
                canvas0.restore();
                u0.getAndroidCanvas().setInternalCanvas(canvas1);
                this.f = false;
                c0 c00 = this.e;
                if(c00 != null && c00.isNotEmpty()) {
                    Object[] arr_object1 = c00.content;
                    int v5 = c00._size;
                    for(int v6 = 0; v6 < v5; ++v6) {
                        this.release(((GraphicsLayer)arr_object1[v6]));
                    }
                    c00.clear();
                }
            }
            surface0.unlockCanvasAndPost(canvas0);
        }
    }

    public static final boolean access$isRobolectric$cp() {
        return q.g;
    }

    public final void destroy() {
        ImageReader imageReader0 = this.c;
        if(imageReader0 != null) {
            imageReader0.close();
        }
        this.c = null;
    }

    public final U getCanvasHolder() {
        return this.a;
    }

    public final boolean hasImageReader() {
        return this.c != null;
    }

    public final void persist(GraphicsLayer graphicsLayer0) {
        this.b.add(graphicsLayer0);
        Handler handler0 = this.d;
        if(!handler0.hasMessages(0)) {
            handler0.sendMessageAtFrontOfQueue(Message.obtain());
        }
    }

    public final void release(GraphicsLayer graphicsLayer0) {
        if(this.f) {
            c0 c00 = this.e;
            if(c00 == null) {
                c00 = new c0(0, 1, null);
                this.e = c00;
            }
            c00.add(graphicsLayer0);
        }
        else if(this.b.remove(graphicsLayer0)) {
            graphicsLayer0.discardDisplayList$ui_graphics_release();
        }
    }

    public final void updateLayerPersistence() {
        this.destroy();
        this.a(this.b);
    }
}

