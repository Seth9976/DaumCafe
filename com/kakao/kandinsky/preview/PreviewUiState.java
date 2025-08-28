package com.kakao.kandinsky.preview;

import O.l;
import O.r;
import O.s;
import android.graphics.Matrix.ScaleToFit;
import android.graphics.Matrix;
import com.kakao.kandinsky.core.kdphoto.Decoration;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.decoration.DecorationStatus;
import com.kakao.kandinsky.designsystem.util.RectExtensionKt;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001A\u0010\n\u001A\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\f\u0010\rR\u001C\u0010\u000F\u001A\u0004\u0018\u00010\u000E8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\u0011\u0010\u0012R\u001A\u0010\u0014\u001A\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001B\u001A\u00020\u00188F¢\u0006\u0006\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\u001D\u001A\u00020\u00138F¢\u0006\u0006\u001A\u0004\b\u001C\u0010\u0017R\u0011\u0010\u001F\u001A\u00020\u00188F¢\u0006\u0006\u001A\u0004\b\u001E\u0010\u001A¨\u0006 "}, d2 = {"Lcom/kakao/kandinsky/preview/PreviewUiState;", "", "<init>", "()V", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "decoration", "Lcom/kakao/kandinsky/decoration/DecorationStatus;", "getDecorationStatus", "(Lcom/kakao/kandinsky/core/kdphoto/Decoration;)Lcom/kakao/kandinsky/decoration/DecorationStatus;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getPhoto", "()Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "", "selectedNo", "Ljava/lang/Integer;", "getSelectedNo", "()Ljava/lang/Integer;", "LO/l;", "contentBounds", "LO/l;", "getContentBounds", "()LO/l;", "Landroid/graphics/Matrix;", "getDisplayMatrix", "()Landroid/graphics/Matrix;", "displayMatrix", "getDisplayCropRect", "displayCropRect", "getPreviewMatrix", "previewMatrix", "preview_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class PreviewUiState {
    public static final int $stable;
    private final l contentBounds;
    private final KDPhoto photo;
    private final Integer selectedNo;

    public PreviewUiState() {
        super();
        this.photo = KDPhoto.Companion.getEmpty();
        this.contentBounds = l.Companion.getZero();
    }

    public l getContentBounds() {
        return this.contentBounds;
    }

    public DecorationStatus getDecorationStatus(Decoration decoration0) {
        A.checkNotNullParameter(decoration0, "decoration");
        return DecorationStatus.OnlyView;
    }

    public final l getDisplayCropRect() {
        return RectExtensionKt.mapRect(this.getDisplayMatrix(), s.toRect-uvyYCjk(this.getPhoto().getCropSize-NH-jbRc()));
    }

    public final Matrix getDisplayMatrix() {
        Matrix matrix0 = new Matrix();
        if(!r.isEmpty-impl(this.getPhoto().getCropSize-NH-jbRc()) && !this.getContentBounds().isEmpty()) {
            RectExtensionKt.setRectToRect(matrix0, s.toRect-uvyYCjk(this.getPhoto().getCropSize-NH-jbRc()), this.getContentBounds(), Matrix.ScaleToFit.CENTER);
        }
        return matrix0;
    }

    public KDPhoto getPhoto() {
        return this.photo;
    }

    public final Matrix getPreviewMatrix() {
        return MatrixExtensionKt.buildMatrix(this.getPhoto().getMatrix(), new U7.l() {
            {
                PreviewUiState.this = previewUiState0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                matrix0.postConcat(PreviewUiState.this.getDisplayMatrix());
            }
        });
    }

    public Integer getSelectedNo() {
        return this.selectedNo;
    }
}

