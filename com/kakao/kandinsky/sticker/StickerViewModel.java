package com.kakao.kandinsky.sticker;

import O.i;
import O.j;
import O.l;
import O.r;
import U7.a;
import android.graphics.Matrix;
import com.kakao.kandinsky.base.KDMviViewModel;
import com.kakao.kandinsky.base.contract.Destination;
import com.kakao.kandinsky.base.contract.KDEvent.Go;
import com.kakao.kandinsky.base.contract.KDEvent.UpdateConfirm;
import com.kakao.kandinsky.core.kdphoto.Decoration.Absolute;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.KDPhotoKt;
import com.kakao.kandinsky.core.kdphoto.Sticker;
import com.kakao.kandinsky.decoration.DecorationControllerInterface.DefaultImpls;
import com.kakao.kandinsky.decoration.DecorationControllerInterface;
import com.kakao.kandinsky.designsystem.util.MatrixTransformKt;
import com.kakao.kandinsky.designsystem.util.OffsetExtensionKt;
import com.kakao.kandinsky.designsystem.util.Transform;
import com.kakao.kandinsky.sticker.contract.StickerGroup;
import com.kakao.kandinsky.sticker.contract.StickerIntent.AddSticker;
import com.kakao.kandinsky.sticker.contract.StickerIntent.Confirm;
import com.kakao.kandinsky.sticker.contract.StickerIntent.MoveSelectSticker;
import com.kakao.kandinsky.sticker.contract.StickerIntent.RemoveAllSticker;
import com.kakao.kandinsky.sticker.contract.StickerIntent.RemoveSelectSticker;
import com.kakao.kandinsky.sticker.contract.StickerIntent.ScaleNRotateSelectSticker;
import com.kakao.kandinsky.sticker.contract.StickerIntent.SelectDecoSticker;
import com.kakao.kandinsky.sticker.contract.StickerIntent.SelectStickerGroup;
import com.kakao.kandinsky.sticker.contract.StickerIntent.UpdateContentBounds;
import com.kakao.kandinsky.sticker.contract.StickerIntent.UpdatePhoto;
import com.kakao.kandinsky.sticker.contract.StickerIntent;
import com.kakao.kandinsky.sticker.contract.StickerItem;
import com.kakao.kandinsky.sticker.contract.StickerUiModel;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import com.kakao.kandinsky.utils.MatrixValues;
import com.kakao.kandinsky.utils.MatrixValuesKt;
import com.kakao.kdtracker.KDTracker;
import java.util.ArrayList;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00122\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0012B\u0007\b\u0007¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000B\u001A\u00020\f2\u0006\u0010\r\u001A\u00020\u000EH\u0002J\u0018\u0010\u000F\u001A\u00020\u00022\u0006\u0010\u0010\u001A\u00020\u00022\u0006\u0010\u0011\u001A\u00020\u0003H\u0014R\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/kakao/kandinsky/sticker/StickerViewModel;", "Lcom/kakao/kandinsky/base/KDMviViewModel;", "Lcom/kakao/kandinsky/sticker/contract/StickerUiModel;", "Lcom/kakao/kandinsky/sticker/contract/StickerIntent;", "Lcom/kakao/kandinsky/base/contract/KDEvent;", "()V", "controller", "Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "getController", "()Lcom/kakao/kandinsky/decoration/DecorationControllerInterface;", "getInitMatrix", "Landroid/graphics/Matrix;", "photo", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "handleIntent", "current", "intent", "Companion", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class StickerViewModel extends KDMviViewModel {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/sticker/StickerViewModel$Companion;", "", "()V", "STICKER_INIT_RATIO", "", "sticker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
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
    private static final float STICKER_INIT_RATIO = 0.2f;
    private final DecorationControllerInterface controller;

    static {
        StickerViewModel.Companion = new Companion(null);
    }

    public StickerViewModel() {
        super(new StickerUiModel(null, null, null, null, null, null, null, null, null, null, 0x3FF, null));
        this.controller = new DecorationControllerInterface() {
            {
                StickerViewModel.this = stickerViewModel0;
                super();
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public boolean isInDisplayRect-v05aCt0(long v, l l0, Matrix matrix0, long v1) {
                return DefaultImpls.isInDisplayRect-v05aCt0(this, v, l0, matrix0, v1);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onClickEmptyArea-k-4lQ0M(long v) {
            }

            public void onDelete(Sticker sticker0) {
                A.checkNotNullParameter(sticker0, "decoration");
                RemoveSelectSticker stickerIntent$RemoveSelectSticker0 = new RemoveSelectSticker(sticker0);
                StickerViewModel.this.sendIntent(stickerIntent$RemoveSelectSticker0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onDelete(Object object0) {
                this.onDelete(((Sticker)object0));
            }

            public void onDrag-Uv8p0NA(Sticker sticker0, long v) {
                A.checkNotNullParameter(sticker0, "decoration");
                MoveSelectSticker stickerIntent$MoveSelectSticker0 = new MoveSelectSticker(sticker0, v, null);
                StickerViewModel.this.sendIntent(stickerIntent$MoveSelectSticker0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onDrag-Uv8p0NA(Object object0, long v) {
                this.onDrag-Uv8p0NA(((Sticker)object0), v);
            }

            public void onOutOfImage(Sticker sticker0) {
                A.checkNotNullParameter(sticker0, "decoration");
                this.onDelete(sticker0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onOutOfImage(Object object0) {
                this.onOutOfImage(((Sticker)object0));
            }

            public void onPress(Sticker sticker0) {
                SelectDecoSticker stickerIntent$SelectDecoSticker0 = new SelectDecoSticker(sticker0);
                StickerViewModel.this.sendIntent(stickerIntent$SelectDecoSticker0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onPress(Object object0) {
                this.onPress(((Sticker)object0));
            }

            public void onScaleAndRotate-12SF9DM(Sticker sticker0, long v, Matrix matrix0) {
                A.checkNotNullParameter(sticker0, "decoration");
                A.checkNotNullParameter(matrix0, "matrix");
                ScaleNRotateSelectSticker stickerIntent$ScaleNRotateSelectSticker0 = new ScaleNRotateSelectSticker(sticker0, v, matrix0, null);
                StickerViewModel.this.sendIntent(stickerIntent$ScaleNRotateSelectSticker0);
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onScaleAndRotate-12SF9DM(Object object0, long v, Matrix matrix0) {
                this.onScaleAndRotate-12SF9DM(((Sticker)object0), v, matrix0);
            }

            public void onTap(Sticker sticker0) {
            }

            @Override  // com.kakao.kandinsky.decoration.DecorationControllerInterface
            public void onTap(Object object0) {
                this.onTap(((Sticker)object0));
            }
        };
    }

    public final DecorationControllerInterface getController() {
        return this.controller;
    }

    private final Matrix getInitMatrix(KDPhoto kDPhoto0) {
        long v = kDPhoto0.getCropCenter-F1C5BW0();
        Matrix matrix0 = kDPhoto0.getMatrix();
        matrix0.postTranslate(-i.getX-impl(v), -i.getY-impl(v));
        Matrix matrix1 = new Matrix();
        matrix0.invert(matrix1);
        return matrix1;
    }

    public StickerUiModel handleIntent(StickerUiModel stickerUiModel0, StickerIntent stickerIntent0) {
        A.checkNotNullParameter(stickerUiModel0, "current");
        A.checkNotNullParameter(stickerIntent0, "intent");
        if(stickerIntent0 instanceof UpdatePhoto) {
            boolean z = A.areEqual(stickerUiModel0.getPhoto().getOriginalUri(), ((UpdatePhoto)stickerIntent0).getPhoto().getOriginalUri());
            KDPhoto kDPhoto0 = ((UpdatePhoto)stickerIntent0).getPhoto();
            return z ? StickerUiModel.copy$default(stickerUiModel0, kDPhoto0, stickerUiModel0.getSelectedNo(), null, new U7.l() {
                {
                    StickerViewModel.this = stickerViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((l)object0));
                    return L.INSTANCE;
                }

                public final void invoke(l l0) {
                    A.checkNotNullParameter(l0, "it");
                    UpdateContentBounds stickerIntent$UpdateContentBounds0 = new UpdateContentBounds(l0);
                    StickerViewModel.this.sendIntent(stickerIntent$UpdateContentBounds0);
                }
            }, null, null, new U7.l() {
                {
                    StickerViewModel.this = stickerViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((StickerItem)object0));
                    return L.INSTANCE;
                }

                public final void invoke(StickerItem stickerItem0) {
                    A.checkNotNullParameter(stickerItem0, "it");
                    AddSticker stickerIntent$AddSticker0 = new AddSticker(stickerItem0);
                    StickerViewModel.this.sendIntent(stickerIntent$AddSticker0);
                }
            }, new U7.l() {
                {
                    StickerViewModel.this = stickerViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((StickerGroup)object0));
                    return L.INSTANCE;
                }

                public final void invoke(StickerGroup stickerGroup0) {
                    A.checkNotNullParameter(stickerGroup0, "it");
                    SelectStickerGroup stickerIntent$SelectStickerGroup0 = new SelectStickerGroup(stickerGroup0);
                    StickerViewModel.this.sendIntent(stickerIntent$SelectStickerGroup0);
                }
            }, new a() {
                {
                    StickerViewModel.this = stickerViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    StickerViewModel.this.sendIntent(RemoveAllSticker.INSTANCE);
                }
            }, new a() {
                {
                    StickerViewModel.this = stickerViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    SelectDecoSticker stickerIntent$SelectDecoSticker0 = new SelectDecoSticker(null);
                    StickerViewModel.this.sendIntent(stickerIntent$SelectDecoSticker0);
                    StickerViewModel.this.sendIntent(Confirm.INSTANCE);
                }
            }, 52, null) : StickerUiModel.copy$default(stickerUiModel0, kDPhoto0, null, null, new U7.l() {
                {
                    StickerViewModel.this = stickerViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((l)object0));
                    return L.INSTANCE;
                }

                public final void invoke(l l0) {
                    A.checkNotNullParameter(l0, "it");
                    UpdateContentBounds stickerIntent$UpdateContentBounds0 = new UpdateContentBounds(l0);
                    StickerViewModel.this.sendIntent(stickerIntent$UpdateContentBounds0);
                }
            }, null, null, new U7.l() {
                {
                    StickerViewModel.this = stickerViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((StickerItem)object0));
                    return L.INSTANCE;
                }

                public final void invoke(StickerItem stickerItem0) {
                    A.checkNotNullParameter(stickerItem0, "it");
                    AddSticker stickerIntent$AddSticker0 = new AddSticker(stickerItem0);
                    StickerViewModel.this.sendIntent(stickerIntent$AddSticker0);
                }
            }, new U7.l() {
                {
                    StickerViewModel.this = stickerViewModel0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((StickerGroup)object0));
                    return L.INSTANCE;
                }

                public final void invoke(StickerGroup stickerGroup0) {
                    A.checkNotNullParameter(stickerGroup0, "it");
                    SelectStickerGroup stickerIntent$SelectStickerGroup0 = new SelectStickerGroup(stickerGroup0);
                    StickerViewModel.this.sendIntent(stickerIntent$SelectStickerGroup0);
                }
            }, new a() {
                {
                    StickerViewModel.this = stickerViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    StickerViewModel.this.sendIntent(RemoveAllSticker.INSTANCE);
                }
            }, new a() {
                {
                    StickerViewModel.this = stickerViewModel0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    SelectDecoSticker stickerIntent$SelectDecoSticker0 = new SelectDecoSticker(null);
                    StickerViewModel.this.sendIntent(stickerIntent$SelectDecoSticker0);
                    StickerViewModel.this.sendIntent(Confirm.INSTANCE);
                }
            }, 52, null);
        }
        if(stickerIntent0 instanceof UpdateContentBounds) {
            return StickerUiModel.copy$default(stickerUiModel0, null, null, ((UpdateContentBounds)stickerIntent0).getBounds(), null, null, null, null, null, null, null, 0x3FB, null);
        }
        if(stickerIntent0 instanceof SelectStickerGroup) {
            return StickerUiModel.copy$default(stickerUiModel0, null, null, null, null, null, ((SelectStickerGroup)stickerIntent0).getStickerGroup(), null, null, null, null, 0x3DF, null);
        }
        if(stickerIntent0 instanceof AddSticker) {
            KDPhoto kDPhoto1 = stickerUiModel0.getPhoto();
            int v = kDPhoto1.getNewDecoNo();
            float f = Math.min(r.getWidth-impl(kDPhoto1.getCropSize-NH-jbRc()), r.getHeight-impl(kDPhoto1.getCropSize-NH-jbRc()));
            return StickerUiModel.copy$default(stickerUiModel0, KDPhoto.copy-2Ycw6ww$default(stickerUiModel0.getPhoto(), null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, stickerUiModel0.getPhoto().getDecorationList().add(new Sticker(v, MatrixValuesKt.getMatrixValues(this.getInitMatrix(kDPhoto1)), ((AddSticker)stickerIntent0).getStickerItem().getUrl(), O.s.Size(f * 0.2f, f * 0.2f), null)), null, null, 0x37FF, null), v, null, null, null, null, null, null, null, null, 1020, null);
        }
        if(stickerIntent0 instanceof SelectDecoSticker) {
            Sticker sticker0 = ((SelectDecoSticker)stickerIntent0).getSticker();
            KDPhoto kDPhoto2 = KDPhotoKt.updateDecoration(stickerUiModel0.getPhoto(), (sticker0 == null ? null : sticker0.getNo()), ((SelectDecoSticker)stickerIntent0).getSticker());
            Sticker sticker1 = ((SelectDecoSticker)stickerIntent0).getSticker();
            return sticker1 == null ? StickerUiModel.copy$default(stickerUiModel0, kDPhoto2, null, null, null, null, null, null, null, null, null, 1020, null) : StickerUiModel.copy$default(stickerUiModel0, kDPhoto2, sticker1.getNo(), null, null, null, null, null, null, null, null, 1020, null);
        }
        if(stickerIntent0 instanceof RemoveSelectSticker) {
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "sticker-tab", "removesticker", null, null, 12, null);
            return StickerUiModel.copy$default(stickerUiModel0, KDPhotoKt.updateDecoration(stickerUiModel0.getPhoto(), ((RemoveSelectSticker)stickerIntent0).getSticker().getNo(), null), null, null, null, null, null, null, null, null, null, 1020, null);
        }
        if(stickerIntent0 instanceof MoveSelectSticker) {
            Sticker sticker2 = ((MoveSelectSticker)stickerIntent0).getSticker();
            Sticker sticker3 = Sticker.copy-ZG1bdyc$default(sticker2, 0, MatrixValuesKt.getMatrixValues(MatrixExtensionKt.buildMatrix(sticker2.getMatrix(), new U7.l() {
                final StickerIntent $intent;

                {
                    this.$intent = stickerIntent0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Matrix)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Matrix matrix0) {
                    A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                    matrix0.postTranslate(i.getX-impl(((MoveSelectSticker)this.$intent).getOffset-F1C5BW0()), i.getY-impl(((MoveSelectSticker)this.$intent).getOffset-F1C5BW0()));
                }
            })), null, 0L, 13, null);
            return StickerUiModel.copy$default(stickerUiModel0, KDPhotoKt.updateDecoration(stickerUiModel0.getPhoto(), sticker2.getNo(), sticker3), sticker3.getNo(), null, null, null, null, null, null, null, null, 1020, null);
        }
        if(stickerIntent0 instanceof ScaleNRotateSelectSticker) {
            KDTracker.clickEvent$default(KDTracker.INSTANCE, "sticker-tab", "sticker-resize", null, null, 12, null);
            Sticker sticker4 = ((ScaleNRotateSelectSticker)stickerIntent0).getSticker();
            Matrix matrix0 = ((ScaleNRotateSelectSticker)stickerIntent0).getMatrix();
            long v1 = O.s.Size(i.getDistance-impl(OffsetExtensionKt.mapVector-Uv8p0NA(matrix0, j.Offset(r.getWidth-impl(((ScaleNRotateSelectSticker)stickerIntent0).getSize-NH-jbRc()), 0.0f))), i.getDistance-impl(OffsetExtensionKt.mapVector-Uv8p0NA(matrix0, j.Offset(0.0f, r.getHeight-impl(((ScaleNRotateSelectSticker)stickerIntent0).getSize-NH-jbRc())))));
            Transform transform0 = MatrixTransformKt.getTransform(matrix0);
            Sticker sticker5 = Sticker.copy-ZG1bdyc$default(sticker4, 0, MatrixValuesKt.getMatrixValues(Transform.copy$default(transform0, ((float)MatrixValues.get-impl(sticker4.getMatrixValues-pp_Gbr8(), 2)), ((float)MatrixValues.get-impl(sticker4.getMatrixValues-pp_Gbr8(), 5)), 0.0f, (Float.compare(transform0.getScaleX(), 0.0f) >= 0 ? 1.0f : -1.0f), (transform0.getScaleY() < 0.0f ? -1.0f : 1.0f), 4, null).getMatrix()), null, v1, 5, null);
            return StickerUiModel.copy$default(stickerUiModel0, KDPhotoKt.updateDecoration(stickerUiModel0.getPhoto(), sticker4.getNo(), sticker5), sticker5.getNo(), null, null, null, null, null, null, null, null, 1020, null);
        }
        if(A.areEqual(stickerIntent0, RemoveAllSticker.INSTANCE)) {
            KDPhoto kDPhoto3 = stickerUiModel0.getPhoto();
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: kDPhoto3.getDecorationList()) {
                if(!(((Absolute)object0) instanceof Sticker)) {
                    arrayList0.add(object0);
                }
            }
            return StickerUiModel.copy$default(stickerUiModel0, KDPhoto.copy-2Ycw6ww$default(kDPhoto3, null, 0, null, 0L, false, 0, null, 0L, null, 0.0f, null, D8.a.toPersistentList(arrayList0), null, null, 0x37FF, null), null, null, null, null, null, null, null, null, null, 1020, null);
        }
        if(!A.areEqual(stickerIntent0, Confirm.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        this.sendEvent(new UpdateConfirm(stickerUiModel0.getPhoto()));
        this.sendEvent(new Go(Destination.HOME));
        return stickerUiModel0;
    }

    @Override  // com.kakao.kandinsky.base.KDMviViewModel
    public Object handleIntent(Object object0, Object object1) {
        return this.handleIntent(((StickerUiModel)object0), ((StickerIntent)object1));
    }
}

