package net.daum.android.cafe.activity.cafe.search;

import G9.b;
import G9.c;
import U7.p;
import androidx.lifecycle.r0;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Boards;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.o;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Initial;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError;

@Metadata(d1 = {"\u0000\u00AF\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001/\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B!\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0010\u00101\u001A\u0002022\b\u00103\u001A\u0004\u0018\u000104J\u0014\u00105\u001A\u0002062\f\u00107\u001A\b\u0012\u0004\u0012\u00020\u00180\u0017J\u0006\u00108\u001A\u000202J\u0006\u00109\u001A\u000206J@\u0010:\u001A\n\u0012\u0004\u0012\u000204\u0018\u00010\u00172(\b\u0002\u0010.\u001A\"\b\u0001\u0012\u0004\u0012\u00020<\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0=\u0012\u0006\u0012\u0004\u0018\u00010?0;j\u0002`@H\u0082@\u00A2\u0006\u0002\u0010AJ\u0012\u0010B\u001A\b\u0012\u0004\u0012\u0002040\u0017*\u00020CH\u0002J\f\u0010D\u001A\u00020>*\u000204H\u0002J\u0014\u0010E\u001A\u00020>*\u00020$2\u0006\u00103\u001A\u000204H\u0002J\u0006\u0010F\u001A\u000206J<\u0010G\u001A\u0004\u0018\u00010\u001D2(\b\u0002\u0010.\u001A\"\b\u0001\u0012\u0004\u0012\u00020<\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0=\u0012\u0006\u0012\u0004\u0018\u00010?0;j\u0002`@H\u0082@\u00A2\u0006\u0004\bH\u0010AR\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0011\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0010R\u001A\u0010\u0015\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001A\u0010\u0019\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001B0\u001A0\u0016X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001A\u0010\u001C\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001D0\u001A0\u0016X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020 0\u001F\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u001C\u0010#\u001A\u0004\u0018\u00010$X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b%\u0010&\"\u0004\b\'\u0010(R\u0017\u0010)\u001A\b\u0012\u0004\u0012\u00020+0*\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0010\u0010.\u001A\u00020/X\u0082\u0004\u00A2\u0006\u0004\n\u0002\u00100\u00A8\u0006I"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/search/SearchContentsViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "getBoardsUseCase", "Lnet/daum/android/cafe/activity/cafe/search/header/GetBoardsUseCase;", "getSearchableBoardsUseCase", "Lnet/daum/android/cafe/activity/cafe/search/header/GetSearchableBoardsUseCase;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/activity/cafe/search/header/GetBoardsUseCase;Lnet/daum/android/cafe/activity/cafe/search/header/GetSearchableBoardsUseCase;)V", "grpCode", "", "getGrpCode", "()Ljava/lang/String;", "selectedHeadCont", "getSelectedHeadCont", "selectedSortOption", "getSelectedSortOption", "selectedBoardListFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "", "Lnet/daum/android/cafe/activity/cafe/search/SearchContentsBoard;", "boardListForSingleSelect", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "Lnet/daum/android/cafe/activity/cafe/search/BoardListForSingleSelect;", "boardListForMultiSelect", "Lnet/daum/android/cafe/activity/cafe/search/BoardListForMultiSelect;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lnet/daum/android/cafe/activity/cafe/search/SearchContentsUiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "member", "Lnet/daum/android/cafe/model/Member;", "getMember", "()Lnet/daum/android/cafe/model/Member;", "setMember", "(Lnet/daum/android/cafe/model/Member;)V", "uiEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/activity/cafe/search/SearchContentsUiEvent;", "getUiEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "errorHandler", "net/daum/android/cafe/activity/cafe/search/SearchContentsViewModel$errorHandler$1", "Lnet/daum/android/cafe/activity/cafe/search/SearchContentsViewModel$errorHandler$1;", "setSelectedBoard", "", "board", "Lnet/daum/android/cafe/model/Board;", "setSelectedBoardList", "Lkotlinx/coroutines/Job;", "boardList", "loadBoardList", "showBoardSelectDialog", "getBoardList", "Lkotlin/Function2;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;", "Lkotlin/coroutines/Continuation;", "", "", "Lnet/daum/android/cafe/v5/presentation/base/ErrorHandleFunction;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterSearchableBoardList", "Lnet/daum/android/cafe/model/Boards;", "isSearchable", "hasSearchRole", "showBoardMultiSelectDialog", "getBoardListForMultiSelect", "getBoardListForMultiSelect-IeXbn0w", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchContentsViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public Member A;
    public final r B;
    public final SearchContentsViewModel.errorHandler.1 C;
    public final b r;
    public final c s;
    public final String t;
    public final String u;
    public final String v;
    public final t w;
    public final t x;
    public final t y;
    public final e0 z;

    public SearchContentsViewModel(r0 r00, b b0, c c0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(b0, "getBoardsUseCase");
        A.checkNotNullParameter(c0, "getSearchableBoardsUseCase");
        super(null, 1, null);
        this.r = b0;
        this.s = c0;
        this.t = (String)this.requireGet(r00, "GRPCODE");
        String s = (String)r00.get("HEADCONT");
        String s1 = "";
        if(s == null) {
            s = "";
        }
        this.u = s;
        String s2 = (String)r00.get("SORTOPTION");
        if(s2 != null) {
            s1 = s2;
        }
        this.v = s1;
        Board board0 = (Board)r00.get("BOARD");
        List list0 = h0.listOfNotNull(e.Companion.from(board0));
        t t0 = CafeFlow.Companion.stateFlow(list0);
        this.w = t0;
        t t1 = CafeFlow.Companion.stateFlow(Initial.INSTANCE);
        this.x = t1;
        t t2 = CafeFlow.Companion.stateFlow(Initial.INSTANCE);
        this.y = t2;
        h h0 = j.combine(t0, t1, t2, new U7.r() {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                super(4, d0);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                return this.invoke(((List)object0), ((CafeAsyncState)object1), ((CafeAsyncState)object2), ((d)object3));
            }

            public final Object invoke(List list0, CafeAsyncState cafeAsyncState0, CafeAsyncState cafeAsyncState1, d d0) {
                net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.uiState.1 searchContentsViewModel$uiState$10 = new net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.uiState.1(d0);
                searchContentsViewModel$uiState$10.L$0 = list0;
                searchContentsViewModel$uiState$10.L$1 = cafeAsyncState0;
                searchContentsViewModel$uiState$10.L$2 = cafeAsyncState1;
                return searchContentsViewModel$uiState$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list0 = (List)this.L$0;
                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$1;
                CafeAsyncState cafeAsyncState1 = (CafeAsyncState)this.L$2;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                s s0 = v.Companion;
                net.daum.android.cafe.activity.cafe.search.b b0 = (net.daum.android.cafe.activity.cafe.search.b)cafeAsyncState0.getData();
                List list1 = null;
                List list2 = b0 == null ? null : b0.unbox-impl();
                Board board0 = list2 == null ? null : net.daum.android.cafe.activity.cafe.search.b.getSingleSelectedBoard-impl(list2, list0);
                a a0 = (a)cafeAsyncState1.getData();
                if(a0 != null) {
                    list1 = a0.unbox-impl();
                }
                if(list1 != null) {
                    List list3 = a.filterMultiSelectedBoardList-impl(list1, list0);
                    return list3 == null ? s0.from(board0, h0.emptyList()) : s0.from(board0, list3);
                }
                return s0.from(board0, h0.emptyList());
            }
        });
        Board board1 = (Board)r00.get("BOARD");
        v v0 = s.from$default(v.Companion, board1, null, 2, null);
        this.z = j.stateIn(h0, this.getScope(), c0.Companion.getLazily(), v0);
        this.B = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.C = new SearchContentsViewModel.errorHandler.1(this);
    }

    public static final List access$filterSearchableBoardList(SearchContentsViewModel searchContentsViewModel0, Boards boards0) {
        searchContentsViewModel0.getClass();
        List list0 = boards0.getBoard();
        A.checkNotNullExpressionValue(list0, "getBoard(...)");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            A.checkNotNull(((Board)object0));
            String s = ((Board)object0).getBoardType();
            A.checkNotNullExpressionValue(s, "getBoardType(...)");
            if(o.INSTANCE.isSearchable(s) && !((Board)object0).isBlocked()) {
                arrayList0.add(object0);
            }
        }
        List list1 = new ArrayList();
        for(Object object1: arrayList0) {
            Board board0 = (Board)object1;
            if(boards0.getMember().isAdmin()) {
                ((ArrayList)list1).add(object1);
            }
            else {
                if(!board0.isDisplay()) {
                    continue;
                }
                Member member0 = boards0.getMember();
                A.checkNotNullExpressionValue(member0, "getMember(...)");
                A.checkNotNull(board0);
                String s1 = member0.getRolecode();
                A.checkNotNullExpressionValue(s1, "getRolecode(...)");
                if(p0.hasRole(board0.getReadPerm(), String.valueOf(Math.max(Integer.parseInt(s1), 27)))) {
                    ((ArrayList)list1).add(object1);
                }
            }
        }
        return list1;
    }

    public final Object b(p p0, d d0) {
        CafeAsyncState cafeAsyncState0;
        int v2;
        int v1;
        Object object3;
        SearchContentsViewModel.getBoardList.1 searchContentsViewModel$getBoardList$10;
        if(d0 instanceof SearchContentsViewModel.getBoardList.1) {
            searchContentsViewModel$getBoardList$10 = (SearchContentsViewModel.getBoardList.1)d0;
            int v = searchContentsViewModel$getBoardList$10.label;
            if((v & 0x80000000) == 0) {
                searchContentsViewModel$getBoardList$10 = new SearchContentsViewModel.getBoardList.1(this, d0);
            }
            else {
                searchContentsViewModel$getBoardList$10.label = v ^ 0x80000000;
            }
        }
        else {
            searchContentsViewModel$getBoardList$10 = new SearchContentsViewModel.getBoardList.1(this, d0);
        }
        Object object0 = searchContentsViewModel$getBoardList$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        t t0 = this.x;
        switch(searchContentsViewModel$getBoardList$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                Object object2 = ((CafeAsyncState)((i)t0).getValue()).getData();
                if(object2 == null) {
                    h h0 = this.mapData(this.onError(this.r.invoke(this.t), p0), new SearchContentsViewModel.getBoardList.3.1(this, null));
                    searchContentsViewModel$getBoardList$10.L$0 = null;
                    searchContentsViewModel$getBoardList$10.L$1 = null;
                    searchContentsViewModel$getBoardList$10.I$0 = 0;
                    searchContentsViewModel$getBoardList$10.I$1 = 0;
                    searchContentsViewModel$getBoardList$10.label = 1;
                    object3 = j.lastOrNull(h0, searchContentsViewModel$getBoardList$10);
                    if(object3 == object1) {
                        return object1;
                    }
                    v1 = 0;
                    v2 = 0;
                    goto label_37;
                }
                return object2;
            }
            case 1: {
                int v3 = searchContentsViewModel$getBoardList$10.I$1;
                int v4 = searchContentsViewModel$getBoardList$10.I$0;
                p p1 = (p)searchContentsViewModel$getBoardList$10.L$0;
                kotlin.r.throwOnFailure(object0);
                v1 = v3;
                v2 = v4;
                object3 = object0;
            label_37:
                if(((CafeAsyncState)object3) != null) {
                    searchContentsViewModel$getBoardList$10.L$0 = null;
                    searchContentsViewModel$getBoardList$10.L$1 = null;
                    searchContentsViewModel$getBoardList$10.L$2 = (CafeAsyncState)object3;
                    searchContentsViewModel$getBoardList$10.L$3 = O7.i.nullOutSpilledVariable(((CafeAsyncState)object3));
                    searchContentsViewModel$getBoardList$10.I$0 = v2;
                    searchContentsViewModel$getBoardList$10.I$1 = v1;
                    searchContentsViewModel$getBoardList$10.I$2 = 0;
                    searchContentsViewModel$getBoardList$10.label = 2;
                    if(this.emit(t0, ((CafeAsyncState)object3), searchContentsViewModel$getBoardList$10) == object1) {
                        return object1;
                    }
                    cafeAsyncState0 = (CafeAsyncState)object3;
                    goto label_54;
                }
                break;
            }
            case 2: {
                CafeAsyncState cafeAsyncState1 = (CafeAsyncState)searchContentsViewModel$getBoardList$10.L$3;
                cafeAsyncState0 = (CafeAsyncState)searchContentsViewModel$getBoardList$10.L$2;
                p p2 = (p)searchContentsViewModel$getBoardList$10.L$0;
                kotlin.r.throwOnFailure(object0);
            label_54:
                if(cafeAsyncState0 != null) {
                    net.daum.android.cafe.activity.cafe.search.b b0 = (net.daum.android.cafe.activity.cafe.search.b)cafeAsyncState0.getData();
                    if(b0 != null) {
                        List list0 = b0.unbox-impl();
                        return list0 == null ? null : net.daum.android.cafe.activity.cafe.search.b.box-impl(list0);
                    }
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return null;
    }

    public final Object c(p p0, d d0) {
        CafeAsyncState cafeAsyncState0;
        List list0;
        int v2;
        int v1;
        Object object3;
        Object object2;
        SearchContentsViewModel.getBoardListForMultiSelect.1 searchContentsViewModel$getBoardListForMultiSelect$10;
        if(d0 instanceof SearchContentsViewModel.getBoardListForMultiSelect.1) {
            searchContentsViewModel$getBoardListForMultiSelect$10 = (SearchContentsViewModel.getBoardListForMultiSelect.1)d0;
            int v = searchContentsViewModel$getBoardListForMultiSelect$10.label;
            if((v & 0x80000000) == 0) {
                searchContentsViewModel$getBoardListForMultiSelect$10 = new SearchContentsViewModel.getBoardListForMultiSelect.1(this, d0);
            }
            else {
                searchContentsViewModel$getBoardListForMultiSelect$10.label = v ^ 0x80000000;
            }
        }
        else {
            searchContentsViewModel$getBoardListForMultiSelect$10 = new SearchContentsViewModel.getBoardListForMultiSelect.1(this, d0);
        }
        Object object0 = searchContentsViewModel$getBoardListForMultiSelect$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        t t0 = this.y;
        switch(searchContentsViewModel$getBoardListForMultiSelect$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                object2 = ((CafeAsyncState)((i)t0).getValue()).getData();
                if(object2 == null) {
                    h h0 = this.mapData(this.onError(this.s.invoke(this.t), p0), new SearchContentsViewModel.getBoardListForMultiSelect.3.1(null));
                    searchContentsViewModel$getBoardListForMultiSelect$10.L$0 = null;
                    searchContentsViewModel$getBoardListForMultiSelect$10.L$1 = null;
                    searchContentsViewModel$getBoardListForMultiSelect$10.I$0 = 0;
                    searchContentsViewModel$getBoardListForMultiSelect$10.I$1 = 0;
                    searchContentsViewModel$getBoardListForMultiSelect$10.label = 1;
                    object3 = j.lastOrNull(h0, searchContentsViewModel$getBoardListForMultiSelect$10);
                    if(object3 == object1) {
                        return object1;
                    }
                    v1 = 0;
                    v2 = 0;
                    goto label_36;
                }
                break;
            }
            case 1: {
                int v3 = searchContentsViewModel$getBoardListForMultiSelect$10.I$1;
                int v4 = searchContentsViewModel$getBoardListForMultiSelect$10.I$0;
                p p1 = (p)searchContentsViewModel$getBoardListForMultiSelect$10.L$0;
                kotlin.r.throwOnFailure(object0);
                v1 = v3;
                v2 = v4;
                object3 = object0;
            label_36:
                if(((CafeAsyncState)object3) == null) {
                    list0 = null;
                }
                else {
                    searchContentsViewModel$getBoardListForMultiSelect$10.L$0 = null;
                    searchContentsViewModel$getBoardListForMultiSelect$10.L$1 = null;
                    searchContentsViewModel$getBoardListForMultiSelect$10.L$2 = (CafeAsyncState)object3;
                    searchContentsViewModel$getBoardListForMultiSelect$10.L$3 = O7.i.nullOutSpilledVariable(((CafeAsyncState)object3));
                    searchContentsViewModel$getBoardListForMultiSelect$10.I$0 = v2;
                    searchContentsViewModel$getBoardListForMultiSelect$10.I$1 = v1;
                    searchContentsViewModel$getBoardListForMultiSelect$10.I$2 = 0;
                    searchContentsViewModel$getBoardListForMultiSelect$10.label = 2;
                    if(this.emit(t0, ((CafeAsyncState)object3), searchContentsViewModel$getBoardListForMultiSelect$10) == object1) {
                        return object1;
                    }
                    cafeAsyncState0 = (CafeAsyncState)object3;
                    goto label_55;
                }
                object2 = list0 == null ? null : a.box-impl(list0);
                break;
            }
            case 2: {
                CafeAsyncState cafeAsyncState1 = (CafeAsyncState)searchContentsViewModel$getBoardListForMultiSelect$10.L$3;
                cafeAsyncState0 = (CafeAsyncState)searchContentsViewModel$getBoardListForMultiSelect$10.L$2;
                p p2 = (p)searchContentsViewModel$getBoardListForMultiSelect$10.L$0;
                kotlin.r.throwOnFailure(object0);
            label_55:
                if(cafeAsyncState0 == null) {
                    list0 = null;
                }
                else {
                    a a0 = (a)cafeAsyncState0.getData();
                    list0 = a0 == null ? null : a0.unbox-impl();
                }
                object2 = list0 == null ? null : a.box-impl(list0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return ((a)object2) != null ? ((a)object2).unbox-impl() : null;
    }

    public final String getGrpCode() {
        return this.t;
    }

    public final Member getMember() {
        return this.A;
    }

    public final String getSelectedHeadCont() {
        return this.u;
    }

    public final String getSelectedSortOption() {
        return this.v;
    }

    public final r getUiEvent() {
        return this.B;
    }

    public final e0 getUiState() {
        return this.z;
    }

    public final void loadBoardList() {
        CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                SearchContentsViewModel.this = searchContentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.loadBoardList.1(SearchContentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.loadBoardList.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        SearchContentsViewModel.getBoardList.2 searchContentsViewModel$getBoardList$20 = new SearchContentsViewModel.getBoardList.2(null);
                        return SearchContentsViewModel.this.b(searchContentsViewModel$getBoardList$20, this) == object1 ? object1 : L.INSTANCE;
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
        CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                SearchContentsViewModel.this = searchContentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.loadBoardList.2(SearchContentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.loadBoardList.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                Object object2 = null;
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        SearchContentsViewModel.getBoardListForMultiSelect.2 searchContentsViewModel$getBoardListForMultiSelect$20 = new SearchContentsViewModel.getBoardListForMultiSelect.2(null);
                        object2 = SearchContentsViewModel.this.c(searchContentsViewModel$getBoardListForMultiSelect$20, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        if(((a)object0) != null) {
                            object2 = ((a)object0).unbox-impl();
                        }
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                List list0 = (List)object2;
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void setMember(Member member0) {
        this.A = member0;
    }

    public final void setSelectedBoard(Board board0) {
        this.setSelectedBoardList(h0.listOfNotNull(e.Companion.from(board0)));
    }

    public final N0 setSelectedBoardList(List list0) {
        A.checkNotNullParameter(list0, "boardList");
        return CafeStateViewModel.launch$default(this, null, new p(list0, null) {
            final List $boardList;
            int label;

            {
                SearchContentsViewModel.this = searchContentsViewModel0;
                this.$boardList = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.setSelectedBoardList.1(SearchContentsViewModel.this, this.$boardList, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.setSelectedBoardList.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return SearchContentsViewModel.this.emit(SearchContentsViewModel.this.w, this.$boardList, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 showBoardMultiSelectDialog() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            Object L$0;
            int label;

            {
                SearchContentsViewModel.this = searchContentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.showBoardMultiSelectDialog.1(SearchContentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.showBoardMultiSelectDialog.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object2;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                a a0 = null;
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        object2 = SearchContentsViewModel.this.c(SearchContentsViewModel.this.C, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        object2 = ((a)object0) == null ? null : ((a)object0).unbox-impl();
                        break;
                    }
                    case 2: 
                    case 3: {
                        List list0 = (List)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                List list1 = ((List)object2) == null ? null : a.onEachCheckedWith-gP2fl04(((List)object2), ((v)SearchContentsViewModel.this.getUiState().getValue()));
                a a1 = list1 == null ? null : a.box-impl(list1);
                if(a1 == null || a1.isEmpty()) {
                    E e0 = new E(OcafeError.Companion.message(Z0.SearchContent_alert_no_boards_to_detailed_search, new Object[0]), null, null, false, 0, 0, 62, null);
                    this.L$0 = null;
                    this.label = 3;
                    if(SearchContentsViewModel.this.emit(SearchContentsViewModel.this.getShowAlertMessageEvent(), e0, this) == object1) {
                        return object1;
                    }
                }
                else {
                    SearchContentsViewModel searchContentsViewModel0 = SearchContentsViewModel.this;
                    r r0 = searchContentsViewModel0.getUiEvent();
                    if(list1 != null) {
                        a0 = a.box-impl(list1);
                    }
                    net.daum.android.cafe.activity.cafe.search.o o0 = new net.daum.android.cafe.activity.cafe.search.o(a0);
                    this.L$0 = null;
                    this.label = 2;
                    if(searchContentsViewModel0.emit(r0, o0, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 showBoardSelectDialog() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            Object L$0;
            int label;

            {
                SearchContentsViewModel.this = searchContentsViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.showBoardSelectDialog.1(SearchContentsViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel.showBoardSelectDialog.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = SearchContentsViewModel.this.b(SearchContentsViewModel.this.C, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        List list0 = (List)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(((List)object0) != null) {
                    net.daum.android.cafe.activity.cafe.search.p p0 = new net.daum.android.cafe.activity.cafe.search.p(((List)object0));
                    this.L$0 = O7.i.nullOutSpilledVariable(((List)object0));
                    this.label = 2;
                    if(SearchContentsViewModel.this.emit(SearchContentsViewModel.this.getUiEvent(), p0, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
        }, 1, null);
    }
}

