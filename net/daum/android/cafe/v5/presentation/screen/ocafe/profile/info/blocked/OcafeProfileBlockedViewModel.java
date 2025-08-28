package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked;

import U7.l;
import U7.p;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.domain.model.BlockedProfilesResponseModel;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.EmptyModel;
import net.daum.android.cafe.v5.domain.usecase.block.f;
import net.daum.android.cafe.v5.domain.usecase.block.h;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u000E\u001A\u00020\u000FJ\u000E\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\u0013R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/blocked/OcafeProfileBlockedViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/blocked/OcafeProfileBlockedUiState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "getOtableProfileBlockedProfiles", "Lnet/daum/android/cafe/v5/domain/usecase/block/GetOcafeProfileBlockedUsersUseCase;", "unblockProfileUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeUnblockProfileUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/block/GetOcafeProfileBlockedUsersUseCase;Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeUnblockProfileUseCase;)V", "getGetOtableProfileBlockedProfiles", "()Lnet/daum/android/cafe/v5/domain/usecase/block/GetOcafeProfileBlockedUsersUseCase;", "getUnblockProfileUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/block/OcafeUnblockProfileUseCase;", "fetchBlockedProfiles", "", "unblockProfile", "Lkotlinx/coroutines/Job;", "profileId", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileBlockedViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final f r;
    public final h s;

    public OcafeProfileBlockedViewModel(f f0, h h0) {
        A.checkNotNullParameter(f0, "getOtableProfileBlockedProfiles");
        A.checkNotNullParameter(h0, "unblockProfileUseCase");
        super(new d(null, 0, 3, null));
        this.r = f0;
        this.s = h0;
    }

    public static final Object access$fetchBlockedProfiles$lambda$1$from(i i0, BlockedProfilesResponseModel blockedProfilesResponseModel0, kotlin.coroutines.d d0) {
        return i0.from(blockedProfilesResponseModel0);
    }

    public final void fetchBlockedProfiles() {
        this.launchInScopeWithState(this.mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(this, null, new e(this), 1, null), new q() {
            Object L$0;
            Object L$1;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((d)object0), ((j)object1), ((kotlin.coroutines.d)object2));
            }

            public final Object invoke(d d0, j j0, kotlin.coroutines.d d1) {
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.2 ocafeProfileBlockedViewModel$fetchBlockedProfiles$20 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.2(d1);
                ocafeProfileBlockedViewModel$fetchBlockedProfiles$20.L$0 = d0;
                ocafeProfileBlockedViewModel$fetchBlockedProfiles$20.L$1 = j0;
                return ocafeProfileBlockedViewModel$fetchBlockedProfiles$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                d d0 = (d)this.L$0;
                j j0 = (j)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return d.copy$default(d0, null, j0.getBlockProfileMaxCount(), 1, null);
            }
        }), new net.daum.android.cafe.v5.presentation.screen.home.composable.item.i(15));

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.1.1 extends AdaptedFunctionReference implements p {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.1.1(Object object0) {
                super(2, object0, i.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/BlockedProfilesResponseModel;)Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/blocked/OtableProfileBlockedProfilesResponse;", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((BlockedProfilesResponseModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(BlockedProfilesResponseModel blockedProfilesResponseModel0, kotlin.coroutines.d d0) {
                return OcafeProfileBlockedViewModel.access$fetchBlockedProfiles$lambda$1$from(((i)this.receiver), blockedProfilesResponseModel0, d0);
            }
        }


        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel$fetchBlockedProfiles$1$3", f = "OcafeProfileBlockedViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.1.3 extends SuspendLambda implements l {
            int label;

            public net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.1.3(kotlin.coroutines.d d0) {
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.1.3(d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.fetchBlockedProfiles.1.3)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return Companion.error$default(OcafeError.Companion, ErrorLayoutType.OCAFE_PROFILE_NO_BLOCKED_USER, null, 2, null);
            }
        }

    }

    public final f getGetOtableProfileBlockedProfiles() {
        return this.r;
    }

    public final h getUnblockProfileUseCase() {
        return this.s;
    }

    public final N0 unblockProfile(String s) {
        A.checkNotNullParameter(s, "profileId");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $profileId;
            Object L$0;
            Object L$1;
            int label;

            {
                OcafeProfileBlockedViewModel.this = ocafeProfileBlockedViewModel0;
                this.$profileId = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.unblockProfile.1(OcafeProfileBlockedViewModel.this, this.$profileId, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.unblockProfile.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                CafeAsyncStateFlow cafeAsyncStateFlow0;
                OcafeProfileBlockedViewModel ocafeProfileBlockedViewModel0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        ocafeProfileBlockedViewModel0 = OcafeProfileBlockedViewModel.this;
                        this.L$0 = ocafeProfileBlockedViewModel0;
                        this.L$1 = ocafeProfileBlockedViewModel0;
                        this.label = 1;
                        object0 = ocafeProfileBlockedViewModel0.getUnblockProfileUseCase().invoke(this.$profileId, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        cafeAsyncStateFlow0 = ocafeProfileBlockedViewModel0;
                        break;
                    }
                    case 1: {
                        ocafeProfileBlockedViewModel0 = (OcafeProfileBlockedViewModel)this.L$1;
                        cafeAsyncStateFlow0 = (CafeAsyncStateFlow)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                kotlinx.coroutines.flow.h h0 = ocafeProfileBlockedViewModel0.onSuccess(((kotlinx.coroutines.flow.h)object0), new p(null) {
                    int label;

                    {
                        OcafeProfileBlockedViewModel.this = ocafeProfileBlockedViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.unblockProfile.1.1(OcafeProfileBlockedViewModel.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((EmptyModel)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(EmptyModel emptyModel0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel.unblockProfile.1.1)this.create(emptyModel0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        OcafeProfileBlockedViewModel.this.fetchBlockedProfiles();
                        return L.INSTANCE;
                    }
                });
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                return CafeAsyncStateFlow.collectWithState$default(cafeAsyncStateFlow0, h0, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }
}

