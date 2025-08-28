package com.kakao.kandinsky.signature.database;

import O.i;
import O.j;
import O.r;
import O.s;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.text.style.x;
import com.kakao.kandinsky.core.kdphoto.Signature.Image;
import com.kakao.kandinsky.core.kdphoto.Signature.Text;
import com.kakao.kandinsky.core.kdphoto.Signature;
import com.kakao.kandinsky.core.kdphoto.SignatureMetaData;
import com.kakao.kandinsky.core.kdphoto.TextData;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.T;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001A\u0016\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001A\u0013\u0010\u0005\u001A\u00020\u0000*\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001A\u0016\u0010\u000B\u001A\u00020\b*\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001A\u0013\u0010\f\u001A\u00020\u0007*\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\n\u001A\u0016\u0010\u000F\u001A\u00020\u0001*\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000E\u0010\u0003\u001A\u0013\u0010\u0010\u001A\u00020\r*\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0006\u001A!\u0010\u0015\u001A\u00020\u0014*\u00020\u00112\u000E\u0010\u0013\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001A\u0011\u0010\u0017\u001A\u00020\u0011*\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u0019"}, d2 = {"LO/r;", "", "toSizeString-uvyYCjk", "(J)Ljava/lang/String;", "toSizeString", "toSize", "(Ljava/lang/String;)J", "Landroidx/compose/ui/text/style/x;", "", "toInt-aXe7zB0", "(I)I", "toInt", "toTextAlign", "LO/i;", "toOffsetString-k-4lQ0M", "toOffsetString", "toOffset", "Lcom/kakao/kandinsky/signature/database/SignatureEntity;", "", "fontResIds", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "toSignature", "(Lcom/kakao/kandinsky/signature/database/SignatureEntity;Ljava/util/List;)Lcom/kakao/kandinsky/core/kdphoto/Signature;", "toEntity", "(Lcom/kakao/kandinsky/core/kdphoto/Signature;)Lcom/kakao/kandinsky/signature/database/SignatureEntity;", "signature_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class SignatureEntityKt {
    public static final SignatureEntity toEntity(Signature signature0) {
        A.checkNotNullParameter(signature0, "<this>");
        if(signature0 instanceof Text) {
            int v = signature0.getNo();
            float f = signature0.getMetaData().getWidthRatio();
            float f1 = signature0.getMetaData().getHorizontalPaddingRatio();
            float f2 = signature0.getMetaData().getVerticalPaddingRatio();
            return new SignatureEntity(v, "text", System.currentTimeMillis(), ((Text)signature0).getEditTextData().getText(), f, signature0.getMetaData().getRotate(), f1, f2, SignatureEntityKt.toSizeString-uvyYCjk(signature0.getMetaData().getOriginalSize-NH-jbRc()), ((Text)signature0).getEditTextData().getFontSize(), ((Text)signature0).getEditTextData().getLineHeight(), e0.toArgb-8_81llA(((Text)signature0).getEditTextData().getColor-0d7_KjU()), ((Text)signature0).getEditTextData().getAlpha(), e0.toArgb-8_81llA(((Text)signature0).getEditTextData().getBackground-0d7_KjU()), ((Text)signature0).getEditTextData().getBackgroundAlpha(), SignatureEntityKt.toSizeString-uvyYCjk(((Text)signature0).getEditTextData().getContentSize-NH-jbRc()), SignatureEntityKt.toSizeString-uvyYCjk(((Text)signature0).getEditTextData().getPadding-NH-jbRc()), ((Text)signature0).getEditTextData().getBold(), ((Text)signature0).getEditTextData().getItalic(), ((Text)signature0).getEditTextData().getUnderLine(), SignatureEntityKt.toInt-aXe7zB0(((Text)signature0).getEditTextData().getAlign-e0LSkKk()), ((Text)signature0).getEditTextData().getFont(), ((Text)signature0).getWatermark());
        }
        if(!(signature0 instanceof Image)) {
            throw new NoWhenBranchMatchedException();
        }
        int v1 = signature0.getNo();
        String s = ((Image)signature0).getUri();
        float f3 = signature0.getMetaData().getWidthRatio();
        float f4 = signature0.getMetaData().getHorizontalPaddingRatio();
        float f5 = signature0.getMetaData().getVerticalPaddingRatio();
        return new SignatureEntity(v1, "image", System.currentTimeMillis(), s, f3, signature0.getMetaData().getRotate(), f4, f5, SignatureEntityKt.toSizeString-uvyYCjk(signature0.getMetaData().getOriginalSize-NH-jbRc()), 0.0f, 0.0f, 0, ((Image)signature0).getAlpha(), 0, 0.0f, null, null, false, false, false, 0, null, false, 0x7FEE00, null);
    }

    private static final int toInt-aXe7zB0(int v) {
        return x.Companion.values().indexOf(x.box-impl(v));
    }

    private static final long toOffset(String s) {
        List list0 = T.split$default(s, new String[]{","}, false, 0, 6, null);
        return j.Offset(Float.parseFloat(((String)list0.get(0))), Float.parseFloat(((String)list0.get(1))));
    }

    private static final String toOffsetString-k-4lQ0M(long v) {
        return i.getX-impl(v) + "," + i.getY-impl(v);
    }

    public static final Signature toSignature(SignatureEntity signatureEntity0, List list0) {
        A.checkNotNullParameter(signatureEntity0, "<this>");
        A.checkNotNullParameter(list0, "fontResIds");
        String s = signatureEntity0.getType();
        if(A.areEqual(s, "text")) {
            String s1 = signatureEntity0.getData();
            long v = e0.Color(signatureEntity0.getColor());
            float f = signatureEntity0.getAlpha();
            long v1 = e0.Color(signatureEntity0.getBackground());
            float f1 = signatureEntity0.getBackgroundAlpha();
            long v2 = SignatureEntityKt.toSize(signatureEntity0.getBoundsSize());
            long v3 = SignatureEntityKt.toSize(signatureEntity0.getTextPadding());
            boolean z = signatureEntity0.getBold();
            boolean z1 = signatureEntity0.getItalic();
            boolean z2 = signatureEntity0.getUnderLine();
            int v4 = SignatureEntityKt.toTextAlign(signatureEntity0.getAlign());
            return list0.contains(signatureEntity0.getFont()) ? new Text(signatureEntity0.getUid(), new TextData(s1, v, f, v1, f1, v2, v3, z, z1, z2, v4, signatureEntity0.getFont(), signatureEntity0.getFontSize(), signatureEntity0.getLineHeight(), null), signatureEntity0.getWatermark(), new SignatureMetaData(SignatureEntityKt.toSize(signatureEntity0.getOriginalSize()), signatureEntity0.getSize(), signatureEntity0.getAngle(), signatureEntity0.getHorizontalPaddingRatio(), signatureEntity0.getVerticalPaddingRatio(), null)) : new Text(signatureEntity0.getUid(), new TextData(s1, v, f, v1, f1, v2, v3, z, z1, z2, v4, ((Integer)s0.firstOrNull(list0)), signatureEntity0.getFontSize(), signatureEntity0.getLineHeight(), null), signatureEntity0.getWatermark(), new SignatureMetaData(SignatureEntityKt.toSize(signatureEntity0.getOriginalSize()), signatureEntity0.getSize(), signatureEntity0.getAngle(), signatureEntity0.getHorizontalPaddingRatio(), signatureEntity0.getVerticalPaddingRatio(), null));
        }
        if(!A.areEqual(s, "image")) {
            throw new IllegalArgumentException("Unknown type: " + signatureEntity0.getType());
        }
        return new Image(signatureEntity0.getUid(), signatureEntity0.getData(), signatureEntity0.getAlpha(), new SignatureMetaData(SignatureEntityKt.toSize(signatureEntity0.getOriginalSize()), signatureEntity0.getSize(), signatureEntity0.getAngle(), signatureEntity0.getHorizontalPaddingRatio(), signatureEntity0.getVerticalPaddingRatio(), null));
    }

    private static final long toSize(String s) {
        List list0 = T.split$default(s, new String[]{","}, false, 0, 6, null);
        return s.Size(Float.parseFloat(((String)list0.get(0))), Float.parseFloat(((String)list0.get(1))));
    }

    private static final String toSizeString-uvyYCjk(long v) {
        return r.getWidth-impl(v) + "," + r.getHeight-impl(v);
    }

    private static final int toTextAlign(int v) {
        return ((x)x.Companion.values().get(v)).unbox-impl();
    }
}

