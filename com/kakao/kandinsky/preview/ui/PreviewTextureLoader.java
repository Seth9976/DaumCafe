package com.kakao.kandinsky.preview.ui;

import U7.p;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import com.kakao.kandinsky.bitmap.usecase.GetBitmapUseCase;
import com.kakao.kandinsky.core.filter.ViewFilterEngine;
import com.kakao.kandinsky.core.filter.usecase.GetViewFilterEngineUseCase;
import com.kakao.kandinsky.core.kdphoto.Blur;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.core.kdphoto.Mosaic;
import com.kakao.kandinsky.designsystem.util.SizeExtensionKt;
import g0.B;
import java.util.ArrayList;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;
import kotlin.text.T;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000E\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\t\u001A\u00020\bH\u0002\u00A2\u0006\u0004\b\t\u0010\nJ(\u0010\u0010\u001A\u00020\u000F*\u00020\u000B2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\f2\u0006\u0010\u000E\u001A\u00020\fH\u0082@\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u001D\u0010\u0015\u001A\u00020\b2\u0006\u0010\u0012\u001A\u00020\f2\u0006\u0010\u0014\u001A\u00020\u0013\u00A2\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001C\u001A\u00020\b2\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u001A\u001A\u00020\u00192\u0006\u0010\u001B\u001A\u00020\u0019\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0015\u0010\u001E\u001A\u00020\b2\u0006\u0010\u0012\u001A\u00020\f\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\r\u0010 \u001A\u00020\b\u00A2\u0006\u0004\b \u0010\nJ\r\u0010!\u001A\u00020\b\u00A2\u0006\u0004\b!\u0010\nR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0005\u0010#R\u0016\u0010$\u001A\u00020\u000B8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\'\u001A\u00020&8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\'\u0010(R\u0014\u0010*\u001A\u00020)8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001A\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b-\u0010.R1\u00107\u001A\u00020/2\u0006\u00100\u001A\u00020/8F@FX\u0086\u008E\u0002\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0012\n\u0004\b1\u00102\u001A\u0004\b3\u00104\"\u0004\b5\u00106R\u0016\u00108\u001A\u00020\f8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010<\u001A\u00020\u000B8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b:\u0010;\u0082\u0002\u000B\n\u0005\b\u00A1\u001E0\u0001\n\u0002\b!\u00A8\u0006="}, d2 = {"Lcom/kakao/kandinsky/preview/ui/PreviewTextureLoader;", "", "Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapUseCase;", "getBitmapUseCase", "Lcom/kakao/kandinsky/core/filter/usecase/GetViewFilterEngineUseCase;", "getViewFilterEngineUseCase", "<init>", "(Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapUseCase;Lcom/kakao/kandinsky/core/filter/usecase/GetViewFilterEngineUseCase;)V", "Lkotlin/L;", "clear", "()V", "Lcom/kakao/kandinsky/core/filter/ViewFilterEngine;", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "current", "new", "", "update", "(Lcom/kakao/kandinsky/core/filter/ViewFilterEngine;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Lkotlin/coroutines/d;)Ljava/lang/Object;", "photo", "Landroid/util/Size;", "screenSize", "loadPhotoBitmap", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;Landroid/util/Size;)V", "Landroid/graphics/SurfaceTexture;", "surface", "", "width", "height", "updateSurfaceInfo", "(Landroid/graphics/SurfaceTexture;II)V", "updatePhoto", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "removeSurfaceInfo", "deleteEngine", "Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapUseCase;", "Lcom/kakao/kandinsky/core/filter/usecase/GetViewFilterEngineUseCase;", "_filterEngine", "Lcom/kakao/kandinsky/core/filter/ViewFilterEngine;", "Lkotlinx/coroutines/N0;", "job", "Lkotlinx/coroutines/N0;", "Lkotlinx/coroutines/V;", "coroutine", "Lkotlinx/coroutines/V;", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Bitmap;", "Lg0/A;", "<set-?>", "bitmapSize$delegate", "Landroidx/compose/runtime/D0;", "getBitmapSize-YbymL2g", "()J", "setBitmapSize-ozmzZPI", "(J)V", "bitmapSize", "currentPhoto", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "getFilterEngine", "()Lcom/kakao/kandinsky/core/filter/ViewFilterEngine;", "filterEngine", "preview_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PreviewTextureLoader {
    public static final int $stable;
    private ViewFilterEngine _filterEngine;
    private Bitmap bitmap;
    private final D0 bitmapSize$delegate;
    private final V coroutine;
    private KDPhoto currentPhoto;
    private final GetBitmapUseCase getBitmapUseCase;
    private final GetViewFilterEngineUseCase getViewFilterEngineUseCase;
    private N0 job;

    public PreviewTextureLoader(GetBitmapUseCase getBitmapUseCase0, GetViewFilterEngineUseCase getViewFilterEngineUseCase0) {
        A.checkNotNullParameter(getBitmapUseCase0, "getBitmapUseCase");
        A.checkNotNullParameter(getViewFilterEngineUseCase0, "getViewFilterEngineUseCase");
        super();
        this.getBitmapUseCase = getBitmapUseCase0;
        this.getViewFilterEngineUseCase = getViewFilterEngineUseCase0;
        this._filterEngine = getViewFilterEngineUseCase0.invoke();
        this.job = Q0.Job$default(null, 1, null);
        this.coroutine = W.CoroutineScope(j0.getIO());
        this.bitmapSize$delegate = S1.mutableStateOf$default(g0.A.box-impl(g0.A.Companion.getZero-YbymL2g()), null, 2, null);
        this.currentPhoto = KDPhoto.Companion.getEmpty();
    }

    private final void clear() {
        L0.cancel$default(this.job, null, 1, null);
        this.bitmap = null;
        this.setBitmapSize-ozmzZPI(g0.A.Companion.getZero-YbymL2g());
        this.currentPhoto = KDPhoto.Companion.getEmpty();
    }

    public final void deleteEngine() {
        this.clear();
        com.kakao.kandinsky.preview.ui.PreviewTextureLoader.deleteEngine.1 previewTextureLoader$deleteEngine$10 = new p(null) {
            int label;

            {
                PreviewTextureLoader.this = previewTextureLoader0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.preview.ui.PreviewTextureLoader.deleteEngine.1(PreviewTextureLoader.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.preview.ui.PreviewTextureLoader.deleteEngine.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        ViewFilterEngine viewFilterEngine0 = PreviewTextureLoader.this.getFilterEngine();
                        this.label = 1;
                        return viewFilterEngine0.delete(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        l.launch$default(this.coroutine, null, null, previewTextureLoader$deleteEngine$10, 3, null);
    }

    public final long getBitmapSize-YbymL2g() {
        return ((g0.A)this.bitmapSize$delegate.getValue()).unbox-impl();
    }

    private final ViewFilterEngine getFilterEngine() {
        ViewFilterEngine viewFilterEngine0;
        __monitor_enter(this);
        try {
            if(this._filterEngine.isActive()) {
                viewFilterEngine0 = this._filterEngine;
            }
            else {
                viewFilterEngine0 = this.getViewFilterEngineUseCase.invoke();
                this._filterEngine = viewFilterEngine0;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return viewFilterEngine0;
    }

    public final void loadPhotoBitmap(KDPhoto kDPhoto0, Size size0) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        A.checkNotNullParameter(size0, "screenSize");
        this.clear();
        D d0 = Q0.Job$default(null, 1, null);
        this.job = d0;
        com.kakao.kandinsky.preview.ui.PreviewTextureLoader.loadPhotoBitmap.1 previewTextureLoader$loadPhotoBitmap$10 = new p(size0, this, null) {
            final KDPhoto $photo;
            final Size $screenSize;
            Object L$0;
            int label;

            {
                this.$photo = kDPhoto0;
                this.$screenSize = size0;
                PreviewTextureLoader.this = previewTextureLoader0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.preview.ui.PreviewTextureLoader.loadPhotoBitmap.1(this.$photo, this.$screenSize, PreviewTextureLoader.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.preview.ui.PreviewTextureLoader.loadPhotoBitmap.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                PreviewTextureLoader previewTextureLoader1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(!T.isBlank(this.$photo.getOriginalUri()) && this.$screenSize.getWidth() > 0 && this.$screenSize.getHeight() > 0) {
                            PreviewTextureLoader previewTextureLoader0 = PreviewTextureLoader.this;
                            this.L$0 = previewTextureLoader0;
                            this.label = 1;
                            Object object2 = previewTextureLoader0.getBitmapUseCase.invoke(this.$photo.getOriginalUri(), this.$screenSize, this);
                            if(object2 == object1) {
                                return object1;
                            }
                            previewTextureLoader1 = previewTextureLoader0;
                            object0 = object2;
                            goto label_16;
                        }
                        break;
                    }
                    case 1: {
                        previewTextureLoader1 = (PreviewTextureLoader)this.L$0;
                        r.throwOnFailure(object0);
                    label_16:
                        previewTextureLoader1.bitmap = (Bitmap)object0;
                        Bitmap bitmap0 = PreviewTextureLoader.this.bitmap;
                        long v = bitmap0 == null ? g0.A.Companion.getZero-YbymL2g() : B.IntSize(bitmap0.getWidth(), bitmap0.getHeight());
                        PreviewTextureLoader.this.setBitmapSize-ozmzZPI(v);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        };
        l.launch$default(this.coroutine, d0, null, previewTextureLoader$loadPhotoBitmap$10, 2, null);
    }

    public final void removeSurfaceInfo() {
        N0 n00 = this.job;
        com.kakao.kandinsky.preview.ui.PreviewTextureLoader.removeSurfaceInfo.1 previewTextureLoader$removeSurfaceInfo$10 = new p(null) {
            int label;

            {
                PreviewTextureLoader.this = previewTextureLoader0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.preview.ui.PreviewTextureLoader.removeSurfaceInfo.1(PreviewTextureLoader.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.preview.ui.PreviewTextureLoader.removeSurfaceInfo.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        ViewFilterEngine viewFilterEngine0 = PreviewTextureLoader.this.getFilterEngine();
                        this.label = 1;
                        return viewFilterEngine0.updateOutput(null, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        l.launch$default(this.coroutine, n00, null, previewTextureLoader$removeSurfaceInfo$10, 2, null);
    }

    public final void setBitmapSize-ozmzZPI(long v) {
        g0.A a0 = g0.A.box-impl(v);
        this.bitmapSize$delegate.setValue(a0);
    }

    private final Object update(ViewFilterEngine viewFilterEngine0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, d d0) {
        ViewFilterEngine viewFilterEngine1;
        KDPhoto kDPhoto3;
        Blur blur0;
        boolean z1;
        KDPhoto kDPhoto4;
        KDPhoto kDPhoto6;
        Object object4;
        ArrayList arrayList0;
        com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update.1 previewTextureLoader$update$10;
        KDPhoto kDPhoto2 = kDPhoto0;
        if(d0 instanceof com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update.1) {
            previewTextureLoader$update$10 = (com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update.1)d0;
            int v = previewTextureLoader$update$10.label;
            if((v & 0x80000000) == 0) {
                previewTextureLoader$update$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        PreviewTextureLoader.this = previewTextureLoader0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PreviewTextureLoader.this.update(null, null, null, this);
                    }
                };
            }
            else {
                previewTextureLoader$update$10.label = v ^ 0x80000000;
            }
        }
        else {
            previewTextureLoader$update$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    PreviewTextureLoader.this = previewTextureLoader0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PreviewTextureLoader.this.update(null, null, null, this);
                }
            };
        }
        Object object0 = previewTextureLoader$update$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(previewTextureLoader$update$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(A.areEqual((kDPhoto2 == null ? null : kDPhoto0.getFilter()), kDPhoto1.getFilter())) {
                    kDPhoto6 = kDPhoto1;
                    z1 = false;
                }
                else {
                    previewTextureLoader$update$10.L$0 = viewFilterEngine0;
                    previewTextureLoader$update$10.L$1 = kDPhoto2;
                    kDPhoto6 = kDPhoto1;
                    previewTextureLoader$update$10.L$2 = kDPhoto6;
                    previewTextureLoader$update$10.label = 1;
                    if(viewFilterEngine0.updateFilter(kDPhoto1.getFilter(), previewTextureLoader$update$10) == object1) {
                        return object1;
                    }
                    z1 = true;
                }
            label_55:
                if(A.areEqual((kDPhoto2 == null ? null : O7.a.boxFloat(kDPhoto2.getFilterIntensity())), kDPhoto6.getFilterIntensity())) {
                    viewFilterEngine1 = viewFilterEngine0;
                    kDPhoto4 = kDPhoto6;
                }
                else {
                    previewTextureLoader$update$10.L$0 = viewFilterEngine0;
                    previewTextureLoader$update$10.L$1 = kDPhoto2;
                    previewTextureLoader$update$10.L$2 = kDPhoto6;
                    previewTextureLoader$update$10.label = 2;
                    if(viewFilterEngine0.updateFilterIntensity(kDPhoto6.getFilterIntensity(), previewTextureLoader$update$10) == object1) {
                        return object1;
                    }
                    viewFilterEngine1 = viewFilterEngine0;
                    kDPhoto4 = kDPhoto6;
                    z1 = true;
                }
            label_68:
                if(!A.areEqual((kDPhoto2 == null ? null : kDPhoto2.getEffect()), kDPhoto4.getEffect())) {
                    previewTextureLoader$update$10.L$0 = viewFilterEngine1;
                    previewTextureLoader$update$10.L$1 = kDPhoto2;
                    previewTextureLoader$update$10.L$2 = kDPhoto4;
                    previewTextureLoader$update$10.label = 3;
                    if(viewFilterEngine1.updateEffect(kDPhoto4.getEffect(), previewTextureLoader$update$10) == object1) {
                        return object1;
                    }
                    z1 = true;
                }
            label_76:
                if(A.areEqual((kDPhoto2 == null ? null : kDPhoto2.getDecorationList()), kDPhoto4.getDecorationList())) {
                    z = z1;
                }
                else {
                    if(kDPhoto2 == null) {
                        arrayList0 = null;
                    }
                    else {
                        D8.l l0 = kDPhoto2.getDecorationList();
                        if(l0 == null) {
                            arrayList0 = null;
                        }
                        else {
                            arrayList0 = new ArrayList();
                            for(Object object2: l0) {
                                if(object2 instanceof Mosaic) {
                                    arrayList0.add(object2);
                                }
                            }
                        }
                    }
                    ArrayList arrayList1 = new ArrayList();
                    for(Object object3: kDPhoto4.getDecorationList()) {
                        if(object3 instanceof Mosaic) {
                            arrayList1.add(object3);
                        }
                    }
                    if(kDPhoto2 == null) {
                        object4 = null;
                    }
                    else {
                        D8.l l1 = kDPhoto2.getDecorationList();
                        if(l1 == null) {
                            object4 = null;
                        }
                        else {
                            t t0 = s0.asSequence(l1);
                            if(t0 == null) {
                                object4 = null;
                            }
                            else {
                                t t1 = SequencesKt___SequencesKt.filter(t0, com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.1.INSTANCE);
                                A.checkNotNull(t1, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
                                object4 = t1 == null ? null : ((Blur)SequencesKt___SequencesKt.firstOrNull(t1));
                            }
                        }
                    }
                    t t2 = SequencesKt___SequencesKt.filter(s0.asSequence(kDPhoto4.getDecorationList()), com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.2.INSTANCE);
                    A.checkNotNull(t2, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
                    Blur blur1 = (Blur)SequencesKt___SequencesKt.firstOrNull(t2);
                    if(A.areEqual(arrayList0, arrayList1) && A.areEqual(object4, blur1)) {
                        return O7.a.boxBoolean(z1);
                    }
                    Size size0 = SizeExtensionKt.toAndroidSize-ozmzZPI(kDPhoto4.getBitmapSize-YbymL2g());
                    previewTextureLoader$update$10.L$0 = viewFilterEngine1;
                    previewTextureLoader$update$10.L$1 = kDPhoto4;
                    previewTextureLoader$update$10.L$2 = blur1;
                    previewTextureLoader$update$10.label = 4;
                    if(viewFilterEngine1.updateMosaic(arrayList1, size0, previewTextureLoader$update$10) == object1) {
                        return object1;
                    }
                    kDPhoto3 = kDPhoto4;
                    blur0 = blur1;
                label_128:
                    Size size1 = SizeExtensionKt.toAndroidSize-ozmzZPI(kDPhoto3.getBitmapSize-YbymL2g());
                    previewTextureLoader$update$10.L$0 = null;
                    previewTextureLoader$update$10.L$1 = null;
                    previewTextureLoader$update$10.L$2 = null;
                    previewTextureLoader$update$10.label = 5;
                    if(viewFilterEngine1.updateBlur(blur0, size1, previewTextureLoader$update$10) == object1) {
                        return object1;
                    }
                }
                break;
            }
            case 1: {
                KDPhoto kDPhoto5 = (KDPhoto)previewTextureLoader$update$10.L$2;
                kDPhoto2 = (KDPhoto)previewTextureLoader$update$10.L$1;
                ViewFilterEngine viewFilterEngine2 = (ViewFilterEngine)previewTextureLoader$update$10.L$0;
                r.throwOnFailure(object0);
                kDPhoto6 = kDPhoto5;
                viewFilterEngine0 = viewFilterEngine2;
                z1 = true;
                goto label_55;
            }
            case 2: {
                kDPhoto4 = (KDPhoto)previewTextureLoader$update$10.L$2;
                kDPhoto2 = (KDPhoto)previewTextureLoader$update$10.L$1;
                viewFilterEngine1 = (ViewFilterEngine)previewTextureLoader$update$10.L$0;
                r.throwOnFailure(object0);
                z1 = true;
                goto label_68;
            }
            case 3: {
                kDPhoto4 = (KDPhoto)previewTextureLoader$update$10.L$2;
                kDPhoto2 = (KDPhoto)previewTextureLoader$update$10.L$1;
                viewFilterEngine1 = (ViewFilterEngine)previewTextureLoader$update$10.L$0;
                r.throwOnFailure(object0);
                z1 = true;
                goto label_76;
            }
            case 4: {
                blur0 = (Blur)previewTextureLoader$update$10.L$2;
                kDPhoto3 = (KDPhoto)previewTextureLoader$update$10.L$1;
                viewFilterEngine1 = (ViewFilterEngine)previewTextureLoader$update$10.L$0;
                r.throwOnFailure(object0);
                goto label_128;
            }
            case 5: {
                r.throwOnFailure(object0);
                return O7.a.boxBoolean(true);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return O7.a.boxBoolean(z);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\u0010\u0007\u001A\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"R", "", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;", "kotlin/sequences/E", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.1 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.1 INSTANCE;

            static {
                com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.1.INSTANCE = new com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.1();
            }

            public com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.1() {
                super(1);
            }

            public final Boolean invoke(Object object0) {
                return Boolean.valueOf(object0 instanceof Blur);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\u0010\u0007\u001A\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u00012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"R", "", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;", "kotlin/sequences/E", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.2 extends Lambda implements U7.l {
            public static final com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.2 INSTANCE;

            static {
                com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.2.INSTANCE = new com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.2();
            }

            public com.kakao.kandinsky.preview.ui.PreviewTextureLoader.update..inlined.filterIsInstance.2() {
                super(1);
            }

            public final Boolean invoke(Object object0) {
                return Boolean.valueOf(object0 instanceof Blur);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }

    }

    public static Object update$default(PreviewTextureLoader previewTextureLoader0, ViewFilterEngine viewFilterEngine0, KDPhoto kDPhoto0, KDPhoto kDPhoto1, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            kDPhoto0 = null;
        }
        return previewTextureLoader0.update(viewFilterEngine0, kDPhoto0, kDPhoto1, d0);
    }

    public final void updatePhoto(KDPhoto kDPhoto0) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        N0 n00 = this.job;
        com.kakao.kandinsky.preview.ui.PreviewTextureLoader.updatePhoto.1 previewTextureLoader$updatePhoto$10 = new p(kDPhoto0, null) {
            final KDPhoto $photo;
            int label;

            {
                PreviewTextureLoader.this = previewTextureLoader0;
                this.$photo = kDPhoto0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.preview.ui.PreviewTextureLoader.updatePhoto.1(PreviewTextureLoader.this, this.$photo, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.preview.ui.PreviewTextureLoader.updatePhoto.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        ViewFilterEngine viewFilterEngine0 = PreviewTextureLoader.this.getFilterEngine();
                        com.kakao.kandinsky.preview.ui.PreviewTextureLoader.updatePhoto.1.1 previewTextureLoader$updatePhoto$1$10 = new p(this.$photo, null) {
                            final KDPhoto $photo;
                            private Object L$0;
                            int label;

                            {
                                PreviewTextureLoader.this = previewTextureLoader0;
                                this.$photo = kDPhoto0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new com.kakao.kandinsky.preview.ui.PreviewTextureLoader.updatePhoto.1.1(PreviewTextureLoader.this, this.$photo, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(ViewFilterEngine viewFilterEngine0, d d0) {
                                return ((com.kakao.kandinsky.preview.ui.PreviewTextureLoader.updatePhoto.1.1)this.create(viewFilterEngine0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((ViewFilterEngine)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        object0 = PreviewTextureLoader.this.update(((ViewFilterEngine)this.L$0), PreviewTextureLoader.this.currentPhoto, this.$photo, this);
                                        if(object0 == object1) {
                                            return object1;
                                        }
                                        break;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                PreviewTextureLoader.this.currentPhoto = this.$photo;
                                return O7.a.boxBoolean(((Boolean)object0).booleanValue());
                            }
                        };
                        this.label = 1;
                        return ViewFilterEngine.updateAndExecute$default(viewFilterEngine0, previewTextureLoader$updatePhoto$1$10, null, this, 2, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        l.launch$default(this.coroutine, n00, null, previewTextureLoader$updatePhoto$10, 2, null);
    }

    public final void updateSurfaceInfo(SurfaceTexture surfaceTexture0, int v, int v1) {
        A.checkNotNullParameter(surfaceTexture0, "surface");
        N0 n00 = this.job;
        com.kakao.kandinsky.preview.ui.PreviewTextureLoader.updateSurfaceInfo.1 previewTextureLoader$updateSurfaceInfo$10 = new p(surfaceTexture0, v, v1, null) {
            final int $height;
            final SurfaceTexture $surface;
            final int $width;
            int label;

            {
                PreviewTextureLoader.this = previewTextureLoader0;
                this.$surface = surfaceTexture0;
                this.$width = v;
                this.$height = v1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.kandinsky.preview.ui.PreviewTextureLoader.updateSurfaceInfo.1(PreviewTextureLoader.this, this.$surface, this.$width, this.$height, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.kandinsky.preview.ui.PreviewTextureLoader.updateSurfaceInfo.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        ViewFilterEngine viewFilterEngine0 = PreviewTextureLoader.this.getFilterEngine();
                        this.label = 1;
                        if(viewFilterEngine0.updateOutput(this.$surface, this) == object1) {
                            return object1;
                        }
                    label_16:
                        ViewFilterEngine viewFilterEngine1 = PreviewTextureLoader.this.getFilterEngine();
                        this.label = 2;
                        if(viewFilterEngine1.updateOutputSize(this.$width, this.$height, this) == object1) {
                            return object1;
                        }
                    label_20:
                        ViewFilterEngine viewFilterEngine2 = PreviewTextureLoader.this.getFilterEngine();
                        this.label = 3;
                        if(viewFilterEngine2.updateInput(PreviewTextureLoader.this.bitmap, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        goto label_16;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        goto label_20;
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 4: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                ViewFilterEngine viewFilterEngine3 = PreviewTextureLoader.this.getFilterEngine();
                this.label = 4;
                return ViewFilterEngine.updateAndExecute$default(viewFilterEngine3, null, null, this, 3, null) == object1 ? object1 : L.INSTANCE;
            }
        };
        l.launch$default(this.coroutine, n00, null, previewTextureLoader$updateSurfaceInfo$10, 2, null);
    }
}

