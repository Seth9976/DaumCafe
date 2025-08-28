package net.daum.android.cafe.activity.notice.ocafe;

import Da.a;
import G1.o;
import Ib.r0;
import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import g9.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.notice.K;
import net.daum.android.cafe.activity.notice.MyNoticeTab.OcafeAction;
import net.daum.android.cafe.activity.notice.p;
import net.daum.android.cafe.activity.notice.s;
import net.daum.android.cafe.model.mynotice.NoticeOcafeAction;
import net.daum.android.cafe.model.mynotice.NoticeOcafeActions;
import net.daum.android.cafe.util.o0;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class n {
    public static final int $stable = 8;
    public final Context a;
    public a adapter;
    public final s b;
    public r0 binding;
    public List c;
    public ErrorLayoutType d;
    public o e;
    public K f;
    public NoticeOcafeActionFragment fragment;
    public boolean g;
    public boolean h;

    public n(Context context0, s s0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s0, "myNoticeEventReceiver");
        super();
        this.a = context0;
        this.b = s0;
        this.c = new ArrayList();
        this.d = ErrorLayoutType.NONE;
    }

    public static final K access$getNoticeCafeItemAdapterListener$p(n n0) {
        return n0.f;
    }

    public static final boolean access$isEdit$p(n n0) {
        return n0.g;
    }

    public final void afterSetContentView(View view0) {
        A.checkNotNullParameter(view0, "view");
        r0 r00 = r0.bind(view0);
        A.checkNotNullExpressionValue(r00, "bind(...)");
        this.setBinding(r00);
        this.g = false;
        this.h = false;
        this.setAdapter(new a(new l(this)));
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator0 = new AccelerateDecelerateInterpolator();
        r0 r01 = this.getBinding();
        J7.o o0 = new J7.o(accelerateDecelerateInterpolator0);
        r01.noticeCafeActionList.setItemAnimator(o0);
        r0 r02 = this.getBinding();
        a a0 = this.getAdapter();
        r02.noticeCafeActionList.setAdapter(a0);
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(this.a, 1, false);
        this.getBinding().noticeCafeActionList.setLayoutManager(linearLayoutManager0);
        this.getBinding().noticeCafeActionList.clearOnScrollListeners();
        r0 r03 = this.getBinding();
        m m0 = new m(this, linearLayoutManager0);
        r03.noticeCafeActionList.addOnScrollListener(m0);
        r0 r04 = this.getBinding();
        k k0 = new k(this);
        r04.noticeCafeActionErrorLayout.setOnButtonClickListener(k0);
        this.getBinding().noticeCafeActionRefreshList.setOnRefreshListener(this.e);
        z0.changeProgressColor(this.getBinding().noticeCafeActionProgressBar, Q0.line_red);
        this.getBinding().noticeCafeActionProgressBar.setVisibility(0);
    }

    public final void changEditButtonStatus(NoticeOcafeAction noticeOcafeAction0) {
        A.checkNotNullParameter(noticeOcafeAction0, "noticeCafeAction");
        int v = this.getAdapter().getItemCount();
        for(int v1 = 0; v1 < v; ++v1) {
            NoticeOcafeAction noticeOcafeAction1 = this.getAdapter().getData(v1);
            if(A.areEqual(noticeOcafeAction1, noticeOcafeAction0)) {
                noticeOcafeAction1.setChecked(!this.getAdapter().getData(v1).isChecked());
                break;
            }
        }
        net.daum.android.cafe.activity.notice.o o0 = new net.daum.android.cafe.activity.notice.o(this.getAdapter().isSelectedAll());
        this.b.onMyNoticeEvent(o0);
        net.daum.android.cafe.activity.notice.n n0 = new net.daum.android.cafe.activity.notice.n(this.getAdapter().changeDeleteButtonStatus());
        this.b.onMyNoticeEvent(n0);
    }

    public final void closeListEditMode() {
        this.g = false;
        this.getAdapter().setEditMode(false);
        this.getBinding().noticeCafeActionRefreshList.setEnabled(true);
    }

    public final void deleteList(ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "selectedList");
        List list0 = s0.toMutableList(arrayList0);
        this.c = list0;
        if(list0.size() == this.getAdapter().getItemCount()) {
            this.getFragment().removeAllNotice();
            return;
        }
        this.getFragment().removeNotices(this.c);
    }

    public final a getAdapter() {
        a a0 = this.adapter;
        if(a0 != null) {
            return a0;
        }
        A.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    public final r0 getBinding() {
        r0 r00 = this.binding;
        if(r00 != null) {
            return r00;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final NoticeOcafeActionFragment getFragment() {
        NoticeOcafeActionFragment noticeOcafeActionFragment0 = this.fragment;
        if(noticeOcafeActionFragment0 != null) {
            return noticeOcafeActionFragment0;
        }
        A.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public final void hideErrorLayout() {
        this.getBinding().noticeCafeActionErrorLayout.hide();
        this.d = ErrorLayoutType.NONE;
    }

    public final boolean isEditButtonEnable() {
        return !this.isErrorLayoutVisible() || this.getAdapter().getItemCount() > 0;
    }

    public final boolean isErrorLayoutVisible() {
        return ErrorLayoutType.NONE != this.d;
    }

    public final boolean isLoaded() {
        return this.h;
    }

    public final void layoutUpdateWithItemCount(int v) {
        p p0 = new p(OcafeAction.INSTANCE.getTabIndex(), v);
        s s0 = this.b;
        s0.onMyNoticeEvent(p0);
        s0.onMyNoticeEvent(new net.daum.android.cafe.activity.notice.n(this.getAdapter().changeDeleteButtonStatus()));
        if(v == 0) {
            this.showErrorLayout(ErrorLayoutType.EMPTY_NOTICE_OCAFE_ACTION);
            s0.onMyNoticeEvent(net.daum.android.cafe.activity.notice.m.INSTANCE);
        }
    }

    public final void onClickDelete() {
        ArrayList arrayList0 = this.getAdapter().getSelectedList();
        if(arrayList0.size() == this.getAdapter().getItemCount()) {
            new xd.m(this.a, 0, 2, null).setTitle(Z0.MyNoticeView_ocafe_action_delete_confirm).setPositiveButton(Z0.delete, new Bb.m(15, this, arrayList0)).setNegativeButton(Z0.cancel, new e(27)).setCancelable(true).show();
            return;
        }
        this.deleteList(arrayList0);
    }

    public final void onClickEdit(boolean z) {
        this.g = z;
        this.getAdapter().setEditMode(z);
    }

    public final void onClickSelectAll() {
        boolean z = this.getAdapter().changeAllEditCheckBoxStatus();
        net.daum.android.cafe.activity.notice.n n0 = new net.daum.android.cafe.activity.notice.n(z);
        this.b.onMyNoticeEvent(n0);
        net.daum.android.cafe.activity.notice.o o0 = new net.daum.android.cafe.activity.notice.o(z);
        this.b.onMyNoticeEvent(o0);
    }

    public final void removeAllData() {
        if(!this.c.isEmpty()) {
            this.getAdapter().clear();
            this.c.clear();
        }
        this.layoutUpdateWithItemCount(0);
        Toast.makeText(this.a, Z0.MyNoticeView_ocafe_action_all_delete_result, 0).show();
    }

    public final void removeDataOnList(List list0) {
        A.checkNotNullParameter(list0, "deleteList");
        this.getAdapter().removeItems(list0);
        this.layoutUpdateWithItemCount(this.getAdapter().getItemCount());
        Context context0 = this.a;
        if(this.c.size() == list0.size()) {
            Toast.makeText(context0, Z0.MyNoticeView_ocafe_action_delete_result, 0).show();
        }
        else {
            Toast.makeText(context0, context0.getString(Z0.MyNoticeView_delete_result_fail, new Object[]{this.c.size(), list0.size()}), 0).show();
        }
        this.c.clear();
    }

    public final void renderData(NoticeOcafeActions noticeOcafeActions0, boolean z) {
        A.checkNotNullParameter(noticeOcafeActions0, "noticeCafeActions");
        this.h = true;
        if(noticeOcafeActions0.getListCnt() > 0) {
            this.hideErrorLayout();
            this.getAdapter().setDataList(noticeOcafeActions0, z);
            this.getBinding().noticeCafeActionProgressBar.setVisibility(8);
            return;
        }
        this.getAdapter().clear();
        this.showErrorLayout(ErrorLayoutType.EMPTY_NOTICE_OCAFE_ACTION);
        this.b.onMyNoticeEvent(net.daum.android.cafe.activity.notice.m.INSTANCE);
    }

    public final void scrollTop() {
        o0.jumpScroll(this.getBinding().noticeCafeActionList);
    }

    public final void setAdapter(a a0) {
        A.checkNotNullParameter(a0, "<set-?>");
        this.adapter = a0;
    }

    public final void setBinding(r0 r00) {
        A.checkNotNullParameter(r00, "<set-?>");
        this.binding = r00;
    }

    public final void setFragment(NoticeOcafeActionFragment noticeOcafeActionFragment0) {
        A.checkNotNullParameter(noticeOcafeActionFragment0, "<set-?>");
        this.fragment = noticeOcafeActionFragment0;
    }

    public final void setOnAdapterListener(K k0) {
        A.checkNotNullParameter(k0, "listener");
        this.f = k0;
    }

    public final void setOnRefreshListener(o o0) {
        this.e = o0;
    }

    public final void setRefresh(boolean z) {
        this.getBinding().noticeCafeActionRefreshList.setRefreshing(z);
    }

    public final void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        A.checkNotNullParameter(errorLayoutType0, "type");
        this.d = errorLayoutType0;
        this.getBinding().noticeCafeActionErrorLayout.show(errorLayoutType0);
        this.getBinding().noticeCafeActionProgressBar.setVisibility(8);
    }
}

