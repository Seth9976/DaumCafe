package com.kakao.kandinsky.mosaic;

import O.r;
import U7.l;
import U7.p;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.util.Size;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Y0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import com.kakao.kandinsky.bitmap.usecase.GetBitmapUseCase;
import com.kakao.kandinsky.core.filter.usecase.GetFilteredBitmapUseCase;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.core.kdphoto.Effect;
import com.kakao.kandinsky.core.kdphoto.Filter;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Mosaic.Type;
import com.kakao.kandinsky.core.kdphoto.Mosaic;
import com.kakao.kandinsky.designsystem.util.SizeExtensionKt;
import com.kakao.kandinsky.utils.MatrixExtensionKt;
import com.kakao.kandinsky.utils.MatrixValuesKt;
import g0.B;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.DelayKt;
import x0.g;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u000E\u001A\u0004\u0018\u00010\r2\u000E\b\u0002\u0010\n\u001A\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000BH\u0082@\u00A2\u0006\u0004\b\u000E\u0010\u000FJ2\u0010\u0019\u001A\u00020\t2\u0006\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0014\u001A\u00020\u00122\u0006\u0010\u0016\u001A\u00020\u0015H\u0002\u00F8\u0001\u0000\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u001F\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\t0\b*\b\u0012\u0004\u0012\u00020\t0\bH\u0002\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0013\u0010\u001C\u001A\u00020\u000B*\u00020\u000BH\u0002\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0015\u0010\u001F\u001A\u00020\u001E*\u0004\u0018\u00010\rH\u0002\u00A2\u0006\u0004\b\u001F\u0010 J\u0015\u0010#\u001A\u00020\u001E2\u0006\u0010\"\u001A\u00020!\u00A2\u0006\u0004\b#\u0010$J\u0010\u0010%\u001A\u00020\u001EH\u0086@\u00A2\u0006\u0004\b%\u0010&J\u0018\u0010\'\u001A\u00020\u001E2\u0006\u0010\u0011\u001A\u00020\u0010H\u0086@\u00A2\u0006\u0004\b\'\u0010(J/\u0010*\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\r0)2\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000BH\u0007\u00A2\u0006\u0004\b*\u0010+J\r\u0010,\u001A\u00020\u001E\u00A2\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0005\u0010/R\u0018\u00100\u001A\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001A\u00020!8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b2\u00103R/\u0010:\u001A\u0004\u0018\u00010\r2\b\u00104\u001A\u0004\u0018\u00010\r8F@FX\u0086\u008E\u0002\u00A2\u0006\u0012\n\u0004\b5\u00106\u001A\u0004\b7\u00108\"\u0004\b9\u0010 R/\u0010>\u001A\u0004\u0018\u00010\r2\b\u00104\u001A\u0004\u0018\u00010\r8F@FX\u0086\u008E\u0002\u00A2\u0006\u0012\n\u0004\b;\u00106\u001A\u0004\b<\u00108\"\u0004\b=\u0010 \u0082\u0002\u0007\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006@"}, d2 = {"Lcom/kakao/kandinsky/mosaic/MosaicAndBlurBitmapLoader;", "", "Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapUseCase;", "getBitmapUseCase", "Lcom/kakao/kandinsky/core/filter/usecase/GetFilteredBitmapUseCase;", "getFilteredBitmapUseCase", "<init>", "(Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapUseCase;Lcom/kakao/kandinsky/core/filter/usecase/GetFilteredBitmapUseCase;)V", "", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "mosaic", "Lcom/kakao/kandinsky/core/kdphoto/Blur;", "blur", "Landroid/graphics/Bitmap;", "loadBitmap", "(Ljava/util/List;Lcom/kakao/kandinsky/core/kdphoto/Blur;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "no", "LO/r;", "bitmapSize", "blockSize", "", "intensity", "getMosaicForImage--7Zfkj4", "(IJJF)Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "getMosaicForImage", "fitMosaicToBitmap", "(Ljava/util/List;)Ljava/util/List;", "fitBlurToBitmap", "(Lcom/kakao/kandinsky/core/kdphoto/Blur;)Lcom/kakao/kandinsky/core/kdphoto/Blur;", "Lkotlin/L;", "recycleIfNotBase", "(Landroid/graphics/Bitmap;)V", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "setPhoto", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "loadFullBitmap", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "loadBitmapExcludeSelected", "(ILkotlin/coroutines/d;)Ljava/lang/Object;", "Landroidx/compose/runtime/a2;", "loadSelectedBitmap", "(Lcom/kakao/kandinsky/core/kdphoto/Mosaic;Lcom/kakao/kandinsky/core/kdphoto/Blur;Landroidx/compose/runtime/o;II)Landroidx/compose/runtime/a2;", "clear", "()V", "Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapUseCase;", "Lcom/kakao/kandinsky/core/filter/usecase/GetFilteredBitmapUseCase;", "baseBitmap", "Landroid/graphics/Bitmap;", "kdPhoto", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "<set-?>", "fullBitmap$delegate", "Landroidx/compose/runtime/D0;", "getFullBitmap", "()Landroid/graphics/Bitmap;", "setFullBitmap", "fullBitmap", "bitmapExcludeSelected$delegate", "getBitmapExcludeSelected", "setBitmapExcludeSelected", "bitmapExcludeSelected", "Companion", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MosaicAndBlurBitmapLoader {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/mosaic/MosaicAndBlurBitmapLoader$Companion;", "", "()V", "MOSAIC_DOWN_SAMPLING_RATIO", "", "mosaic_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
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
    public static final float MOSAIC_DOWN_SAMPLING_RATIO = 0.5f;
    private Bitmap baseBitmap;
    private final D0 bitmapExcludeSelected$delegate;
    private final D0 fullBitmap$delegate;
    private final GetBitmapUseCase getBitmapUseCase;
    private final GetFilteredBitmapUseCase getFilteredBitmapUseCase;
    private KDPhoto kdPhoto;

    static {
        MosaicAndBlurBitmapLoader.Companion = new Companion(null);
    }

    public MosaicAndBlurBitmapLoader(GetBitmapUseCase getBitmapUseCase0, GetFilteredBitmapUseCase getFilteredBitmapUseCase0) {
        A.checkNotNullParameter(getBitmapUseCase0, "getBitmapUseCase");
        A.checkNotNullParameter(getFilteredBitmapUseCase0, "getFilteredBitmapUseCase");
        super();
        this.getBitmapUseCase = getBitmapUseCase0;
        this.getFilteredBitmapUseCase = getFilteredBitmapUseCase0;
        this.kdPhoto = KDPhoto.Companion.getEmpty();
        this.fullBitmap$delegate = S1.mutableStateOf$default(null, null, 2, null);
        this.bitmapExcludeSelected$delegate = S1.mutableStateOf$default(null, null, 2, null);
    }

    public final void clear() {
        this.baseBitmap = null;
        this.setFullBitmap(null);
        this.setBitmapExcludeSelected(null);
    }

    private final Blur fitBlurToBitmap(Blur blur0) {
        Matrix matrix0 = g.scaleMatrix(0.5f, 0.5f);
        return Blur.copy-lcW1YYU$default(blur0, 0, MatrixValuesKt.getMatrixValues(MatrixExtensionKt.buildMatrix(blur0.getMatrix(), new l() {
            final Matrix $downSamplingMatrix;

            {
                this.$downSamplingMatrix = matrix0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                matrix0.postConcat(this.$downSamplingMatrix);
            }
        })), 0L, 0.0f, null, 0L, 61, null);
    }

    private final List fitMosaicToBitmap(List list0) {
        Matrix matrix0 = g.scaleMatrix(0.5f, 0.5f);
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            list1.add(Mosaic.copy-lcW1YYU$default(((Mosaic)object0), 0, MatrixValuesKt.getMatrixValues(MatrixExtensionKt.buildMatrix(((Mosaic)object0).getMatrix(), new l() {
                final Matrix $downSamplingMatrix;

                {
                    this.$downSamplingMatrix = matrix0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Matrix)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Matrix matrix0) {
                    A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                    matrix0.postConcat(this.$downSamplingMatrix);
                }
            })), 0L, 0.0f, null, 0L, 61, null));
        }
        return list1;
    }

    public final Bitmap getBitmapExcludeSelected() {
        return (Bitmap)this.bitmapExcludeSelected$delegate.getValue();
    }

    public final Bitmap getFullBitmap() {
        return (Bitmap)this.fullBitmap$delegate.getValue();
    }

    private final Mosaic getMosaicForImage--7Zfkj4(int v, long v1, long v2, float f) {
        float f1 = Math.max(r.getWidth-impl(v1), r.getHeight-impl(v1));
        return new Mosaic(v, MatrixValuesKt.getMatrixValues(MatrixExtensionKt.buildMatrix$default(null, new l() {
            final float $size;

            {
                this.$size = f;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Matrix)object0));
                return L.INSTANCE;
            }

            public final void invoke(Matrix matrix0) {
                A.checkNotNullParameter(matrix0, "$this$buildMatrix");
                matrix0.postTranslate(this.$size / 2.0f, this.$size / 2.0f);
            }
        }, 1, null)), O.s.Size(f1, f1), f, Type.Rectangle, v2, null);
    }

    private final Object loadBitmap(List list0, Blur blur0, d d0) {
        MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader1;
        List list1;
        MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0;
        Bitmap bitmap0;
        com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader.loadBitmap.1 mosaicAndBlurBitmapLoader$loadBitmap$10;
        if(d0 instanceof com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader.loadBitmap.1) {
            mosaicAndBlurBitmapLoader$loadBitmap$10 = (com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader.loadBitmap.1)d0;
            int v = mosaicAndBlurBitmapLoader$loadBitmap$10.label;
            if((v & 0x80000000) == 0) {
                mosaicAndBlurBitmapLoader$loadBitmap$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        MosaicAndBlurBitmapLoader.this = mosaicAndBlurBitmapLoader0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return MosaicAndBlurBitmapLoader.this.loadBitmap(null, null, this);
                    }
                };
            }
            else {
                mosaicAndBlurBitmapLoader$loadBitmap$10.label = v ^ 0x80000000;
            }
        }
        else {
            mosaicAndBlurBitmapLoader$loadBitmap$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    MosaicAndBlurBitmapLoader.this = mosaicAndBlurBitmapLoader0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return MosaicAndBlurBitmapLoader.this.loadBitmap(null, null, this);
                }
            };
        }
        Object object0 = mosaicAndBlurBitmapLoader$loadBitmap$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(mosaicAndBlurBitmapLoader$loadBitmap$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                bitmap0 = this.baseBitmap != null && !this.baseBitmap.isRecycled() ? this.baseBitmap : null;
                if(bitmap0 == null) {
                    long v1 = B.IntSize(W7.d.roundToInt(((float)g0.A.getWidth-impl(this.kdPhoto.getBitmapSize-YbymL2g())) * 0.5f), W7.d.roundToInt(((float)g0.A.getHeight-impl(this.kdPhoto.getBitmapSize-YbymL2g())) * 0.5f));
                    String s = this.kdPhoto.getOriginalUri();
                    Size size0 = SizeExtensionKt.toAndroidSize-ozmzZPI(v1);
                    mosaicAndBlurBitmapLoader$loadBitmap$10.L$0 = this;
                    mosaicAndBlurBitmapLoader$loadBitmap$10.L$1 = list0;
                    mosaicAndBlurBitmapLoader$loadBitmap$10.L$2 = blur0;
                    mosaicAndBlurBitmapLoader$loadBitmap$10.L$3 = this;
                    mosaicAndBlurBitmapLoader$loadBitmap$10.label = 1;
                    object0 = this.getBitmapUseCase.invoke(s, size0, mosaicAndBlurBitmapLoader$loadBitmap$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    mosaicAndBlurBitmapLoader0 = this;
                    list1 = list0;
                    mosaicAndBlurBitmapLoader1 = mosaicAndBlurBitmapLoader0;
                    goto label_40;
                }
                else {
                    mosaicAndBlurBitmapLoader0 = this;
                }
                break;
            }
            case 1: {
                mosaicAndBlurBitmapLoader1 = (MosaicAndBlurBitmapLoader)mosaicAndBlurBitmapLoader$loadBitmap$10.L$3;
                blur0 = (Blur)mosaicAndBlurBitmapLoader$loadBitmap$10.L$2;
                list1 = (List)mosaicAndBlurBitmapLoader$loadBitmap$10.L$1;
                mosaicAndBlurBitmapLoader0 = (MosaicAndBlurBitmapLoader)mosaicAndBlurBitmapLoader$loadBitmap$10.L$0;
                kotlin.r.throwOnFailure(object0);
            label_40:
                bitmap0 = (Bitmap)object0;
                mosaicAndBlurBitmapLoader1.baseBitmap = bitmap0;
                if(bitmap0 == null) {
                    return null;
                }
                list0 = list1;
                break;
            }
            case 2: {
                kotlin.r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Filter filter0 = mosaicAndBlurBitmapLoader0.kdPhoto.getFilter();
        float f = mosaicAndBlurBitmapLoader0.kdPhoto.getFilterIntensity();
        Effect effect0 = mosaicAndBlurBitmapLoader0.kdPhoto.getEffect();
        List list2 = mosaicAndBlurBitmapLoader0.fitMosaicToBitmap(list0);
        Blur blur1 = blur0 == null ? null : mosaicAndBlurBitmapLoader0.fitBlurToBitmap(blur0);
        mosaicAndBlurBitmapLoader$loadBitmap$10.L$0 = null;
        mosaicAndBlurBitmapLoader$loadBitmap$10.L$1 = null;
        mosaicAndBlurBitmapLoader$loadBitmap$10.L$2 = null;
        mosaicAndBlurBitmapLoader$loadBitmap$10.L$3 = null;
        mosaicAndBlurBitmapLoader$loadBitmap$10.label = 2;
        object0 = mosaicAndBlurBitmapLoader0.getFilteredBitmapUseCase.invoke(bitmap0, filter0, f, effect0, list2, blur1, mosaicAndBlurBitmapLoader$loadBitmap$10);
        return object0 == object1 ? object1 : object0;
    }

    public static Object loadBitmap$default(MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0, List list0, Blur blur0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 2) != 0) {
            blur0 = null;
        }
        return mosaicAndBlurBitmapLoader0.loadBitmap(list0, blur0, d0);
    }

    public final Object loadBitmapExcludeSelected(int v, d d0) {
        MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0;
        int v2;
        com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader.loadBitmapExcludeSelected.1 mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10;
        if(d0 instanceof com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader.loadBitmapExcludeSelected.1) {
            mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10 = (com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader.loadBitmapExcludeSelected.1)d0;
            int v1 = mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.label;
            if((v1 & 0x80000000) == 0) {
                mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        MosaicAndBlurBitmapLoader.this = mosaicAndBlurBitmapLoader0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return MosaicAndBlurBitmapLoader.this.loadBitmapExcludeSelected(0, this);
                    }
                };
            }
            else {
                mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                int label;
                Object result;

                {
                    MosaicAndBlurBitmapLoader.this = mosaicAndBlurBitmapLoader0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return MosaicAndBlurBitmapLoader.this.loadBitmapExcludeSelected(0, this);
                }
            };
        }
        Object object0 = mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        Object object2 = null;
        switch(mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                Bitmap bitmap0 = this.getBitmapExcludeSelected();
                this.setBitmapExcludeSelected(null);
                if(bitmap0 != null) {
                    this.recycleIfNotBase(bitmap0);
                }
                mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.L$0 = this;
                mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.I$0 = v;
                mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.label = 1;
                if(DelayKt.delay(10L, mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10) == object1) {
                    return object1;
                }
                v2 = v;
                mosaicAndBlurBitmapLoader0 = this;
                goto label_32;
            }
            case 1: {
                int v3 = mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.I$0;
                MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader1 = (MosaicAndBlurBitmapLoader)mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.L$0;
                kotlin.r.throwOnFailure(object0);
                v2 = v3;
                mosaicAndBlurBitmapLoader0 = mosaicAndBlurBitmapLoader1;
            label_32:
                D8.l l0 = mosaicAndBlurBitmapLoader0.kdPhoto.getDecorationList();
                ArrayList arrayList0 = new ArrayList();
                for(Object object3: l0) {
                    if(object3 instanceof Mosaic) {
                        arrayList0.add(object3);
                    }
                }
                ArrayList arrayList1 = new ArrayList();
                for(Object object4: arrayList0) {
                    if(((Mosaic)object4).getNo() != v2) {
                        arrayList1.add(object4);
                    }
                }
                D8.l l1 = mosaicAndBlurBitmapLoader0.kdPhoto.getDecorationList();
                ArrayList arrayList2 = new ArrayList();
                for(Object object5: l1) {
                    if(object5 instanceof Blur) {
                        arrayList2.add(object5);
                    }
                }
                Object object6 = s0.firstOrNull(arrayList2);
                if(((Blur)object6) == null || ((Blur)object6).getNo() != v2) {
                    object2 = object6;
                }
                mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.L$0 = mosaicAndBlurBitmapLoader0;
                mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.label = 2;
                object0 = mosaicAndBlurBitmapLoader0.loadBitmap(arrayList1, ((Blur)object2), mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10);
                if(object0 == object1) {
                    return object1;
                }
                mosaicAndBlurBitmapLoader0.setBitmapExcludeSelected(((Bitmap)object0));
                return L.INSTANCE;
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        mosaicAndBlurBitmapLoader0 = (MosaicAndBlurBitmapLoader)mosaicAndBlurBitmapLoader$loadBitmapExcludeSelected$10.L$0;
        kotlin.r.throwOnFailure(object0);
        mosaicAndBlurBitmapLoader0.setBitmapExcludeSelected(((Bitmap)object0));
        return L.INSTANCE;
    }

    public final Object loadFullBitmap(d d0) {
        MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader2;
        MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader1;
        Bitmap bitmap1;
        MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0;
        com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader.loadFullBitmap.1 mosaicAndBlurBitmapLoader$loadFullBitmap$10;
        if(d0 instanceof com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader.loadFullBitmap.1) {
            mosaicAndBlurBitmapLoader$loadFullBitmap$10 = (com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader.loadFullBitmap.1)d0;
            int v = mosaicAndBlurBitmapLoader$loadFullBitmap$10.label;
            if((v & 0x80000000) == 0) {
                mosaicAndBlurBitmapLoader$loadFullBitmap$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        MosaicAndBlurBitmapLoader.this = mosaicAndBlurBitmapLoader0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return MosaicAndBlurBitmapLoader.this.loadFullBitmap(this);
                    }
                };
            }
            else {
                mosaicAndBlurBitmapLoader$loadFullBitmap$10.label = v ^ 0x80000000;
            }
        }
        else {
            mosaicAndBlurBitmapLoader$loadFullBitmap$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    MosaicAndBlurBitmapLoader.this = mosaicAndBlurBitmapLoader0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return MosaicAndBlurBitmapLoader.this.loadFullBitmap(this);
                }
            };
        }
        Object object0 = mosaicAndBlurBitmapLoader$loadFullBitmap$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(mosaicAndBlurBitmapLoader$loadFullBitmap$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                Bitmap bitmap0 = this.getFullBitmap();
                mosaicAndBlurBitmapLoader$loadFullBitmap$10.L$0 = this;
                mosaicAndBlurBitmapLoader$loadFullBitmap$10.L$1 = bitmap0;
                mosaicAndBlurBitmapLoader$loadFullBitmap$10.label = 1;
                if(DelayKt.delay(10L, mosaicAndBlurBitmapLoader$loadFullBitmap$10) == object1) {
                    return object1;
                }
                mosaicAndBlurBitmapLoader0 = this;
                bitmap1 = bitmap0;
                goto label_26;
            }
            case 1: {
                bitmap1 = (Bitmap)mosaicAndBlurBitmapLoader$loadFullBitmap$10.L$1;
                mosaicAndBlurBitmapLoader0 = (MosaicAndBlurBitmapLoader)mosaicAndBlurBitmapLoader$loadFullBitmap$10.L$0;
                kotlin.r.throwOnFailure(object0);
            label_26:
                D8.l l0 = mosaicAndBlurBitmapLoader0.kdPhoto.getDecorationList();
                ArrayList arrayList0 = new ArrayList();
                for(Object object2: l0) {
                    if(object2 instanceof Mosaic) {
                        arrayList0.add(object2);
                    }
                }
                D8.l l1 = mosaicAndBlurBitmapLoader0.kdPhoto.getDecorationList();
                ArrayList arrayList1 = new ArrayList();
                for(Object object3: l1) {
                    if(object3 instanceof Blur) {
                        arrayList1.add(object3);
                    }
                }
                Blur blur0 = (Blur)s0.firstOrNull(arrayList1);
                mosaicAndBlurBitmapLoader$loadFullBitmap$10.L$0 = mosaicAndBlurBitmapLoader0;
                mosaicAndBlurBitmapLoader$loadFullBitmap$10.L$1 = bitmap1;
                mosaicAndBlurBitmapLoader$loadFullBitmap$10.L$2 = mosaicAndBlurBitmapLoader0;
                mosaicAndBlurBitmapLoader$loadFullBitmap$10.label = 2;
                object0 = mosaicAndBlurBitmapLoader0.loadBitmap(arrayList0, blur0, mosaicAndBlurBitmapLoader$loadFullBitmap$10);
                if(object0 == object1) {
                    return object1;
                }
                mosaicAndBlurBitmapLoader1 = mosaicAndBlurBitmapLoader0;
                mosaicAndBlurBitmapLoader2 = mosaicAndBlurBitmapLoader1;
                break;
            }
            case 2: {
                mosaicAndBlurBitmapLoader2 = (MosaicAndBlurBitmapLoader)mosaicAndBlurBitmapLoader$loadFullBitmap$10.L$2;
                bitmap1 = (Bitmap)mosaicAndBlurBitmapLoader$loadFullBitmap$10.L$1;
                mosaicAndBlurBitmapLoader1 = (MosaicAndBlurBitmapLoader)mosaicAndBlurBitmapLoader$loadFullBitmap$10.L$0;
                kotlin.r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        mosaicAndBlurBitmapLoader2.setFullBitmap(((Bitmap)object0));
        if(bitmap1 != null) {
            mosaicAndBlurBitmapLoader1.recycleIfNotBase(bitmap1);
        }
        return L.INSTANCE;
    }

    public final a2 loadSelectedBitmap(Mosaic mosaic0, Blur blur0, o o0, int v, int v1) {
        ((androidx.compose.runtime.s)o0).startReplaceGroup(123295130);
        if((v1 & 1) != 0) {
            mosaic0 = null;
        }
        if((v1 & 2) != 0) {
            blur0 = null;
        }
        Object[] arr_object = {this.kdPhoto, (mosaic0 == null ? null : mosaic0.getIntensity()), (mosaic0 == null ? null : r.box-impl(mosaic0.getBlockSizeRatio-NH-jbRc())), (blur0 == null ? null : blur0.getIntensity()), (blur0 == null ? null : r.box-impl(blur0.getTextureSizeRatio-NH-jbRc()))};
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0x17383561);
        boolean z = ((androidx.compose.runtime.s)o0).changed(this);
        int v2 = 0;
        boolean z1 = (v & 14 ^ 6) > 4 && ((androidx.compose.runtime.s)o0).changed(mosaic0) || (v & 6) == 4;
        if((v & 0x70 ^ 0x30) > 0x20 && ((androidx.compose.runtime.s)o0).changed(blur0) || (v & 0x30) == 0x20) {
            v2 = 1;
        }
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((z | z1 | v2) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new p(blur0, mosaic0, null) {
                final Blur $blur;
                final Mosaic $mosaic;
                final MosaicAndBlurBitmapLoader $this_run;
                private Object L$0;
                int label;

                {
                    this.$this_run = mosaicAndBlurBitmapLoader0;
                    this.$blur = blur0;
                    this.$mosaic = mosaic0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader.loadSelectedBitmap.1.1.1(this.$this_run, this.$blur, this.$mosaic, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                public final Object invoke(Y0 y00, d d0) {
                    return ((com.kakao.kandinsky.mosaic.MosaicAndBlurBitmapLoader.loadSelectedBitmap.1.1.1)this.create(y00, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((Y0)object0), ((d)object1));
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Y0 y01;
                    Object object5;
                    Blur blur1;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            kotlin.r.throwOnFailure(object0);
                            Y0 y00 = (Y0)this.L$0;
                            ArrayList arrayList0 = new ArrayList();
                            for(Object object2: this.$this_run.kdPhoto.getDecorationList()) {
                                if(object2 instanceof Mosaic) {
                                    arrayList0.add(object2);
                                }
                            }
                            Mosaic mosaic0 = this.$mosaic;
                            MosaicAndBlurBitmapLoader mosaicAndBlurBitmapLoader0 = this.$this_run;
                            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
                            for(Object object3: arrayList0) {
                                Mosaic mosaic1 = (Mosaic)object3;
                                if(mosaic0 != null && mosaic1.getNo() == mosaic0.getNo()) {
                                    mosaic1 = mosaicAndBlurBitmapLoader0.getMosaicForImage--7Zfkj4(mosaic0.getNo(), B.toSize-ozmzZPI(mosaicAndBlurBitmapLoader0.kdPhoto.getBitmapSize-YbymL2g()), mosaic0.getBlockSizeRatio-NH-jbRc(), mosaic0.getIntensity());
                                }
                                arrayList1.add(mosaic1);
                            }
                            Blur blur0 = this.$blur;
                            if(blur0 == null) {
                                ArrayList arrayList2 = new ArrayList();
                                for(Object object4: this.$this_run.kdPhoto.getDecorationList()) {
                                    if(object4 instanceof Blur) {
                                        arrayList2.add(object4);
                                    }
                                }
                                blur1 = (Blur)s0.firstOrNull(arrayList2);
                            }
                            else {
                                blur1 = new Blur(0, null, r.Companion.getZero-NH-jbRc(), blur0.getIntensity(), null, blur0.getTextureSizeRatio-NH-jbRc(), 18, null);
                            }
                            this.L$0 = y00;
                            this.label = 1;
                            object5 = this.$this_run.loadBitmap(arrayList1, blur1, this);
                            if(object5 == object1) {
                                return object1;
                            }
                            y01 = y00;
                            break;
                        }
                        case 1: {
                            y01 = (Y0)this.L$0;
                            kotlin.r.throwOnFailure(object0);
                            object5 = object0;
                            break;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    ((ProduceStateScopeImpl)y01).setValue(object5);
                    return L.INSTANCE;
                }
            };
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        a2 a20 = N1.produceState(null, arr_object, ((p)object0), ((androidx.compose.runtime.s)o0), 582);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    private final void recycleIfNotBase(Bitmap bitmap0) {
        if(!A.areEqual(bitmap0, this.baseBitmap) && bitmap0 != null) {
            bitmap0.recycle();
        }
    }

    public final void setBitmapExcludeSelected(Bitmap bitmap0) {
        this.bitmapExcludeSelected$delegate.setValue(bitmap0);
    }

    public final void setFullBitmap(Bitmap bitmap0) {
        this.fullBitmap$delegate.setValue(bitmap0);
    }

    public final void setPhoto(KDPhoto kDPhoto0) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        this.kdPhoto = kDPhoto0;
    }
}

