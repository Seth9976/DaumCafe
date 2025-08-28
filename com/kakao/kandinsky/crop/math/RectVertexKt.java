package com.kakao.kandinsky.crop.math;

import O.l;
import android.graphics.Matrix;
import com.kakao.kandinsky.designsystem.util.OffsetExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001A\u0019\u0010\u0003\u001A\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001A\u0011\u0010\u0006\u001A\u00020\u0001*\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/graphics/Matrix;", "Lcom/kakao/kandinsky/crop/math/RectVertex;", "vertex", "mapVertex", "(Landroid/graphics/Matrix;Lcom/kakao/kandinsky/crop/math/RectVertex;)Lcom/kakao/kandinsky/crop/math/RectVertex;", "LO/l;", "toVertex", "(LO/l;)Lcom/kakao/kandinsky/crop/math/RectVertex;", "crop_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class RectVertexKt {
    public static final RectVertex mapVertex(Matrix matrix0, RectVertex rectVertex0) {
        A.checkNotNullParameter(matrix0, "<this>");
        A.checkNotNullParameter(rectVertex0, "vertex");
        return new RectVertex(OffsetExtensionKt.mapOffset-Uv8p0NA(matrix0, rectVertex0.getTopLeft-F1C5BW0()), OffsetExtensionKt.mapOffset-Uv8p0NA(matrix0, rectVertex0.getTopRight-F1C5BW0()), OffsetExtensionKt.mapOffset-Uv8p0NA(matrix0, rectVertex0.getBottomRight-F1C5BW0()), OffsetExtensionKt.mapOffset-Uv8p0NA(matrix0, rectVertex0.getBottomLeft-F1C5BW0()), null);
    }

    public static final RectVertex toVertex(l l0) {
        A.checkNotNullParameter(l0, "<this>");
        return new RectVertex(l0.getTopLeft-F1C5BW0(), l0.getTopRight-F1C5BW0(), l0.getBottomRight-F1C5BW0(), l0.getBottomLeft-F1C5BW0(), null);
    }
}

