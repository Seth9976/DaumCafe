package com.kakao.kandinsky.preview;

import O.i;
import O.l;
import U7.a;
import android.graphics.Matrix;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import com.kakao.kandinsky.designsystem.util.MatrixTransformKt;
import com.kakao.kandinsky.designsystem.util.OffsetExtensionKt;
import com.kakao.kandinsky.designsystem.util.RectExtensionKt;
import com.kakao.kandinsky.gesture.ImageGestureController;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\t\b\u0007\u0018\u0000 \'2\u00020\u0001:\u0001\'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000F\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\f\u001A\u00020\u000Bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000EJ\u0018\u0010\u0013\u001A\u00020\u00062\u0006\u0010\u0010\u001A\u00020\tø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001A\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0003J\r\u0010\u0015\u001A\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0003R+\u0010\u001E\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u00168F@FX\u0086\u008E\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR\u001B\u0010\"\u001A\u00020\u001F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001A\u0004\b\"\u0010#R\u001E\u0010$\u001A\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000Eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u0005\u001A\u00020\u00048\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0005\u0010&\u0082\u0002\u000B\n\u0005\b¡\u001E0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Lcom/kakao/kandinsky/preview/PreviewGestureController;", "Lcom/kakao/kandinsky/gesture/ImageGestureController;", "<init>", "()V", "LO/l;", "previewBoundary", "Lkotlin/L;", "updateDisplayInfo", "(LO/l;)V", "LO/i;", "center", "", "zoom", "zoomInOut-3MmeM6k", "(JF)V", "zoomInOut", "offset", "move-k-4lQ0M", "(J)V", "move", "finishInteraction", "resetGesture", "Landroid/graphics/Matrix;", "<set-?>", "gestureMatrix$delegate", "Landroidx/compose/runtime/D0;", "getGestureMatrix", "()Landroid/graphics/Matrix;", "setGestureMatrix", "(Landroid/graphics/Matrix;)V", "gestureMatrix", "", "isChanged$delegate", "Landroidx/compose/runtime/a2;", "isChanged", "()Z", "currentZoomCenter", "LO/i;", "LO/l;", "Companion", "preview_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PreviewGestureController extends ImageGestureController {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/kakao/kandinsky/preview/PreviewGestureController$Companion;", "", "()V", "ZOOM_MAX_SCALE", "", "ZOOM_MIN_SCALE", "preview_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final int $stable = 0;
    public static final Companion Companion = null;
    private static final float ZOOM_MAX_SCALE = 5.0f;
    private static final float ZOOM_MIN_SCALE = 0.2f;
    private i currentZoomCenter;
    private final D0 gestureMatrix$delegate;
    private final a2 isChanged$delegate;
    private l previewBoundary;

    static {
        PreviewGestureController.Companion = new Companion(null);
    }

    public PreviewGestureController() {
        super();
        this.gestureMatrix$delegate = S1.mutableStateOf$default(new Matrix(), null, 2, null);
        this.isChanged$delegate = N1.derivedStateOf(new a() {
            {
                PreviewGestureController.this = previewGestureController0;
                super(0);
            }

            public final Boolean invoke() {
                return Boolean.valueOf(!PreviewGestureController.this.getGestureMatrix().isIdentity());
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.previewBoundary = l.Companion.getZero();
    }

    public final void finishInteraction() {
        Matrix matrix0 = this.fitMatrixIntoImage(this.getGestureMatrix(), this.previewBoundary, this.previewBoundary, MatrixTransformKt.getTransform(this.getGestureMatrix()).getScaleX());
        matrix0.postTranslate(this.previewBoundary.getLeft(), this.previewBoundary.getTop());
        this.setGestureMatrix(matrix0);
        this.currentZoomCenter = null;
    }

    public final Matrix getGestureMatrix() {
        return (Matrix)this.gestureMatrix$delegate.getValue();
    }

    public final boolean isChanged() {
        return ((Boolean)this.isChanged$delegate.getValue()).booleanValue();
    }

    public final void move-k-4lQ0M(long v) {
        if(this.currentZoomCenter != null) {
            return;
        }
        this.setGestureMatrix(MatrixExtensionKt.buildMatrix(this.getGestureMatrix(), new U7.l(v) {
            final long $offset;

            {
                PreviewGestureController.this = previewGestureController0;
                this.$offset = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                long v = OffsetExtensionKt.mapVector-Uv8p0NA(MatrixExtensionKt.invert(matrix0), this.$offset);
                l l0 = RectExtensionKt.mapRect(MatrixExtensionKt.invert(matrix0), PreviewGestureController.this.previewBoundary);
                l l1 = PreviewGestureController.this.previewBoundary;
                long v1 = OffsetExtensionKt.mapVector-Uv8p0NA(matrix0, PreviewGestureController.this.getMovableOffset-qto3Fdw(v, l0, l1));
                matrix0.postTranslate(i.getX-impl(v1), i.getY-impl(v1));
            }
        }));
    }

    public final void resetGesture() {
        this.setGestureMatrix(new Matrix());
    }

    public final void setGestureMatrix(Matrix matrix0) {
        A.checkNotNullParameter(matrix0, "<set-?>");
        this.gestureMatrix$delegate.setValue(matrix0);
    }

    public final void updateDisplayInfo(l l0) {
        A.checkNotNullParameter(l0, "previewBoundary");
        this.previewBoundary = l0;
    }

    public final void zoomInOut-3MmeM6k(long v, float f) {
        if(this.currentZoomCenter == null) {
            this.currentZoomCenter = i.box-impl(v);
        }
        i i0 = this.currentZoomCenter;
        if(i0 != null) {
            long v1 = i0.unbox-impl();
            this.setGestureMatrix(MatrixExtensionKt.buildMatrix(this.getGestureMatrix(), new U7.l(i.getX-impl(v1), i.getY-impl(v1)) {
                final float $pivotX;
                final float $pivotY;
                final float $zoom;

                {
                    this.$zoom = f;
                    this.$pivotX = f1;
                    this.$pivotY = f2;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Matrix)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Matrix matrix0) {
                    float f1;
                    A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                    matrix0.postScale(this.$zoom, this.$zoom, this.$pivotX, this.$pivotY);
                    float f = MatrixTransformKt.getTransform(matrix0).getScaleX();
                    if(f < 0.2f) {
                        f1 = 0.2f / f;
                    }
                    else if(f <= 5.0f) {
                        f1 = 1.0f;
                    }
                    else {
                        f1 = 0.2f / f;
                    }
                    matrix0.postScale(f1, f1, this.$pivotX, this.$pivotY);
                }
            }));
        }
    }
}

