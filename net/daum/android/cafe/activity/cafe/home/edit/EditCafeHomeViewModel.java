package net.daum.android.cafe.activity.cafe.home.edit;

import Ac.c;
import U7.p;
import Vc.q0;
import Vc.u0;
import android.content.Context;
import androidx.lifecycle.X;
import java.util.ArrayList;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.cafe.home.CafeProfileRepository.CafeProfileImageType;
import net.daum.android.cafe.activity.cafe.home.n;
import net.daum.android.cafe.activity.cafe.home.r;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.t;

public final class EditCafeHomeViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final t r;
    public final X s;
    public r t;

    public EditCafeHomeViewModel() {
        super(null, 1, null);
        s s0 = new s(null, null, null, null, null, null, false, false, 0xFF, null);
        this.r = CafeFlow.Companion.stateFlow(s0);
        this.s = new X(l.INSTANCE);
    }

    public final void b(String s, String s1) {
        s s2 = (s)this.invoke(this.r);
        r r0 = this.t;
        if(r0 != null) {
            r0.updateCafeImages(s, s1, new u(this, s, s1, s2), new net.daum.android.cafe.activity.cafe.home.edit.t(this, 1));
        }
    }

    public final void cancelUploads() {
        r r0 = this.t;
        if(r0 != null) {
            r0.cancelUploads();
        }
        this.s.setValue(l.INSTANCE);
    }

    public final void confirmEditHome(Context context0) {
        A.checkNotNullParameter(context0, "context");
        s s0 = (s)this.invoke(this.r);
        boolean z = s0.iconImageChanged();
        boolean z1 = s0.homeImageChanged();
        boolean z2 = false;
        boolean z3 = z && !s0.isDefaultIconImage();
        if(z1 && !s0.isDefaultHomeImage()) {
            z2 = true;
        }
        if(!z && !z1) {
            this.s.setValue(k.INSTANCE);
            return;
        }
        if(!z3 && !z2) {
            this.b(s0.getCurrentIconImage(), s0.getCurrentHomeImage());
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        if(z3) {
            arrayList0.add(new n(s0.getCurrentIconImage(), CafeProfileRepository.CafeProfileImageType.Icon));
        }
        if(z2) {
            arrayList0.add(new n(s0.getCurrentHomeImage(), CafeProfileRepository.CafeProfileImageType.Home));
        }
        r r0 = this.t;
        if(r0 != null) {
            r0.uploadCafeProfileImages(context0, arrayList0, new net.daum.android.cafe.activity.cafe.home.edit.t(this, 0), new q0(z3, s0, z2, this), new c(this, 28), new u0(this, 3));
        }
    }

    public final X getEditCafeHomeStatus() {
        return this.s;
    }

    public final t getUiState() {
        return this.r;
    }

    public final boolean hasCustomHomeImage() {
        return !((s)this.invoke(this.r)).isDefaultHomeImage();
    }

    public final boolean hasCustomIconImage() {
        return !((s)this.invoke(this.r)).isDefaultIconImage();
    }

    public final N0 init(CafeDataModel cafeDataModel0, String s, String s1) {
        A.checkNotNullParameter(cafeDataModel0, "cafeDataModel");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "grpId");
        return CafeStateViewModel.launch$default(this, null, new p(s, s1, cafeDataModel0, null) {
            final CafeDataModel $cafeDataModel;
            final String $grpCode;
            final String $grpId;
            int label;

            {
                EditCafeHomeViewModel.this = editCafeHomeViewModel0;
                this.$grpCode = s;
                this.$grpId = s1;
                this.$cafeDataModel = cafeDataModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel.init.1(EditCafeHomeViewModel.this, this.$grpCode, this.$grpId, this.$cafeDataModel, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel.init.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        r r0 = new r(this.$grpCode, this.$grpId);
                        EditCafeHomeViewModel.this.t = r0;
                        s s0 = s.Companion.from(this.$cafeDataModel);
                        this.label = 1;
                        return EditCafeHomeViewModel.this.emit(EditCafeHomeViewModel.this.getUiState(), s0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 onDeleteHomeImage() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                EditCafeHomeViewModel.this = editCafeHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel.onDeleteHomeImage.1(EditCafeHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel.onDeleteHomeImage.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        s s0 = ((s)EditCafeHomeViewModel.this.invoke(EditCafeHomeViewModel.this.getUiState())).deleteHomeImage();
                        this.label = 1;
                        return EditCafeHomeViewModel.this.emit(EditCafeHomeViewModel.this.getUiState(), s0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 onDeleteIconImage() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                EditCafeHomeViewModel.this = editCafeHomeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel.onDeleteIconImage.1(EditCafeHomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel.onDeleteIconImage.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        s s0 = ((s)EditCafeHomeViewModel.this.invoke(EditCafeHomeViewModel.this.getUiState())).deleteIconImage();
                        this.label = 1;
                        return EditCafeHomeViewModel.this.emit(EditCafeHomeViewModel.this.getUiState(), s0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 onUpdateHomeImage(String s) {
        A.checkNotNullParameter(s, "homeImage");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $homeImage;
            int label;

            {
                EditCafeHomeViewModel.this = editCafeHomeViewModel0;
                this.$homeImage = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel.onUpdateHomeImage.1(EditCafeHomeViewModel.this, this.$homeImage, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel.onUpdateHomeImage.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        s s0 = ((s)EditCafeHomeViewModel.this.invoke(EditCafeHomeViewModel.this.getUiState())).updateHomeImage(this.$homeImage);
                        this.label = 1;
                        return EditCafeHomeViewModel.this.emit(EditCafeHomeViewModel.this.getUiState(), s0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 onUpdateIconImage(String s) {
        A.checkNotNullParameter(s, "iconImage");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $iconImage;
            int label;

            {
                EditCafeHomeViewModel.this = editCafeHomeViewModel0;
                this.$iconImage = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel.onUpdateIconImage.1(EditCafeHomeViewModel.this, this.$iconImage, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.home.edit.EditCafeHomeViewModel.onUpdateIconImage.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        s s0 = ((s)EditCafeHomeViewModel.this.invoke(EditCafeHomeViewModel.this.getUiState())).updateIconImage(this.$iconImage);
                        this.label = 1;
                        return EditCafeHomeViewModel.this.emit(EditCafeHomeViewModel.this.getUiState(), s0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }
}

