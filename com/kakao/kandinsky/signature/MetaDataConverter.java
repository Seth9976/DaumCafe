package com.kakao.kandinsky.signature;

import O.j;
import O.l;
import O.r;
import O.s;
import W7.d;
import android.content.res.Resources;
import android.graphics.Matrix;
import com.kakao.kandinsky.core.kdphoto.SignatureMetaData;
import com.kakao.kandinsky.designsystem.util.SizeExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u000B\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0011\u001A\u00020\u00042\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000E\u001A\u00020\bø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u000F\u0010\u0010J\u001D\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0014\u001A\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J(\u0010\u001D\u001A\u00020\u001A2\u0006\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0018\u001A\u00020\b2\u0006\u0010\u0019\u001A\u00020\bø\u0001\u0000¢\u0006\u0004\b\u001B\u0010\u001CJ \u0010 \u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u001E\u0010\u001FJ \u0010\"\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b!\u0010\u001FR\u0014\u0010#\u001A\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001A\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010$R\u0014\u0010&\u001A\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010\'\u001A\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\'\u0010$R\u0014\u0010)\u001A\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*\u0082\u0002\u000B\n\u0005\b¡\u001E0\u0001\n\u0002\b!¨\u0006+"}, d2 = {"Lcom/kakao/kandinsky/signature/MetaDataConverter;", "", "<init>", "()V", "LO/r;", "signOriginalSize", "maxSignSize", "displaySize", "Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "createInitMetaData-MR-QaV4", "(JJJ)Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "createInitMetaData", "", "displayWidth", "meta", "createSize-xjbvk4A", "(FLcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;)J", "createSize", "LO/l;", "displayRect", "metaData", "Landroid/graphics/Matrix;", "createMatrixForPhoto", "(LO/l;Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;)Landroid/graphics/Matrix;", "old", "new", "LO/i;", "calculatePaddingDiff-jT60Xlo", "(JLcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;)J", "calculatePaddingDiff", "createImageInitMetaData-iLBOSCw", "(JJ)Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "createImageInitMetaData", "createTextInitMetaData-iLBOSCw", "createTextInitMetaData", "IMAGE_MAX_SIZE_RATIO", "F", "TEXT_MAX_WIDTH_RATIO", "TEXT_MAX_HEIGHT_RATIO", "LEFT_BOTTOM_PADDING", "", "fixedPadding", "I", "signature_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MetaDataConverter {
    public static final int $stable = 0;
    private static final float IMAGE_MAX_SIZE_RATIO = 0.25f;
    public static final MetaDataConverter INSTANCE = null;
    private static final float LEFT_BOTTOM_PADDING = 12.0f;
    private static final float TEXT_MAX_HEIGHT_RATIO = 0.06f;
    private static final float TEXT_MAX_WIDTH_RATIO = 0.9f;
    private static final int fixedPadding;

    static {
        MetaDataConverter.INSTANCE = new MetaDataConverter();
        MetaDataConverter.fixedPadding = d.roundToInt(Resources.getSystem().getDisplayMetrics().density * 12.0f);
    }

    private MetaDataConverter() {
        super();
    }

    public final long calculatePaddingDiff-jT60Xlo(long v, SignatureMetaData signatureMetaData0, SignatureMetaData signatureMetaData1) {
        A.checkNotNullParameter(signatureMetaData0, "old");
        A.checkNotNullParameter(signatureMetaData1, "new");
        long v1 = this.createSize-xjbvk4A(r.getWidth-impl(v), signatureMetaData0);
        long v2 = this.createSize-xjbvk4A(r.getWidth-impl(v), signatureMetaData1);
        return j.Offset((r.getWidth-impl(v2) - r.getWidth-impl(v1)) / 2.0f / r.getWidth-impl(v), (r.getHeight-impl(v2) - r.getHeight-impl(v1)) / 2.0f / r.getWidth-impl(v));
    }

    public final SignatureMetaData createImageInitMetaData-iLBOSCw(long v, long v1) {
        return this.createInitMetaData-MR-QaV4(v, s.Size(r.getWidth-impl(v1) * 0.25f, r.getWidth-impl(v1) * 0.25f), v1);
    }

    private final SignatureMetaData createInitMetaData-MR-QaV4(long v, long v1, long v2) {
        if(!r.isEmpty-impl(v) && !r.isEmpty-impl(v2)) {
            float f = r.getWidth-impl(r.div-7Ah8Wj8(v, Math.max(r.getWidth-impl(v) / r.getWidth-impl(v1), r.getHeight-impl(v) / r.getHeight-impl(v1))));
            float f1 = r.getWidth-impl(v2);
            float f2 = r.getWidth-impl(v2);
            float f3 = r.getWidth-impl(v2);
            return new SignatureMetaData(v, f / f1, 0.0f, ((float)MetaDataConverter.fixedPadding) / f2, ((float)MetaDataConverter.fixedPadding) / f3, null);
        }
        return new SignatureMetaData(0L, 0.0f, 0.0f, 0.0f, 0.0f, 0x1F, null);
    }

    public final Matrix createMatrixForPhoto(l l0, SignatureMetaData signatureMetaData0) {
        A.checkNotNullParameter(l0, "displayRect");
        A.checkNotNullParameter(signatureMetaData0, "metaData");
        long v = this.createSize-xjbvk4A(l0.getWidth(), signatureMetaData0);
        Matrix matrix0 = new Matrix();
        matrix0.postRotate(signatureMetaData0.getRotate());
        matrix0.postTranslate(l0.getWidth() - r.getWidth-impl(v) / 2.0f - l0.getWidth() * signatureMetaData0.getHorizontalPaddingRatio(), l0.getHeight() - r.getHeight-impl(v) / 2.0f - l0.getWidth() * signatureMetaData0.getVerticalPaddingRatio());
        matrix0.postTranslate(l0.getLeft(), l0.getTop());
        return matrix0;
    }

    public final long createSize-xjbvk4A(float f, SignatureMetaData signatureMetaData0) {
        A.checkNotNullParameter(signatureMetaData0, "meta");
        float f1 = signatureMetaData0.getWidthRatio() * f;
        return r.isEmpty-impl(signatureMetaData0.getOriginalSize-NH-jbRc()) ? s.Size(f1, f1) : s.Size(f1, f1 / SizeExtensionKt.getAspectRatio-uvyYCjk(signatureMetaData0.getOriginalSize-NH-jbRc()));
    }

    public final SignatureMetaData createTextInitMetaData-iLBOSCw(long v, long v1) {
        return this.createInitMetaData-MR-QaV4(v, s.Size(r.getWidth-impl(v1) * 0.9f, r.getWidth-impl(v1) * 0.06f), v1);
    }
}

