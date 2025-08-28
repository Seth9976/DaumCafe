package com.kakao.kandinsky.base;

import O.l;
import O7.a;
import U7.p;
import androidx.lifecycle.D0;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0007\b\'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001A\u00020\u00072\u0006\u0010\u0006\u001A\u00020\u0005H\u0096\u0001¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001A\u00020\u00072\u0012\u0010\u000F\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000E¢\u0006\u0004\b\u0010\u0010\u0011R\u001A\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\n0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001D\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\n0\u00158\u0006¢\u0006\f\n\u0004\b\u000B\u0010\u0016\u001A\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001A\u00020\n8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0019\u0010\u001AR\u001D\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001C0\u001B8\u0006¢\u0006\f\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001F\u0010 R\u001A\u0010\"\u001A\b\u0012\u0004\u0012\u00020\u00050\u00158\u0016X\u0096\u0005¢\u0006\u0006\u001A\u0004\b!\u0010\u0018¨\u0006#"}, d2 = {"Lcom/kakao/kandinsky/base/KDFeatureViewModel;", "Landroidx/lifecycle/D0;", "Lcom/kakao/kandinsky/base/ImageDisplayBounds;", "<init>", "()V", "LO/l;", "rect", "Lkotlin/L;", "updateImageDisplayBounds", "(LO/l;)V", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "photo", "setPhoto", "(Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;)V", "Lkotlin/Function1;", "function", "updatePhoto", "(LU7/l;)V", "Lkotlinx/coroutines/flow/P;", "_photo", "Lkotlinx/coroutines/flow/P;", "Lkotlinx/coroutines/flow/e0;", "Lkotlinx/coroutines/flow/e0;", "getPhoto", "()Lkotlinx/coroutines/flow/e0;", "savedPhoto", "Lcom/kakao/kandinsky/core/kdphoto/KDPhoto;", "Lkotlinx/coroutines/flow/h;", "", "changed", "Lkotlinx/coroutines/flow/h;", "getChanged", "()Lkotlinx/coroutines/flow/h;", "getImageDisplayBounds", "imageDisplayBounds", "base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class KDFeatureViewModel extends D0 implements ImageDisplayBounds {
    private final ImageDisplayBoundsImpl $$delegate_0;
    public static final int $stable = 8;
    private final P _photo;
    private final h changed;
    private final e0 photo;
    private KDPhoto savedPhoto;

    public KDFeatureViewModel() {
        super();
        this.$$delegate_0 = new ImageDisplayBoundsImpl();
        P p0 = f0.MutableStateFlow(KDPhoto.Companion.getEmpty());
        this._photo = p0;
        this.photo = j.asStateFlow(p0);
        this.savedPhoto = KDPhoto.Companion.getEmpty();
        this.changed = j.mapLatest(p0, new p(null) {
            Object L$0;
            int label;

            {
                KDFeatureViewModel.this = kDFeatureViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new com.kakao.kandinsky.base.KDFeatureViewModel.changed.1(KDFeatureViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(KDPhoto kDPhoto0, d d0) {
                return ((com.kakao.kandinsky.base.KDFeatureViewModel.changed.1)this.create(kDPhoto0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((KDPhoto)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return a.boxBoolean(!A.areEqual(((KDPhoto)this.L$0), KDFeatureViewModel.access$getSavedPhoto$p(KDFeatureViewModel.this)));
            }
        });
    }

    public static final KDPhoto access$getSavedPhoto$p(KDFeatureViewModel kDFeatureViewModel0) {
        return kDFeatureViewModel0.savedPhoto;
    }

    public final h getChanged() {
        return this.changed;
    }

    @Override  // com.kakao.kandinsky.base.ImageDisplayBounds
    public e0 getImageDisplayBounds() {
        return this.$$delegate_0.getImageDisplayBounds();
    }

    public final e0 getPhoto() {
        return this.photo;
    }

    public void setPhoto(KDPhoto kDPhoto0) {
        A.checkNotNullParameter(kDPhoto0, "photo");
        this.savedPhoto = kDPhoto0;
        P p0 = this._photo;
        do {
            Object object0 = ((StateFlowImpl)p0).getValue();
            KDPhoto kDPhoto1 = (KDPhoto)object0;
        }
        while(!((StateFlowImpl)p0).compareAndSet(object0, kDPhoto0));
    }

    @Override  // com.kakao.kandinsky.base.ImageDisplayBounds
    public void updateImageDisplayBounds(l l0) {
        A.checkNotNullParameter(l0, "rect");
        this.$$delegate_0.updateImageDisplayBounds(l0);
    }

    public final void updatePhoto(U7.l l0) {
        A.checkNotNullParameter(l0, "function");
        P p0 = this._photo;
        do {
            Object object0 = ((StateFlowImpl)p0).getValue();
        }
        while(!((StateFlowImpl)p0).compareAndSet(object0, l0.invoke(object0)));
    }
}

