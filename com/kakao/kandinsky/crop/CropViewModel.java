package com.kakao.kandinsky.crop;

import O.i;
import O.r;
import O.s;
import U7.a;
import U7.l;
import U7.p;
import android.graphics.Matrix;
import com.kakao.kandinsky.base.KDMviViewModel;
import com.kakao.kandinsky.base.contract.Destination;
import com.kakao.kandinsky.base.contract.KDEvent.Go;
import com.kakao.kandinsky.base.contract.KDEvent.UpdateConfirm;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.crop.contract.CropIntent.Cancel;
import com.kakao.kandinsky.crop.contract.CropIntent.ChangeCropRatio;
import com.kakao.kandinsky.crop.contract.CropIntent.ChangeViewType;
import com.kakao.kandinsky.crop.contract.CropIntent.Confirm;
import com.kakao.kandinsky.crop.contract.CropIntent.FinishInteraction;
import com.kakao.kandinsky.crop.contract.CropIntent.Flip;
import com.kakao.kandinsky.crop.contract.CropIntent.Init;
import com.kakao.kandinsky.crop.contract.CropIntent.OnDrag;
import com.kakao.kandinsky.crop.contract.CropIntent.OnMove;
import com.kakao.kandinsky.crop.contract.CropIntent.RotateAngle;
import com.kakao.kandinsky.crop.contract.CropIntent.RotateDirect;
import com.kakao.kandinsky.crop.contract.CropIntent.UpdateContentBounds;
import com.kakao.kandinsky.crop.contract.CropIntent.UpdatePhoto;
import com.kakao.kandinsky.crop.contract.CropIntent.ZoomInOut;
import com.kakao.kandinsky.crop.contract.CropIntent.ZoomReset;
import com.kakao.kandinsky.crop.contract.CropIntent;
import com.kakao.kandinsky.crop.contract.CropRatioType;
import com.kakao.kandinsky.crop.contract.CropUiState;
import com.kakao.kandinsky.crop.contract.CropViewType;
import com.kakao.kandinsky.crop.contract.FlipType;
import com.kakao.kandinsky.crop.contract.RotateType;
import com.kakao.kandinsky.crop.contract.TouchCenterPoint;
import com.kakao.kandinsky.crop.contract.TouchDragPoint;
import com.kakao.kandinsky.crop.math.RectVertex;
import com.kakao.kandinsky.crop.math.RectVertexKt;
import com.kakao.kandinsky.designsystem.util.MatrixTransformKt;
import com.kakao.kandinsky.designsystem.util.OffsetExtensionKt;
import com.kakao.kandinsky.designsystem.util.RectExtensionKt;
import com.kakao.kandinsky.designsystem.util.SizeExtensionKt;
import com.kakao.kandinsky.utils.Logger;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import com.kakao.kandinsky.utils.MatrixValues;
import com.kakao.kandinsky.utils.MatrixValuesKt;
import com.kakao.kdtracker.KDTracker;
import g0.B;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.t;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001A\u00020\t2\u0006\u0010\b\u001A\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000BJ\u001F\u0010\u000E\u001A\u00020\u00022\u0006\u0010\f\u001A\u00020\u00022\u0006\u0010\r\u001A\u00020\u0003H\u0014¢\u0006\u0004\b\u000E\u0010\u000FR\u0014\u0010\u0011\u001A\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/kandinsky/crop/CropViewModel;", "Lcom/kakao/kandinsky/base/KDMviViewModel;", "Lcom/kakao/kandinsky/crop/contract/CropUiState;", "Lcom/kakao/kandinsky/crop/contract/CropIntent;", "Lcom/kakao/kandinsky/base/contract/KDEvent;", "<init>", "()V", "Lcom/kakao/kandinsky/crop/contract/CropRatioType;", "cropRatioType", "Lkotlin/L;", "ratioTrackerClickEvent", "(Lcom/kakao/kandinsky/crop/contract/CropRatioType;)V", "current", "intent", "handleIntent", "(Lcom/kakao/kandinsky/crop/contract/CropUiState;Lcom/kakao/kandinsky/crop/contract/CropIntent;)Lcom/kakao/kandinsky/crop/contract/CropUiState;", "Lcom/kakao/kandinsky/crop/CropGestureController;", "cropGestureController", "Lcom/kakao/kandinsky/crop/CropGestureController;", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CropViewModel extends KDMviViewModel {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;
        public static final int[] $EnumSwitchMapping$1;
        public static final int[] $EnumSwitchMapping$2;

        static {
            int[] arr_v = new int[FlipType.values().length];
            try {
                arr_v[FlipType.Horizontal.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[FlipType.Vertical.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
            int[] arr_v1 = new int[RotateType.values().length];
            try {
                arr_v1[RotateType.Right.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v1[RotateType.Left.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$1 = arr_v1;
            int[] arr_v2 = new int[CropRatioType.values().length];
            try {
                arr_v2[CropRatioType.Free.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v2[CropRatioType.Original.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$2 = arr_v2;
        }
    }

    public static final int $stable = 8;
    private final CropGestureController cropGestureController;

    public CropViewModel() {
        super(new CropUiState(null, null, null, null, 0.0f, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, 0.0f, null, null, 0x7FFFFF, null));
        this.cropGestureController = new CropGestureController();
    }

    public CropUiState handleIntent(CropUiState cropUiState0, CropIntent cropIntent0) {
        Pair pair0;
        String s = "crop-tab";
        A.checkNotNullParameter(cropUiState0, "current");
        A.checkNotNullParameter(cropIntent0, "intent");
        if(A.areEqual(cropIntent0, Init.INSTANCE)) {
            return CropUiState.copy$default(cropUiState0, null, new l() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((CropViewType)object0));
                    return L.INSTANCE;
                }

                public final void invoke(CropViewType cropViewType0) {
                    A.checkNotNullParameter(cropViewType0, "it");
                    ChangeViewType cropIntent$ChangeViewType0 = new ChangeViewType(cropViewType0);
                    CropViewModel.this.sendIntent(cropIntent$ChangeViewType0);
                }
            }, null, null, 0.0f, new l() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).floatValue());
                    return L.INSTANCE;
                }

                public final void invoke(float f) {
                    RotateAngle cropIntent$RotateAngle0 = new RotateAngle(f);
                    CropViewModel.this.sendIntent(cropIntent$RotateAngle0);
                }
            }, null, new l() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((O.l)object0));
                    return L.INSTANCE;
                }

                public final void invoke(O.l l0) {
                    A.checkNotNullParameter(l0, "it");
                    UpdateContentBounds cropIntent$UpdateContentBounds0 = new UpdateContentBounds(l0);
                    CropViewModel.this.sendIntent(cropIntent$UpdateContentBounds0);
                }
            }, null, null, false, false, new l() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((RotateType)object0));
                    return L.INSTANCE;
                }

                public final void invoke(RotateType rotateType0) {
                    A.checkNotNullParameter(rotateType0, "it");
                    RotateDirect cropIntent$RotateDirect0 = new RotateDirect(rotateType0);
                    CropViewModel.this.sendIntent(cropIntent$RotateDirect0);
                }
            }, new l() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((FlipType)object0));
                    return L.INSTANCE;
                }

                public final void invoke(FlipType flipType0) {
                    A.checkNotNullParameter(flipType0, "it");
                    Flip cropIntent$Flip0 = new Flip(flipType0);
                    CropViewModel.this.sendIntent(cropIntent$Flip0);
                }
            }, new l() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).floatValue());
                    return L.INSTANCE;
                }

                public final void invoke(float f) {
                    ZoomInOut cropIntent$ZoomInOut0 = new ZoomInOut(f);
                    CropViewModel.this.sendIntent(cropIntent$ZoomInOut0);
                }
            }, new l() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                    return L.INSTANCE;
                }

                public final void invoke-k-4lQ0M(long v) {
                    OnMove cropIntent$OnMove0 = new OnMove(v, null);
                    CropViewModel.this.sendIntent(cropIntent$OnMove0);
                }
            }, new p() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke-3MmeM6k(((i)object0).unbox-impl(), ((TouchDragPoint)object1));
                    return L.INSTANCE;
                }

                public final void invoke-3MmeM6k(long v, TouchDragPoint touchDragPoint0) {
                    A.checkNotNullParameter(touchDragPoint0, "touchPoint");
                    OnDrag cropIntent$OnDrag0 = new OnDrag(v, touchDragPoint0, null);
                    CropViewModel.this.sendIntent(cropIntent$OnDrag0);
                }
            }, new a() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    CropViewModel.this.sendIntent(FinishInteraction.INSTANCE);
                }
            }, null, new l() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((CropRatioType)object0));
                    return L.INSTANCE;
                }

                public final void invoke(CropRatioType cropRatioType0) {
                    A.checkNotNullParameter(cropRatioType0, "it");
                    ChangeCropRatio cropIntent$ChangeCropRatio0 = new ChangeCropRatio(cropRatioType0);
                    CropViewModel.this.sendIntent(cropIntent$ChangeCropRatio0);
                }
            }, 0.0f, new a() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    CropViewModel.this.sendIntent(Cancel.INSTANCE);
                }
            }, new a() {
                {
                    CropViewModel.this = cropViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    CropViewModel.this.sendIntent(Confirm.INSTANCE);
                }
            }, 0x140F5D, null);
        }
        if(cropIntent0 instanceof UpdatePhoto) {
            float f = MatrixTransformKt.getTransform(((UpdatePhoto)cropIntent0).getPhoto().getMatrix()).getRotateZ() % 90.0f;
            if(f > 45.0f) {
                f -= 90.0f;
            }
            else if(f < -45.0f) {
                f += 90.0f;
            }
            KDPhoto kDPhoto0 = ((UpdatePhoto)cropIntent0).getPhoto();
            KDPhoto kDPhoto1 = ((UpdatePhoto)cropIntent0).getPhoto();
            O.l l0 = O.l.Companion.getZero();
            O.l l1 = s.toRect-uvyYCjk(((UpdatePhoto)cropIntent0).getPhoto().getCropSize-NH-jbRc());
            return ((UpdatePhoto)cropIntent0).getPhoto().getMatrix().isIdentity() ? CropUiState.copy$default(cropUiState0, null, null, kDPhoto0, kDPhoto1, f, null, l0, null, l1, null, false, false, null, null, null, null, null, null, CropRatioType.Original, null, 1.0f, null, null, 0x6BF0A3, null) : CropUiState.copy$default(cropUiState0, null, null, kDPhoto0, kDPhoto1, f, null, l0, null, l1, null, false, false, null, null, null, null, null, null, CropRatioType.Free, null, 1.0f, null, null, 0x6BF0A3, null);
        }
        if(cropIntent0 instanceof UpdateContentBounds) {
            return CropUiState.copy$default(cropUiState0, null, null, null, null, 0.0f, null, ((UpdateContentBounds)cropIntent0).getBounds(), null, null, null, true, false, null, null, null, null, null, null, null, null, 0.0f, null, null, 0x7FFBBF, null);
        }
        if(cropIntent0 instanceof ChangeViewType) {
            if(((ChangeViewType)cropIntent0).getViewType() != CropViewType.Crop) {
                s = "rotate-tab";
            }
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "crop-tab", s, null, null, 12, null);
            return CropUiState.copy$default(cropUiState0, ((ChangeViewType)cropIntent0).getViewType(), null, null, null, 0.0f, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, 0.0f, null, null, 0x7FFFFE, null);
        }
        if(cropIntent0 instanceof Flip) {
            String s1 = ((Flip)cropIntent0).getFlipType() == FlipType.Horizontal ? "fliph" : "flipv";
            KDTracker.INSTANCE.clickEvent("crop-tab", "rotate", s1, "rotate");
            Matrix matrix0 = cropUiState0.getPhoto().getMatrix();
            long v = cropUiState0.getPhoto().getCropCenter-F1C5BW0();
            switch(WhenMappings.$EnumSwitchMapping$0[((Flip)cropIntent0).getFlipType().ordinal()]) {
                case 1: {
                    pair0 = t.to(-1.0f, 1.0f);
                    break;
                }
                case 2: {
                    pair0 = t.to(1.0f, -1.0f);
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            float f1 = ((Number)pair0.component1()).floatValue();
            float f2 = ((Number)pair0.component2()).floatValue();
            String s2 = i.toString-impl(v);
            Logger.INSTANCE.log("flip before " + f1 + " " + f2 + " " + s2 + " " + matrix0);
            matrix0.postScale(f1, f2, i.getX-impl(v), i.getY-impl(v));
            Logger.INSTANCE.log("flip after " + matrix0);
            float f3 = cropUiState0.getAngle();
            KDPhoto kDPhoto2 = KDPhoto.copy-2Ycw6ww$default(cropUiState0.getPhoto(), null, 0, null, 0L, false, 0, MatrixValuesKt.getMatrixValues(matrix0), 0L, null, 0.0f, null, null, null, null, 0x3FBF, null);
            return cropUiState0.getCropRatioType() == CropRatioType.Original ? CropUiState.copy$default(cropUiState0, null, null, kDPhoto2, null, -f3, null, null, null, null, null, false, false, null, null, null, null, null, null, CropRatioType.Free, null, 0.0f, null, null, 0x7BFFEB, null) : CropUiState.copy$default(cropUiState0, null, null, kDPhoto2, null, -f3, null, null, null, null, null, false, false, null, null, null, null, null, null, cropUiState0.getCropRatioType(), null, 0.0f, null, null, 0x7BFFEB, null);
        }
        if(cropIntent0 instanceof RotateAngle) {
            Matrix matrix1 = cropUiState0.getPhoto().getMatrix();
            long v1 = cropUiState0.getPhoto().getCropCenter-F1C5BW0();
            float f4 = cropUiState0.getAngle();
            float f5 = ((RotateAngle)cropIntent0).getAngle();
            String s3 = i.toString-impl(v1);
            Logger.INSTANCE.log("rotate before " + f4 + " " + f5 + " " + s3 + " " + matrix1);
            matrix1.postRotate(((RotateAngle)cropIntent0).getAngle() - f4, i.getX-impl(v1), i.getY-impl(v1));
            Logger.INSTANCE.log("rotate after " + matrix1);
            long v2 = cropUiState0.getCropRect().getCenter-F1C5BW0();
            O.l l2 = RectExtensionKt.mapRect(MatrixExtensionKt.invert(matrix1), cropUiState0.getCropRect());
            O.l l3 = cropUiState0.getPhoto().getImageRect();
            Matrix matrix2 = this.cropGestureController.adjustScaleIntoImage-YqVAtuI(matrix1, v2, l2, l3, cropUiState0.getManualScale());
            float f6 = ((RotateAngle)cropIntent0).getAngle();
            KDPhoto kDPhoto3 = KDPhoto.copy-2Ycw6ww$default(cropUiState0.getPhoto(), null, 0, null, 0L, false, 0, MatrixValuesKt.getMatrixValues(matrix2), 0L, null, 0.0f, null, null, null, null, 0x3FBF, null);
            return cropUiState0.getCropRatioType() == CropRatioType.Original ? CropUiState.copy$default(cropUiState0, null, null, kDPhoto3, null, f6, null, null, null, null, null, false, false, null, null, null, null, null, null, CropRatioType.Free, null, 0.0f, null, null, 0x7BFFEB, null) : CropUiState.copy$default(cropUiState0, null, null, kDPhoto3, null, f6, null, null, null, null, null, false, false, null, null, null, null, null, null, cropUiState0.getCropRatioType(), null, 0.0f, null, null, 0x7BFFEB, null);
        }
        if(cropIntent0 instanceof RotateDirect) {
            KDTracker.INSTANCE.clickEvent("crop-tab", "rotate", "rotate90", "rotate");
            KDPhoto kDPhoto4 = cropUiState0.getPhoto();
            Matrix matrix3 = kDPhoto4.getMatrix();
            Logger logger0 = Logger.INSTANCE;
            logger0.log("rotate direct before " + matrix3);
            switch(WhenMappings.$EnumSwitchMapping$1[((RotateDirect)cropIntent0).getRotateType().ordinal()]) {
                case 1: {
                    matrix3.postRotate(90.0f);
                    matrix3.postTranslate(r.getHeight-impl(kDPhoto4.getCropSize-NH-jbRc()), 0.0f);
                    break;
                }
                case 2: {
                    matrix3.postRotate(-90.0f);
                    matrix3.postTranslate(0.0f, r.getWidth-impl(kDPhoto4.getCropSize-NH-jbRc()));
                }
            }
            logger0.log("rotate direct after " + matrix3);
            long v3 = SizeExtensionKt.reverse-uvyYCjk(cropUiState0.getPhoto().getCropSize-NH-jbRc());
            KDPhoto kDPhoto5 = KDPhoto.copy-2Ycw6ww$default(cropUiState0.getPhoto(), null, 0, null, 0L, false, 0, MatrixValuesKt.getMatrixValues(matrix3), v3, null, 0.0f, null, null, null, null, 0x3F3F, null);
            O.l l4 = s.toRect-uvyYCjk(v3);
            return cropUiState0.getCropRatioType() == CropRatioType.Original ? CropUiState.copy$default(cropUiState0, null, null, kDPhoto5, null, 0.0f, null, null, null, l4, null, false, false, null, null, null, null, null, null, CropRatioType.Free, null, 0.0f, null, null, 0x7BFEFB, null) : CropUiState.copy$default(cropUiState0, null, null, kDPhoto5, null, 0.0f, null, null, null, l4, null, false, false, null, null, null, null, null, null, cropUiState0.getCropRatioType(), null, 0.0f, null, null, 0x7BFEFB, null);
        }
        if(cropIntent0 instanceof ChangeCropRatio) {
            this.ratioTrackerClickEvent(((ChangeCropRatio)cropIntent0).getCropRatioType());
            switch(WhenMappings.$EnumSwitchMapping$2[((ChangeCropRatio)cropIntent0).getCropRatioType().ordinal()]) {
                case 1: {
                    return CropUiState.copy$default(cropUiState0, null, null, null, null, 0.0f, null, null, null, null, null, false, false, null, null, null, null, null, null, ((ChangeCropRatio)cropIntent0).getCropRatioType(), null, 0.0f, null, null, 0x7BFFFF, null);
                }
                case 2: {
                    return CropUiState.copy$default(cropUiState0, null, null, KDPhoto.copy-2Ycw6ww$default(cropUiState0.getPhoto(), null, 0, null, 0L, false, 0, MatrixValues.constructor-impl$default(null, 1, null), B.toSize-ozmzZPI(cropUiState0.getPhoto().getBitmapSize-YbymL2g()), null, 0.0f, null, null, null, null, 0x3F3F, null), null, 0.0f, null, null, null, s.toRect-uvyYCjk(B.toSize-ozmzZPI(cropUiState0.getPhoto().getBitmapSize-YbymL2g())), null, false, false, null, null, null, null, null, null, ((ChangeCropRatio)cropIntent0).getCropRatioType(), null, 1.0f, null, null, 0x6BFEEB, null);
                }
                default: {
                    O.l l5 = RectExtensionKt.mapRect(cropUiState0.getDisplayInverseMatrix(), cropUiState0.getContentBounds());
                    float f7 = ((ChangeCropRatio)cropIntent0).getCropRatioType().getRatioX();
                    float f8 = ((ChangeCropRatio)cropIntent0).getCropRatioType().getRatioY();
                    O.l l6 = this.cropGestureController.getRatioAdjustedRect(TouchCenterPoint.Center, l5, f7, f8);
                    this.sendIntent(FinishInteraction.INSTANCE);
                    return CropUiState.copy$default(cropUiState0, null, null, null, null, 0.0f, null, null, null, l6, null, false, false, null, null, null, null, null, null, ((ChangeCropRatio)cropIntent0).getCropRatioType(), null, 0.0f, null, null, 0x7BFEFF, null);
                }
            }
        }
        if(cropIntent0 instanceof OnMove) {
            long v4 = OffsetExtensionKt.mapVector-Uv8p0NA(cropUiState0.getDisplayInverseMatrix(), ((OnMove)cropIntent0).getOffset-F1C5BW0());
            if(A.areEqual(this.cropGestureController.getDraggingRect(), O.l.Companion.getZero())) {
                this.cropGestureController.startDrag-viCIZxY(cropUiState0.getPhoto().getBitmapSize-YbymL2g(), cropUiState0.getCropRect());
            }
            long v5 = OffsetExtensionKt.mapVector-Uv8p0NA(MatrixExtensionKt.invert(cropUiState0.getPhoto().getMatrix()), v4);
            O.l l7 = RectExtensionKt.mapRect(MatrixExtensionKt.invert(cropUiState0.getPhoto().getMatrix()), cropUiState0.getCropRect());
            O.l l8 = cropUiState0.getPhoto().getImageRect();
            long v6 = this.cropGestureController.getMovableOffset-qto3Fdw(v5, l7, l8);
            long v7 = OffsetExtensionKt.mapVector-Uv8p0NA(cropUiState0.getPhoto().getMatrix(), v6);
            return CropUiState.copy$default(cropUiState0, null, null, KDPhoto.copy-2Ycw6ww$default(cropUiState0.getPhoto(), null, 0, null, 0L, false, 0, MatrixValuesKt.getMatrixValues(MatrixExtensionKt.buildMatrix(cropUiState0.getPhoto().getMatrix(), new l(i.getY-impl(v7)) {
                final float $x;
                final float $y;

                {
                    this.$x = f;
                    this.$y = f1;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Matrix)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Matrix matrix0) {
                    A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                    matrix0.postTranslate(this.$x, this.$y);
                }
            })), 0L, null, 0.0f, null, null, null, null, 0x3FBF, null), null, 0.0f, null, null, null, null, null, false, true, null, null, null, null, null, null, null, null, MatrixTransformKt.getTransform(cropUiState0.getPhoto().getMatrix()).getScaleX(), null, null, 0x6FF7FB, null);
        }
        if(cropIntent0 instanceof OnDrag) {
            long v8 = OffsetExtensionKt.mapVector-Uv8p0NA(cropUiState0.getDisplayInverseMatrix(), ((OnDrag)cropIntent0).getOffset-F1C5BW0());
            if(A.areEqual(this.cropGestureController.getDraggingRect(), O.l.Companion.getZero())) {
                this.cropGestureController.startDrag-viCIZxY(cropUiState0.getPhoto().getBitmapSize-YbymL2g(), cropUiState0.getCropRect());
            }
            TouchDragPoint touchDragPoint0 = ((OnDrag)cropIntent0).getTouchPoint();
            float f9 = MatrixTransformKt.getTransform(cropUiState0.getPhoto().getMatrix()).getRotateZ();
            RectVertex rectVertex0 = RectVertexKt.mapVertex(cropUiState0.getPhoto().getMatrix(), RectVertexKt.toVertex(cropUiState0.getPhoto().getImageRect()));
            Pair pair1 = this.cropGestureController.drag-YqVAtuI(touchDragPoint0, v8, cropUiState0.getCropRatioType(), f9, rectVertex0);
            Object object0 = pair1.component1();
            Object object1 = pair1.component2();
            return cropUiState0.getCropRatioType() == CropRatioType.Original ? CropUiState.copy$default(cropUiState0, null, null, null, null, 0.0f, null, null, null, ((O.l)object0), ((O.l)object1), false, true, null, null, null, null, null, null, CropRatioType.Free, null, 0.0f, null, null, 0x7BF4FF, null) : CropUiState.copy$default(cropUiState0, null, null, null, null, 0.0f, null, null, null, ((O.l)object0), ((O.l)object1), false, true, null, null, null, null, null, null, cropUiState0.getCropRatioType(), null, 0.0f, null, null, 0x7BF4FF, null);
        }
        if(A.areEqual(cropIntent0, FinishInteraction.INSTANCE)) {
            KDPhoto kDPhoto6 = cropUiState0.getPhoto();
            Matrix matrix4 = MatrixExtensionKt.buildMatrix$default(null, new l(cropUiState0) {
                final CropUiState $current;
                final KDPhoto $photo;

                {
                    this.$photo = kDPhoto0;
                    this.$current = cropUiState0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Matrix)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Matrix matrix0) {
                    A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                    float f = Math.abs(MatrixTransformKt.getTransform(MatrixExtensionKt.invert(this.$photo.getMatrix())).getScaleX());
                    matrix0.postScale(f, f, i.getX-impl(this.$current.getCropRect().getCenter-F1C5BW0()), i.getY-impl(this.$current.getCropRect().getCenter-F1C5BW0()));
                }
            }, 1, null);
            O.l l9 = RectExtensionKt.mapRect(matrix4, cropUiState0.getCropRect());
            Pair pair2 = t.to(this.cropGestureController.adjustMinSize(l9), MatrixExtensionKt.buildMatrix(kDPhoto6.getMatrix(), new l() {
                final Matrix $removeScaleMatrix;

                {
                    this.$removeScaleMatrix = matrix0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Matrix)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Matrix matrix0) {
                    A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                    matrix0.postConcat(this.$removeScaleMatrix);
                }
            }));
            Object object2 = pair2.component1();
            O.l l10 = kDPhoto6.getImageRect();
            Matrix matrix5 = this.cropGestureController.fitMatrixIntoImage(((Matrix)pair2.component2()), ((O.l)object2), l10);
            this.cropGestureController.endInteraction();
            long v9 = ((O.l)object2).getSize-NH-jbRc();
            KDPhoto kDPhoto7 = KDPhoto.copy-2Ycw6ww$default(kDPhoto6, null, 0, null, 0L, false, 0, MatrixValuesKt.getMatrixValues(matrix5), v9, null, 0.0f, null, null, null, null, 0x3F3F, null);
            float f10 = MatrixTransformKt.getTransform(matrix5).getScaleX();
            return CropUiState.copy$default(cropUiState0, null, null, kDPhoto7, null, 0.0f, null, null, null, s.toRect-uvyYCjk(((O.l)object2).getSize-NH-jbRc()), null, false, false, null, null, null, null, null, null, null, null, f10, null, null, 0x6FF4FB, null);
        }
        if(cropIntent0 instanceof ZoomInOut) {
            long v10 = cropUiState0.getCropRect().getCenter-F1C5BW0();
            Matrix matrix6 = cropUiState0.getPhoto().getMatrix();
            matrix6.postScale(((ZoomInOut)cropIntent0).getZoom(), ((ZoomInOut)cropIntent0).getZoom(), i.getX-impl(v10), i.getY-impl(v10));
            KDPhoto kDPhoto8 = KDPhoto.copy-2Ycw6ww$default(cropUiState0.getPhoto(), null, 0, null, 0L, false, 0, MatrixValuesKt.getMatrixValues(matrix6), 0L, null, 0.0f, null, null, null, null, 0x3FBF, null);
            return cropUiState0.getCropRatioType() == CropRatioType.Original ? CropUiState.copy$default(cropUiState0, null, null, kDPhoto8, null, 0.0f, null, null, null, null, null, false, false, null, null, null, null, null, null, CropRatioType.Free, null, 0.0f, null, null, 0x7BFFFB, null) : CropUiState.copy$default(cropUiState0, null, null, kDPhoto8, null, 0.0f, null, null, null, null, null, false, false, null, null, null, null, null, null, cropUiState0.getCropRatioType(), null, 0.0f, null, null, 0x7BFFFB, null);
        }
        if(!A.areEqual(cropIntent0, ZoomReset.INSTANCE)) {
            if(A.areEqual(cropIntent0, Cancel.INSTANCE)) {
                this.cancel(this, cropUiState0.getChanged());
                return cropUiState0;
            }
            if(!A.areEqual(cropIntent0, Confirm.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            this.sendEvent(new UpdateConfirm(cropUiState0.getPhoto()));
            this.sendEvent(new Go(Destination.HOME));
            return cropUiState0;
        }
        return cropUiState0;
    }

    @Override  // com.kakao.kandinsky.base.KDMviViewModel
    public Object handleIntent(Object object0, Object object1) {
        return this.handleIntent(((CropUiState)object0), ((CropIntent)object1));
    }

    private final void ratioTrackerClickEvent(CropRatioType cropRatioType0) {
        String s;
        switch(WhenMappings.$EnumSwitchMapping$2[cropRatioType0.ordinal()]) {
            case 1: {
                s = "free";
                break;
            }
            case 2: {
                s = "original";
                break;
            }
            default: {
                s = cropRatioType0.getRatioX() + ":" + cropRatioType0.getRatioY();
            }
        }
        KDTracker.INSTANCE.clickEvent("crop-tab", "ratio", s, "setratio");
    }
}

