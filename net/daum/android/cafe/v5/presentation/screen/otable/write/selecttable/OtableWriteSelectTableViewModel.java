package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.p;
import java.util.ArrayList;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.external.tiara.x;
import net.daum.android.cafe.v5.domain.usecase.user.GetWriteSelectTableUseCase;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableInfo;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableItem;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableListType;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001CB/\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001A\u00020\u0007\u0012\b\b\u0001\u0010\b\u001A\u00020\u0007\u0012\b\b\u0001\u0010\t\u001A\u00020\u0007¢\u0006\u0004\b\n\u0010\u000BJ\u0006\u0010\u0014\u001A\u00020\u0015J\u0018\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u00192\u0006\u0010\u001A\u001A\u00020\u001BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\b\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\t\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000FR\u0010\u0010\u0012\u001A\u0004\u0018\u00010\u0013X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/selecttable/OtableWriteSelectTableViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/selecttable/OcafeWriteSelectTableUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/selecttable/OcafeWriteSelectTableUiEvent;", "getWriteSelectTableUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/user/GetWriteSelectTableUseCase;", "title", "", "content", "selectTableActionPositionName", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/user/GetWriteSelectTableUseCase;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGetWriteSelectTableUseCase", "()Lnet/daum/android/cafe/v5/domain/usecase/user/GetWriteSelectTableUseCase;", "getTitle", "()Ljava/lang/String;", "getContent", "getSelectTableActionPositionName", "toSomePlaceInfo", "Lnet/daum/android/cafe/external/tiara/ToSomePlaceInfo;", "fetchTableList", "Lkotlinx/coroutines/Job;", "selectTable", "", "writeSelectTableListType", "Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableListType;", "table", "Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableInfo;", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableWriteSelectTableViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final GetWriteSelectTableUseCase r;
    public final String s;
    public final String t;
    public final String u;
    public x v;

    public OtableWriteSelectTableViewModel(GetWriteSelectTableUseCase getWriteSelectTableUseCase0, String s, String s1, String s2) {
        A.checkNotNullParameter(getWriteSelectTableUseCase0, "getWriteSelectTableUseCase");
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(s2, "selectTableActionPositionName");
        super(new f(null, 1, null));
        this.r = getWriteSelectTableUseCase0;
        this.s = s;
        this.t = s1;
        this.u = s2;
    }

    public final N0 fetchTableList() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableWriteSelectTableViewModel.this = otableWriteSelectTableViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel.fetchTableList.1(OtableWriteSelectTableViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel.fetchTableList.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        q q0 = new q(OtableWriteSelectTableViewModel.this, 0);
                        h h0 = CafeStateStoreFlow.stateValueFlow$default(OtableWriteSelectTableViewModel.this, null, q0, 1, null);
                        net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel.fetchTableList.1.2 otableWriteSelectTableViewModel$fetchTableList$1$20 = new U7.q() {
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                super(3, d0);
                            }

                            @Override  // U7.q
                            public Object invoke(Object object0, Object object1, Object object2) {
                                return this.invoke(((f)object0), ((WriteSelectTableItem)object1), ((d)object2));
                            }

                            public final Object invoke(f f0, WriteSelectTableItem writeSelectTableItem0, d d0) {
                                net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel.fetchTableList.1.2 otableWriteSelectTableViewModel$fetchTableList$1$20 = new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel.fetchTableList.1.2(d0);
                                otableWriteSelectTableViewModel$fetchTableList$1$20.L$0 = f0;
                                otableWriteSelectTableViewModel$fetchTableList$1$20.L$1 = writeSelectTableItem0;
                                return otableWriteSelectTableViewModel$fetchTableList$1$20.invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                f f0 = (f)this.L$0;
                                WriteSelectTableItem writeSelectTableItem0 = (WriteSelectTableItem)this.L$1;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                return f0.copy(writeSelectTableItem0);
                            }
                        };
                        h h1 = OtableWriteSelectTableViewModel.this.mapIfSuccess(h0, otableWriteSelectTableViewModel$fetchTableList$1$20);
                        this.label = 1;
                        return OtableWriteSelectTableViewModel.this.collectAndSetState(h1, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }

                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel$fetchTableList$1$1$1", f = "OtableWriteSelectTableViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableItem;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel.fetchTableList.1.1.1 extends SuspendLambda implements p {
                    Object L$0;
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel.fetchTableList.1.1.1(OtableWriteSelectTableViewModel otableWriteSelectTableViewModel0, d d0) {
                        OtableWriteSelectTableViewModel.this = otableWriteSelectTableViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel.fetchTableList.1.1.1(OtableWriteSelectTableViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((WriteSelectTableItem)object0), ((d)object1));
                    }

                    public final Object invoke(WriteSelectTableItem writeSelectTableItem0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel.fetchTableList.1.1.1)this.create(writeSelectTableItem0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        WriteSelectTableItem writeSelectTableItem0 = (WriteSelectTableItem)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        OtableWriteSelectTableViewModel otableWriteSelectTableViewModel0 = OtableWriteSelectTableViewModel.this;
                        Iterable iterable0 = writeSelectTableItem0.getRecommendTables();
                        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                        for(Object object1: iterable0) {
                            arrayList0.add(String.valueOf(((WriteSelectTableInfo)object1).getTableId()));
                        }
                        otableWriteSelectTableViewModel0.v = new x(arrayList0, new net.daum.android.cafe.external.tiara.f(writeSelectTableItem0.getTitle(), writeSelectTableItem0.getParsedContent()));
                        return L.INSTANCE;
                    }
                }

            }

            private static final h invokeSuspend$lambda$0(OtableWriteSelectTableViewModel otableWriteSelectTableViewModel0) {
                return otableWriteSelectTableViewModel0.onSuccess(otableWriteSelectTableViewModel0.showLoading(otableWriteSelectTableViewModel0.getGetWriteSelectTableUseCase().invoke(otableWriteSelectTableViewModel0.getTitle(), otableWriteSelectTableViewModel0.getContent())), new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableViewModel.fetchTableList.1.1.1(otableWriteSelectTableViewModel0, null));
            }
        }, 1, null);
    }

    public final String getContent() {
        return this.t;
    }

    public final GetWriteSelectTableUseCase getGetWriteSelectTableUseCase() {
        return this.r;
    }

    public final String getSelectTableActionPositionName() {
        return this.u;
    }

    public final String getTitle() {
        return this.s;
    }

    public final void selectTable(WriteSelectTableListType writeSelectTableListType0, WriteSelectTableInfo writeSelectTableInfo0) {
        A.checkNotNullParameter(writeSelectTableInfo0, "table");
        this.setEvent(new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.d(writeSelectTableInfo0, writeSelectTableListType0, this.v, this.u));
    }
}

