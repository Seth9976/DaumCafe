package com.kakao.kandinsky.mosaic;

import O.i;
import O.j;
import O.l;
import O.r;
import O.s;
import U7.a;
import android.graphics.Matrix.ScaleToFit;
import android.graphics.Matrix;
import com.kakao.kandinsky.base.KDMviViewModel;
import com.kakao.kandinsky.core.kdphoto.Blur.Type;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.core.kdphoto.Decoration.Absolute;
import com.kakao.kandinsky.core.kdphoto.Decoration;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.KDPhotoKt;
import com.kakao.kandinsky.core.kdphoto.Mosaic;
import com.kakao.kandinsky.decoration.DecorationControllerInterface.DefaultImpls;
import com.kakao.kandinsky.decoration.DecorationControllerInterface;
import com.kakao.kandinsky.designsystem.util.MatrixTransformKt;
import com.kakao.kandinsky.designsystem.util.OffsetExtensionKt;
import com.kakao.kandinsky.designsystem.util.RectExtensionKt;
import com.kakao.kandinsky.designsystem.util.Transform;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.Cancel;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.ChangeBlurType;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.ChangeIntensity;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.ChangeMosaicType;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.ChangeViewType;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.ClearMosaic;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.ClickEmptyArea;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.DeleteSelectedBlur;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.DeleteSelectedMosaic;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.Init;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.MoveSelectBlur;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.MoveSelectMosaic;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.ScaleNRotateSelectBlur;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.ScaleNRotateSelectMosaic;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.SelectMosaic;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.UpdateContentBounds;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent.UpdatePhoto;
import com.kakao.kandinsky.mosaic.contract.MosaicIntent;
import com.kakao.kandinsky.mosaic.contract.MosaicUiState;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import com.kakao.kandinsky.utils.MatrixValues;
import com.kakao.kandinsky.utils.MatrixValuesKt;
import com.kakao.kdtracker.KDTracker;
import g0.B;
import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.t;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\u0004\b\u0007\u0010\bJ>\u0010\u0013\u001A\u000E\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\n\u001A\u00020\t2\u0006\u0010\u000B\u001A\u00020\t2\u0006\u0010\r\u001A\u00020\f2\u0006\u0010\u000F\u001A\u00020\u000EH\u0002\u00F8\u0001\u0000\u00A2\u0006\u0004\b\u0011\u0010\u0012J:\u0010\u001C\u001A\u00020\u00192\u0006\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u0018\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\fH\u0002\u00F8\u0001\u0000\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\"\u0010!\u001A\u00020\u000E2\u0006\u0010\u001D\u001A\u00020\t2\u0006\u0010\u001E\u001A\u00020\u000EH\u0002\u00F8\u0001\u0000\u00A2\u0006\u0004\b\u001F\u0010 J:\u0010&\u001A\u00020#2\u0006\u0010\u0015\u001A\u00020\"2\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\u001E\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\fH\u0002\u00F8\u0001\u0000\u00A2\u0006\u0004\b$\u0010%J\"\u0010,\u001A\u00020\u000E2\u0006\u0010\'\u001A\u00020\u000E2\u0006\u0010)\u001A\u00020(H\u0002\u00F8\u0001\u0000\u00A2\u0006\u0004\b*\u0010+J\"\u00102\u001A\u00020\f2\u0006\u0010-\u001A\u00020\f2\u0006\u0010/\u001A\u00020.H\u0002\u00F8\u0001\u0000\u00A2\u0006\u0004\b0\u00101J\u001F\u00105\u001A\u00020\u00022\u0006\u00103\u001A\u00020\u00022\u0006\u00104\u001A\u00020\u0003H\u0014\u00A2\u0006\u0004\b5\u00106R\u0017\u0010\u0006\u001A\u00020\u00058\u0006\u00A2\u0006\f\n\u0004\b\u0006\u00107\u001A\u0004\b8\u00109R\u001D\u0010<\u001A\b\u0012\u0004\u0012\u00020;0:8\u0006\u00A2\u0006\f\n\u0004\b<\u0010=\u001A\u0004\b>\u0010?\u0082\u0002\u0007\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006@"}, d2 = {"Lcom/kakao/kandinsky/mosaic/MosaicViewModel;", "Lcom/kakao/kandinsky/base/KDMviViewModel;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicUiState;", "Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;", "Lcom/kakao/kandinsky/base/contract/KDEvent;", "Lcom/kakao/kandinsky/mosaic/MosaicAndBlurBitmapLoader;", "bitmapLoader", "<init>", "(Lcom/kakao/kandinsky/mosaic/MosaicAndBlurBitmapLoader;)V", "", "translateX", "translateY", "Landroid/graphics/Matrix;", "matrix", "LO/r;", "size", "Lkotlin/Pair;", "adjustScaleNRotate-Ug5Nnss", "(FFLandroid/graphics/Matrix;J)Lkotlin/Pair;", "adjustScaleNRotate", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;", "type", "", "no", "blockSizeRatio", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "createMosaic-M3cbxlo", "(Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;IJJLandroid/graphics/Matrix;)Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "createMosaic", "intensity", "displaySize", "getMosaicBlockSizeRatio-80AKUuM", "(FJ)J", "getMosaicBlockSizeRatio", "Lcom/kakao/kandinsky/core/kdphoto/Blur$Type;", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "createBlur-M3cbxlo", "(Lcom/kakao/kandinsky/core/kdphoto/Blur$Type;IJJLandroid/graphics/Matrix;)Lcom/kakao/kandinsky/core/kdphoto/Blur;", "createBlur", "bitmapSize", "LO/l;", "contentBounds", "calculateDisplaySize-CCJPi90", "(JLO/l;)J", "calculateDisplaySize", "photoMatrix", "LO/i;", "target", "getTargetMatrix-Uv8p0NA", "(Landroid/graphics/Matrix;J)Landroid/graphics/Matrix;", "getTargetMatrix", "current", "intent", "handleIntent", "(Lcom/kakao/kandinsky/mosaic/contract/MosaicUiState;Lcom/kakao/kandinsky/mosaic/contract/MosaicIntent;)Lcom/kakao/kandinsky/mosaic/contract/MosaicUiState;", "Lcom/kakao/kandinsky/mosaic/MosaicAndBlurBitmapLoader;", "getBitmapLoader", "()Lcom/kakao/kandinsky/mosaic/MosaicAndBlurBitmapLoader;", "Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration;", "controller", "Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "getController", "()Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MosaicViewModel extends KDMviViewModel {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[ViewType.values().length];
            try {
                arr_v[ViewType.Mosaic.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[ViewType.Blur.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final int $stable;
    private final MosaicAndBlurBitmapLoader bitmapLoader;
    private final DecorationControllerInterface controller;

    public MosaicViewModel(MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0) {
        A.checkNotNullParameter(mosaicAndBlurBitmapLoader0, "bitmapLoader");
        super(new MosaicUiState(null, null, null, null, null, null, null, null, null, null, null, null, null, 0x1FFF, null));
        this.bitmapLoader = mosaicAndBlurBitmapLoader0;
        this.controller = new DecorationControllerInterface() {
            {
                MosaicViewModel.this = mosaicViewModel0;
                super();
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public boolean isInDisplayRect-v05aCt0(long v, l l0, Matrix matrix0, long v1) {
                return DefaultImpls.isInDisplayRect-v05aCt0(this, v, l0, matrix0, v1);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onClickEmptyArea-k-4lQ0M(long v) {
                ClickEmptyArea mosaicIntent$ClickEmptyArea0 = new ClickEmptyArea(v, null);
                MosaicViewModel.this.sendIntent(mosaicIntent$ClickEmptyArea0);
            }

            public void onDelete(Decoration decoration0) {
                A.checkNotNullParameter(decoration0, "decoration");
                if(decoration0 instanceof Mosaic) {
                    DeleteSelectedMosaic mosaicIntent$DeleteSelectedMosaic0 = new DeleteSelectedMosaic(((Mosaic)decoration0));
                    MosaicViewModel.this.sendIntent(mosaicIntent$DeleteSelectedMosaic0);
                    return;
                }
                if(decoration0 instanceof Blur) {
                    DeleteSelectedBlur mosaicIntent$DeleteSelectedBlur0 = new DeleteSelectedBlur(((Blur)decoration0));
                    MosaicViewModel.this.sendIntent(mosaicIntent$DeleteSelectedBlur0);
                }
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onDelete(Object object0) {
                this.onDelete(((Decoration)object0));
            }

            public void onDrag-Uv8p0NA(Decoration decoration0, long v) {
                A.checkNotNullParameter(decoration0, "decoration");
                if(decoration0 instanceof Mosaic) {
                    MoveSelectMosaic mosaicIntent$MoveSelectMosaic0 = new MoveSelectMosaic(((Mosaic)decoration0), v, null);
                    MosaicViewModel.this.sendIntent(mosaicIntent$MoveSelectMosaic0);
                    return;
                }
                if(decoration0 instanceof Blur) {
                    MoveSelectBlur mosaicIntent$MoveSelectBlur0 = new MoveSelectBlur(((Blur)decoration0), v, null);
                    MosaicViewModel.this.sendIntent(mosaicIntent$MoveSelectBlur0);
                }
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onDrag-Uv8p0NA(Object object0, long v) {
                this.onDrag-Uv8p0NA(((Decoration)object0), v);
            }

            public void onOutOfImage(Decoration decoration0) {
                A.checkNotNullParameter(decoration0, "decoration");
                this.onDelete(decoration0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onOutOfImage(Object object0) {
                this.onOutOfImage(((Decoration)object0));
            }

            public void onPress(Decoration decoration0) {
                if(decoration0 instanceof Mosaic) {
                    SelectMosaic mosaicIntent$SelectMosaic0 = new SelectMosaic(((Mosaic)decoration0));
                    MosaicViewModel.this.sendIntent(mosaicIntent$SelectMosaic0);
                }
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onPress(Object object0) {
                this.onPress(((Decoration)object0));
            }

            public void onScaleAndRotate-12SF9DM(Decoration decoration0, long v, Matrix matrix0) {
                A.checkNotNullParameter(decoration0, "decoration");
                A.checkNotNullParameter(matrix0, "matrix");
                if(decoration0 instanceof Mosaic) {
                    ScaleNRotateSelectMosaic mosaicIntent$ScaleNRotateSelectMosaic0 = new ScaleNRotateSelectMosaic(((Mosaic)decoration0), v, matrix0, null);
                    MosaicViewModel.this.sendIntent(mosaicIntent$ScaleNRotateSelectMosaic0);
                    return;
                }
                if(decoration0 instanceof Blur) {
                    ScaleNRotateSelectBlur mosaicIntent$ScaleNRotateSelectBlur0 = new ScaleNRotateSelectBlur(((Blur)decoration0), v, matrix0, null);
                    MosaicViewModel.this.sendIntent(mosaicIntent$ScaleNRotateSelectBlur0);
                }
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onScaleAndRotate-12SF9DM(Object object0, long v, Matrix matrix0) {
                this.onScaleAndRotate-12SF9DM(((Decoration)object0), v, matrix0);
            }

            public void onTap(Decoration decoration0) {
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onTap(Object object0) {
                this.onTap(((Decoration)object0));
            }
        };
    }

    private final Pair adjustScaleNRotate-Ug5Nnss(float f, float f1, Matrix matrix0, long v) {
        long v1 = s.Size(i.getDistance-impl(OffsetExtensionKt.mapVector-Uv8p0NA(matrix0, j.Offset(r.getWidth-impl(v), 0.0f))), i.getDistance-impl(OffsetExtensionKt.mapVector-Uv8p0NA(matrix0, j.Offset(0.0f, r.getHeight-impl(v)))));
        Transform transform0 = MatrixTransformKt.getTransform(matrix0);
        r r0 = r.box-impl(v1);
        float f2 = Float.compare(transform0.getScaleX(), 0.0f) >= 0 ? 1.0f : -1.0f;
        return transform0.getScaleY() < 0.0f ? t.to(r0, Transform.copy$default(transform0, f, f1, 0.0f, f2, -1.0f, 4, null).getMatrix()) : t.to(r0, Transform.copy$default(transform0, f, f1, 0.0f, f2, 1.0f, 4, null).getMatrix());
    }

    private final long calculateDisplaySize-CCJPi90(long v, l l0) {
        l l1 = s.toRect-uvyYCjk(v);
        Matrix matrix0 = new Matrix();
        RectExtensionKt.setRectToRect(matrix0, l1, l0, Matrix.ScaleToFit.CENTER);
        return RectExtensionKt.mapRect(matrix0, l1).getSize-NH-jbRc();
    }

    private final Blur createBlur-M3cbxlo(Type blur$Type0, int v, long v1, long v2, Matrix matrix0) {
        float f = Math.min(r.getWidth-impl(v1), r.getHeight-impl(v1));
        return new Blur(v, MatrixValuesKt.getMatrixValues(matrix0), s.Size(f * 0.2f, f * 0.2f), 0.0f, blur$Type0, s.Size(1.0f / r.getWidth-impl(v2), 1.0f / r.getHeight-impl(v2)), 8, null);
    }

    private final Mosaic createMosaic-M3cbxlo(com.kakao.kandinsky.core.kdphoto.Mosaic.Type mosaic$Type0, int v, long v1, long v2, Matrix matrix0) {
        float f = Math.min(r.getWidth-impl(v1), r.getHeight-impl(v1));
        return new Mosaic(v, MatrixValuesKt.getMatrixValues(matrix0), s.Size(f * 0.2f, f * 0.2f), 0.0f, mosaic$Type0, v2, 8, null);
    }

    public final MosaicAndBlurBitmapLoader getBitmapLoader() {
        return this.bitmapLoader;
    }

    public final DecorationControllerInterface getController() {
        return this.controller;
    }

    private final long getMosaicBlockSizeRatio-80AKUuM(float f, long v) {
        float f1 = 1.0f / (0.46f - (100.0f * (f / 2.0f + 0.5f) - 1.0f) / 99.0f * 0.45f + 0.01f);
        return s.Size(f1 / r.getWidth-impl(v), f1 / r.getHeight-impl(v));
    }

    private final Matrix getTargetMatrix-Uv8p0NA(Matrix matrix0, long v) {
        Matrix matrix1 = MatrixExtensionKt.invert(matrix0);
        long v1 = OffsetExtensionKt.mapOffset-Uv8p0NA(matrix1, v);
        long v2 = OffsetExtensionKt.getTransition(matrix1);
        matrix1.postTranslate(i.getX-impl(v1) - i.getX-impl(v2), i.getY-impl(v1) - i.getY-impl(v2));
        return matrix1;
    }

    public MosaicUiState handleIntent(MosaicUiState mosaicUiState0, MosaicIntent mosaicIntent0) {
        Absolute decoration$Absolute0;
        Mosaic mosaic0 = null;
        A.checkNotNullParameter(mosaicUiState0, "current");
        A.checkNotNullParameter(mosaicIntent0, "intent");
        if(A.areEqual(mosaicIntent0, Init.INSTANCE)) {
            return MosaicUiState.copy$default(mosaicUiState0, null, new U7.l() {
                {
                    MosaicViewModel.this = mosaicViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((ViewType)object0));
                    return L.INSTANCE;
                }

                public final void invoke(ViewType viewType0) {
                    A.checkNotNullParameter(viewType0, "it");
                    ChangeViewType mosaicIntent$ChangeViewType0 = new ChangeViewType(viewType0);
                    MosaicViewModel.this.sendIntent(mosaicIntent$ChangeViewType0);
                }
            }, null, null, null, null, null, null, new U7.l() {
                {
                    MosaicViewModel.this = mosaicViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((l)object0));
                    return L.INSTANCE;
                }

                public final void invoke(l l0) {
                    A.checkNotNullParameter(l0, "it");
                    UpdateContentBounds mosaicIntent$UpdateContentBounds0 = new UpdateContentBounds(l0);
                    MosaicViewModel.this.sendIntent(mosaicIntent$UpdateContentBounds0);
                }
            }, new U7.l() {
                {
                    MosaicViewModel.this = mosaicViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Number)object0).floatValue());
                    return L.INSTANCE;
                }

                public final void invoke(float f) {
                    ChangeIntensity mosaicIntent$ChangeIntensity0 = new ChangeIntensity(f / 100.0f);
                    MosaicViewModel.this.sendIntent(mosaicIntent$ChangeIntensity0);
                }
            }, new U7.l() {
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
                public final class com.kakao.kandinsky.mosaic.MosaicViewModel.handleIntent.4.WhenMappings {
                    public static final int[] $EnumSwitchMapping$0;

                    static {
                        int[] arr_v = new int[MosaicMenu.values().length];
                        try {
                            arr_v[MosaicMenu.Circle.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v[MosaicMenu.Rectangle.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v[MosaicMenu.Clear.ordinal()] = 3;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        com.kakao.kandinsky.mosaic.MosaicViewModel.handleIntent.4.WhenMappings.$EnumSwitchMapping$0 = arr_v;
                    }
                }

                {
                    MosaicViewModel.this = mosaicViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((MosaicMenu)object0));
                    return L.INSTANCE;
                }

                public final void invoke(MosaicMenu mosaicMenu0) {
                    ChangeMosaicType mosaicIntent$ChangeMosaicType0;
                    A.checkNotNullParameter(mosaicMenu0, "it");
                    MosaicViewModel mosaicViewModel0 = MosaicViewModel.this;
                    switch(com.kakao.kandinsky.mosaic.MosaicViewModel.handleIntent.4.WhenMappings.$EnumSwitchMapping$0[mosaicMenu0.ordinal()]) {
                        case 1: {
                            mosaicIntent$ChangeMosaicType0 = new ChangeMosaicType(com.kakao.kandinsky.core.kdphoto.Mosaic.Type.Circle);
                            break;
                        }
                        case 2: {
                            mosaicIntent$ChangeMosaicType0 = new ChangeMosaicType(com.kakao.kandinsky.core.kdphoto.Mosaic.Type.Rectangle);
                            break;
                        }
                        case 3: {
                            mosaicIntent$ChangeMosaicType0 = ClearMosaic.INSTANCE;
                            break;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    mosaicViewModel0.sendIntent(mosaicIntent$ChangeMosaicType0);
                }
            }, new U7.l() {
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
                public final class com.kakao.kandinsky.mosaic.MosaicViewModel.handleIntent.5.WhenMappings {
                    public static final int[] $EnumSwitchMapping$0;

                    static {
                        int[] arr_v = new int[BlurMenu.values().length];
                        try {
                            arr_v[BlurMenu.Circle.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        try {
                            arr_v[BlurMenu.Rectangle.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError unused_ex) {
                        }
                        com.kakao.kandinsky.mosaic.MosaicViewModel.handleIntent.5.WhenMappings.$EnumSwitchMapping$0 = arr_v;
                    }
                }

                {
                    MosaicViewModel.this = mosaicViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((BlurMenu)object0));
                    return L.INSTANCE;
                }

                public final void invoke(BlurMenu blurMenu0) {
                    ChangeBlurType mosaicIntent$ChangeBlurType0;
                    A.checkNotNullParameter(blurMenu0, "it");
                    MosaicViewModel mosaicViewModel0 = MosaicViewModel.this;
                    switch(com.kakao.kandinsky.mosaic.MosaicViewModel.handleIntent.5.WhenMappings.$EnumSwitchMapping$0[blurMenu0.ordinal()]) {
                        case 1: {
                            mosaicIntent$ChangeBlurType0 = new ChangeBlurType(Type.Circle);
                            break;
                        }
                        case 2: {
                            mosaicIntent$ChangeBlurType0 = new ChangeBlurType(Type.Rectangle);
                            break;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    mosaicViewModel0.sendIntent(mosaicIntent$ChangeBlurType0);
                }
            }, new a() {
                {
                    MosaicViewModel.this = mosaicViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    MosaicViewModel.this.sendIntent(Cancel.INSTANCE);
                }
            }, 0xFD, null);
        }
        if(mosaicIntent0 instanceof UpdatePhoto) {
            return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, null, ((UpdatePhoto)mosaicIntent0).getPhoto(), ((UpdatePhoto)mosaicIntent0).getPhoto(), null, null, null, null, null, null, 0x1F9F, null);
        }
        if(mosaicIntent0 instanceof UpdateContentBounds) {
            return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, null, null, null, ((UpdateContentBounds)mosaicIntent0).getBounds(), null, null, null, null, null, 0x1F7F, null);
        }
        if(mosaicIntent0 instanceof ChangeViewType) {
            String s = ((ChangeViewType)mosaicIntent0).getViewType() == ViewType.Mosaic ? "mosaic-tab" : "blur-tab";
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "mosaicblur-tab", s, null, null, 12, null);
            switch(WhenMappings.$EnumSwitchMapping$0[((ChangeViewType)mosaicIntent0).getViewType().ordinal()]) {
                case 1: {
                    Object object0 = null;
                    D8.l l0 = mosaicUiState0.getPhoto().getDecorationList();
                    ListIterator listIterator0 = l0.listIterator(l0.size());
                    while(listIterator0.hasPrevious()) {
                        Object object1 = listIterator0.previous();
                        if(((Absolute)object1) instanceof Mosaic) {
                            object0 = object1;
                            break;
                        }
                    }
                    decoration$Absolute0 = (Absolute)object0;
                    break;
                }
                case 2: {
                    Object object2 = null;
                    D8.l l1 = mosaicUiState0.getPhoto().getDecorationList();
                    ListIterator listIterator1 = l1.listIterator(l1.size());
                    while(listIterator1.hasPrevious()) {
                        Object object3 = listIterator1.previous();
                        if(((Absolute)object3) instanceof Blur) {
                            object2 = object3;
                            break;
                        }
                    }
                    decoration$Absolute0 = (Absolute)object2;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            KDPhoto kDPhoto0 = KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), (decoration$Absolute0 == null ? null : decoration$Absolute0.getNo()), decoration$Absolute0);
            return decoration$Absolute0 == null ? MosaicUiState.copy$default(mosaicUiState0, ((ChangeViewType)mosaicIntent0).getViewType(), null, null, null, null, kDPhoto0, null, null, null, null, null, null, null, 0x1FCE, null) : MosaicUiState.copy$default(mosaicUiState0, ((ChangeViewType)mosaicIntent0).getViewType(), null, null, null, decoration$Absolute0.getNo(), kDPhoto0, null, null, null, null, null, null, null, 0x1FCE, null);
        }
        if(mosaicIntent0 instanceof ChangeMosaicType) {
            Absolute decoration$Absolute1 = mosaicUiState0.getSelectedItem();
            if(decoration$Absolute1 instanceof Mosaic) {
                mosaic0 = (Mosaic)decoration$Absolute1;
            }
            String s1 = ViewTypeTrackerKt.getTypeTrackerLayer(((ChangeMosaicType)mosaicIntent0).getType().name());
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "mosaic-tab", s1, null, null, 12, null);
            if(mosaic0 != null) {
                Mosaic mosaic1 = Mosaic.copy-lcW1YYU$default(mosaic0, 0, null, 0L, 0.0f, ((ChangeMosaicType)mosaicIntent0).getType(), 0L, 0x2F, null);
                return MosaicUiState.copy$default(mosaicUiState0, null, null, ((ChangeMosaicType)mosaicIntent0).getType(), null, null, KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), mosaic1.getNo(), mosaic1), null, null, null, null, null, null, null, 0x1FDB, null);
            }
            return MosaicUiState.copy$default(mosaicUiState0, null, null, ((ChangeMosaicType)mosaicIntent0).getType(), null, null, null, null, null, null, null, null, null, null, 0x1FFB, null);
        }
        if(mosaicIntent0 instanceof ChangeBlurType) {
            Absolute decoration$Absolute2 = mosaicUiState0.getSelectedItem();
            if(decoration$Absolute2 instanceof Blur) {
                mosaic0 = (Blur)decoration$Absolute2;
            }
            String s2 = ViewTypeTrackerKt.getTypeTrackerLayer(((ChangeBlurType)mosaicIntent0).getType().name());
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "blur-tab", s2, null, null, 12, null);
            if(mosaic0 != null) {
                Blur blur0 = Blur.copy-lcW1YYU$default(((Blur)mosaic0), 0, null, 0L, 0.0f, ((ChangeBlurType)mosaicIntent0).getType(), 0L, 0x2F, null);
                return MosaicUiState.copy$default(mosaicUiState0, null, null, null, ((ChangeBlurType)mosaicIntent0).getType(), null, KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), blur0.getNo(), blur0), null, null, null, null, null, null, null, 0x1FD7, null);
            }
            return MosaicUiState.copy$default(mosaicUiState0, null, null, null, ((ChangeBlurType)mosaicIntent0).getType(), null, null, null, null, null, null, null, null, null, 0x1FF7, null);
        }
        if(mosaicIntent0 instanceof ClickEmptyArea) {
            long v = OffsetExtensionKt.mapOffset-Uv8p0NA(MatrixExtensionKt.invert(mosaicUiState0.getDisplayMatrix()), ((ClickEmptyArea)mosaicIntent0).getOffset-F1C5BW0());
            long v1 = this.calculateDisplaySize-CCJPi90(B.toSize-ozmzZPI(mosaicUiState0.getPhoto().getBitmapSize-YbymL2g()), mosaicUiState0.getContentBounds());
            switch(WhenMappings.$EnumSwitchMapping$0[mosaicUiState0.getViewType().ordinal()]) {
                case 1: {
                    Mosaic mosaic2 = this.createMosaic-M3cbxlo(mosaicUiState0.getSelectedMosaicType(), mosaicUiState0.getPhoto().getNewDecoNo(), mosaicUiState0.getPhoto().getCropSize-NH-jbRc(), this.getMosaicBlockSizeRatio-80AKUuM(1.0f, v1), this.getTargetMatrix-Uv8p0NA(mosaicUiState0.getPhoto().getMatrix(), v));
                    return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, mosaic2.getNo(), KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), mosaic2.getNo(), mosaic2), null, null, null, null, null, null, null, 0x1FCF, null);
                }
                case 2: {
                    ArrayList arrayList0 = new ArrayList();
                    for(Object object4: mosaicUiState0.getPhoto().getDecorationList()) {
                        if(object4 instanceof Blur) {
                            arrayList0.add(object4);
                        }
                    }
                    Blur blur1 = (Blur)s0.firstOrNull(arrayList0);
                    Blur blur2 = this.createBlur-M3cbxlo(mosaicUiState0.getSelectedBlurType(), (blur1 == null ? mosaicUiState0.getPhoto().getNewDecoNo() : blur1.getNo()), mosaicUiState0.getPhoto().getCropSize-NH-jbRc(), v1, this.getTargetMatrix-Uv8p0NA(mosaicUiState0.getPhoto().getMatrix(), v));
                    return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, blur2.getNo(), KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), blur2.getNo(), blur2), null, null, null, null, null, null, null, 0x1FCF, null);
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if(mosaicIntent0 instanceof SelectMosaic) {
            Mosaic mosaic3 = ((SelectMosaic)mosaicIntent0).getMosaic();
            KDPhoto kDPhoto1 = KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), (mosaic3 == null ? null : mosaic3.getNo()), mosaic3);
            Integer integer0 = mosaic3 == null ? null : mosaic3.getNo();
            if(mosaic3 != null) {
                com.kakao.kandinsky.core.kdphoto.Mosaic.Type mosaic$Type0 = mosaic3.getMosaicType();
                return mosaic$Type0 == null ? MosaicUiState.copy$default(mosaicUiState0, null, null, com.kakao.kandinsky.core.kdphoto.Mosaic.Type.Circle, null, integer0, kDPhoto1, null, null, null, null, null, null, null, 0x1FCB, null) : MosaicUiState.copy$default(mosaicUiState0, null, null, mosaic$Type0, null, integer0, kDPhoto1, null, null, null, null, null, null, null, 0x1FCB, null);
            }
            return MosaicUiState.copy$default(mosaicUiState0, null, null, com.kakao.kandinsky.core.kdphoto.Mosaic.Type.Circle, null, integer0, kDPhoto1, null, null, null, null, null, null, null, 0x1FCB, null);
        }
        if(mosaicIntent0 instanceof MoveSelectMosaic) {
            long v2 = ((MoveSelectMosaic)mosaicIntent0).getOffset-F1C5BW0();
            Matrix matrix0 = ((MoveSelectMosaic)mosaicIntent0).getMosaic().getMatrix();
            matrix0.postTranslate(i.getX-impl(v2), i.getY-impl(v2));
            Mosaic mosaic4 = Mosaic.copy-lcW1YYU$default(((MoveSelectMosaic)mosaicIntent0).getMosaic(), 0, MatrixValuesKt.getMatrixValues(matrix0), 0L, 0.0f, null, 0L, 61, null);
            return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, null, KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), mosaic4.getNo(), mosaic4), null, null, null, null, null, null, null, 0x1FDF, null);
        }
        if(mosaicIntent0 instanceof ScaleNRotateSelectMosaic) {
            String s3 = ViewTypeTrackerKt.getMainTrackerLayer(mosaicUiState0.getViewType());
            String s4 = ViewTypeTrackerKt.getDragTrackerLayer(mosaicUiState0.getViewType());
            KDTracker.clickEvent$default(KDTracker.INSTANCE, s3, s4, null, null, 12, null);
            Pair pair0 = this.adjustScaleNRotate-Ug5Nnss(((float)MatrixValues.get-impl(((ScaleNRotateSelectMosaic)mosaicIntent0).getMosaic().getMatrixValues-pp_Gbr8(), 2)), ((float)MatrixValues.get-impl(((ScaleNRotateSelectMosaic)mosaicIntent0).getMosaic().getMatrixValues-pp_Gbr8(), 5)), ((ScaleNRotateSelectMosaic)mosaicIntent0).getMatrix(), ((ScaleNRotateSelectMosaic)mosaicIntent0).getSize-NH-jbRc());
            Mosaic mosaic5 = Mosaic.copy-lcW1YYU$default(((ScaleNRotateSelectMosaic)mosaicIntent0).getMosaic(), 0, MatrixValuesKt.getMatrixValues(((Matrix)pair0.component2())), ((r)pair0.component1()).unbox-impl(), 0.0f, null, 0L, 57, null);
            return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, null, KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), mosaic5.getNo(), mosaic5), null, null, null, null, null, null, null, 0x1FDF, null);
        }
        if(A.areEqual(mosaicIntent0, ClearMosaic.INSTANCE)) {
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "mosaic-tab", "removeall", null, null, 12, null);
            KDPhoto kDPhoto2 = mosaicUiState0.getPhoto();
            ArrayList arrayList1 = new ArrayList();
            for(Object object5: mosaicUiState0.getPhoto().getDecorationList()) {
                if(!(((Absolute)object5) instanceof Mosaic)) {
                    arrayList1.add(object5);
                }
            }
            return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, null, KDPhoto.copy-2Ycw6ww$default(kDPhoto2, null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, D8.a.toPersistentList(arrayList1), null, null, 0x37FF, null), null, null, null, null, null, null, null, 0x1FCF, null);
        }
        if(mosaicIntent0 instanceof DeleteSelectedMosaic) {
            String s5 = ViewTypeTrackerKt.getMainTrackerLayer(mosaicUiState0.getViewType());
            String s6 = ViewTypeTrackerKt.getDeleteTrackerLayer(mosaicUiState0.getViewType());
            KDTracker.clickEvent$default(KDTracker.INSTANCE, s5, s6, null, null, 12, null);
            return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, null, KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), ((DeleteSelectedMosaic)mosaicIntent0).getMosaic().getNo(), null), null, null, null, null, null, null, null, 0x1FDF, null);
        }
        if(mosaicIntent0 instanceof MoveSelectBlur) {
            long v3 = ((MoveSelectBlur)mosaicIntent0).getOffset-F1C5BW0();
            Matrix matrix1 = ((MoveSelectBlur)mosaicIntent0).getBlur().getMatrix();
            matrix1.postTranslate(i.getX-impl(v3), i.getY-impl(v3));
            Blur blur3 = Blur.copy-lcW1YYU$default(((MoveSelectBlur)mosaicIntent0).getBlur(), 0, MatrixValuesKt.getMatrixValues(matrix1), 0L, 0.0f, null, 0L, 61, null);
            return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, null, KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), blur3.getNo(), blur3), null, null, null, null, null, null, null, 0x1FDF, null);
        }
        if(mosaicIntent0 instanceof ScaleNRotateSelectBlur) {
            String s7 = ViewTypeTrackerKt.getMainTrackerLayer(mosaicUiState0.getViewType());
            String s8 = ViewTypeTrackerKt.getDragTrackerLayer(mosaicUiState0.getViewType());
            KDTracker.clickEvent$default(KDTracker.INSTANCE, s7, s8, null, null, 12, null);
            Pair pair1 = this.adjustScaleNRotate-Ug5Nnss(((float)MatrixValues.get-impl(((ScaleNRotateSelectBlur)mosaicIntent0).getBlur().getMatrixValues-pp_Gbr8(), 2)), ((float)MatrixValues.get-impl(((ScaleNRotateSelectBlur)mosaicIntent0).getBlur().getMatrixValues-pp_Gbr8(), 5)), ((ScaleNRotateSelectBlur)mosaicIntent0).getMatrix(), ((ScaleNRotateSelectBlur)mosaicIntent0).getSize-NH-jbRc());
            Blur blur4 = Blur.copy-lcW1YYU$default(((ScaleNRotateSelectBlur)mosaicIntent0).getBlur(), 0, MatrixValuesKt.getMatrixValues(((Matrix)pair1.component2())), ((r)pair1.component1()).unbox-impl(), 0.0f, null, 0L, 57, null);
            return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, null, KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), blur4.getNo(), blur4), null, null, null, null, null, null, null, 0x1FDF, null);
        }
        if(mosaicIntent0 instanceof DeleteSelectedBlur) {
            String s9 = ViewTypeTrackerKt.getMainTrackerLayer(mosaicUiState0.getViewType());
            String s10 = ViewTypeTrackerKt.getDeleteTrackerLayer(mosaicUiState0.getViewType());
            KDTracker.clickEvent$default(KDTracker.INSTANCE, s9, s10, null, null, 12, null);
            return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, null, KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), ((DeleteSelectedBlur)mosaicIntent0).getBlur().getNo(), null), null, null, null, null, null, null, null, 0x1FDF, null);
        }
        if(mosaicIntent0 instanceof ChangeIntensity) {
            Absolute decoration$Absolute3 = mosaicUiState0.getSelectedItem();
            if(decoration$Absolute3 == null) {
                return mosaicUiState0;
            }
            if(decoration$Absolute3 instanceof Mosaic) {
                Mosaic mosaic6 = Mosaic.copy-lcW1YYU$default(((Mosaic)decoration$Absolute3), 0, null, 0L, ((ChangeIntensity)mosaicIntent0).getOffset(), null, this.getMosaicBlockSizeRatio-80AKUuM(((ChangeIntensity)mosaicIntent0).getOffset(), this.calculateDisplaySize-CCJPi90(B.toSize-ozmzZPI(mosaicUiState0.getPhoto().getBitmapSize-YbymL2g()), mosaicUiState0.getContentBounds())), 23, null);
                return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, null, KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), mosaic6.getNo(), mosaic6), null, null, null, null, null, null, null, 0x1FDF, null);
            }
            if(!(decoration$Absolute3 instanceof Blur)) {
                return mosaicUiState0;
            }
            Blur blur5 = Blur.copy-lcW1YYU$default(((Blur)decoration$Absolute3), 0, null, 0L, ((ChangeIntensity)mosaicIntent0).getOffset(), null, 0L, 55, null);
            return MosaicUiState.copy$default(mosaicUiState0, null, null, null, null, null, KDPhotoKt.updateDecoration(mosaicUiState0.getPhoto(), blur5.getNo(), blur5), null, null, null, null, null, null, null, 0x1FDF, null);
        }
        if(!A.areEqual(mosaicIntent0, Cancel.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        this.cancel(this, mosaicUiState0.getChanged());
        return mosaicUiState0;
    }

    @Override  // com.kakao.kandinsky.base.KDMviViewModel
    public Object handleIntent(Object object0, Object object1) {
        return this.handleIntent(((MosaicUiState)object0), ((MosaicIntent)object1));
    }
}

