package net.daum.android.cafe.v5.presentation.screen.otable.details;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.v5.domain.model.ErrorHandleParam;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;

public final class w implements a {
    public final int b;
    public final Object c;

    public w(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        if(this.b != 0) {
            ((OtableSuspendProfileListFragment)object0).p().fetchSuspendProfileList();
            return L.INSTANCE;
        }
        return ((OtableSuspendProfileListViewModel)object0).applyCommonErrorHandling(((OtableSuspendProfileListViewModel)object0).mapToErrorIfSuccess(((OtableSuspendProfileListViewModel)object0).onSuccess(((OtableSuspendProfileListViewModel)object0).mapData(((OtableSuspendProfileListViewModel)object0).r.invoke(((OtableSuspendProfileListViewModel)object0).t), new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.1(null)), new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.2(((OtableSuspendProfileListViewModel)object0), null)), new i(29), new net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListViewModel.fetchSuspendProfileList.1.4(null)), ErrorHandleParam.Companion.getFINISH_VIEW_ON_ERROR());
    }
}

