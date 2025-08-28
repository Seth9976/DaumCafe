package g9;

import A7.g;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Map;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.apply.ApplyListFragment;
import net.daum.android.cafe.activity.cafe.h0;
import net.daum.android.cafe.activity.cafe.u;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.a;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.apply.ApplyListResult;
import net.daum.android.cafe.model.apply.ApplyProgressResult;
import net.daum.android.cafe.model.legacy.SavedBoard;
import net.daum.android.cafe.util.W;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.widget.cafelayout.tabbar.sub.SubTabBarTemplate;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class p implements g {
    public final int b;
    public final ApplyListFragment c;

    public p(ApplyListFragment applyListFragment0, int v) {
        this.b = v;
        this.c = applyListFragment0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        ErrorLayoutType errorLayoutType0;
        switch(this.b) {
            case 0: {
                Boolean boolean0 = (Boolean)object0;
                this.c.q.cafeAction(u.INSTANCE);
                return;
            }
            case 1: {
                ApplyListFragment applyListFragment1 = this.c;
                applyListFragment1.getClass();
                if(((RequestResult)object0).getResultCode() == 200) {
                    applyListFragment1.v.setTabBar(SubTabBarTemplate.APPLY_ADMIN_TERMINATED);
                }
                return;
            }
            case 2: {
                ApplyListFragment applyListFragment2 = this.c;
                if(applyListFragment2.isAdded() && !applyListFragment2.isDetached()) {
                    String s = ((ApplyListResult)object0).getApply().getTitle();
                    boolean z = ((ApplyListResult)object0).getApply().isLevelUp();
                    applyListFragment2.E = z;
                    applyListFragment2.G.h = z;
                    applyListFragment2.w.setHeadData(((ApplyListResult)object0).getApply(), s);
                    applyListFragment2.G.setHasMore(((ApplyListResult)object0).isMore());
                    applyListFragment2.G.c = ((ApplyListResult)object0).getCount();
                    ArrayList arrayList0 = ((ApplyListResult)object0).getHistories();
                    if(arrayList0 == null || arrayList0.isEmpty()) {
                        applyListFragment2.x.setVisibility(0);
                    }
                    else {
                        applyListFragment2.x.setVisibility(8);
                    }
                    if(applyListFragment2.F == 1) {
                        applyListFragment2.G.setData(arrayList0);
                    }
                    else {
                        applyListFragment2.G.addData(arrayList0);
                    }
                    applyListFragment2.G.setHasMore(((ApplyListResult)object0).isMore());
                    CafeDataModel cafeDataModel0 = (CafeDataModel)((CafeAsyncState)((i)applyListFragment2.q.getCafeInfoFlow()).getValue()).invoke();
                    Member member0 = cafeDataModel0 == null ? null : cafeDataModel0.getMember();
                    if(member0 != null) {
                        if(member0.isAdmin()) {
                            applyListFragment2.v.setTabBar((((ApplyListResult)object0).isFinish() ? SubTabBarTemplate.APPLY_ADMIN_TERMINATED : SubTabBarTemplate.APPLY_ADMIN_CAN_TERMINATION));
                        }
                        else {
                            applyListFragment2.v.setTabBar((((ApplyListResult)object0).isFinish() ? SubTabBarTemplate.APPLY_MEMBER_TERMINATED : SubTabBarTemplate.APPLY_MEMBER_CAN_APPLY));
                        }
                        applyListFragment2.v.showTabBar();
                        applyListFragment2.u.setVisibility(8);
                        if(!ApplyListFragment.I) {
                            SavedBoard savedBoard0 = new SavedBoard();
                            savedBoard0.setUserid(member0.getUserid());
                            savedBoard0.setGrpcode(applyListFragment2.m());
                            savedBoard0.setFldid(applyListFragment2.r.getFldId());
                            savedBoard0.setFldname(s);
                            savedBoard0.setFldtype("L");
                            p p0 = new p(applyListFragment2, 0);
                            applyListFragment2.C.addRecentBoard(savedBoard0, p0);
                            ApplyListFragment.I = true;
                        }
                        applyListFragment2.n();
                        if(applyListFragment2.isFirstOnResume()) {
                            Map map0 = new a().grpCode(applyListFragment2.m()).fldId(applyListFragment2.r.getFldId()).build();
                            t.pageViewWithQuery((applyListFragment2.E ? Section.level : Section.apply), Page.article_list, map0);
                            W.updateCafePageInfo(applyListFragment2.m(), applyListFragment2.r.getFldId());
                            applyListFragment2.g = false;
                        }
                    }
                }
                return;
            }
            case 3: {
                ApplyListFragment applyListFragment3 = this.c;
                applyListFragment3.getClass();
                if(!(((Throwable)object0) instanceof NestedCafeException)) {
                    errorLayoutType0 = ((Throwable)object0) instanceof UnknownHostException ? ErrorLayoutType.BAD_NETWORK : ErrorLayoutType.INTERNAL_ERROR;
                }
                else if("40000".equals(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode())) {
                    errorLayoutType0 = ErrorLayoutType.APPLY_BOARD_DELETED;
                }
                else if("20025".equals(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode()) || "90102".equals(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode())) {
                    errorLayoutType0 = ErrorLayoutType.APPLY_BOARD_NEED_PERMISSION;
                }
                else {
                    errorLayoutType0 = ((NestedCafeException)(((Throwable)object0))).getExceptionCode().getErrorLayoutType();
                }
                applyListFragment3.p(errorLayoutType0);
                return;
            }
            case 4: {
                ApplyListFragment applyListFragment4 = this.c;
                applyListFragment4.getClass();
                if(!((ApplyProgressResult)object0).isProgress()) {
                    x0.showToast(applyListFragment4.getContext(), Z0.ApplyBoard_toast_end_of_limitation);
                    return;
                }
                if(!((ApplyProgressResult)object0).isAcceptable()) {
                    x0.showToast(applyListFragment4.getContext(), Z0.ApplyBoard_toast_already_write_request);
                    return;
                }
                applyListFragment4.q.cafeGoAction(new h0(applyListFragment4.r.getFldId(), applyListFragment4.w.getTitle(), applyListFragment4.w.getPeriod(), applyListFragment4.E));
                return;
            }
            default: {
                ApplyListFragment applyListFragment0 = this.c;
                applyListFragment0.getClass();
                if(((Throwable)object0) instanceof NestedCafeException) {
                    if(!"20025".equals(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode()) && !"90102".equals(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode())) {
                        if("40000".equals(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode())) {
                            applyListFragment0.p(ErrorLayoutType.APPLY_BOARD_DELETED);
                            return;
                        }
                        x0.showToast(applyListFragment0.getContext(), Z0.ApplyBoard_toast_internal_error);
                        return;
                    }
                    x0.showToast(applyListFragment0.getContext(), Z0.ApplyBoard_error_have_not_permission);
                    return;
                }
                if(((Throwable)object0) instanceof UnknownHostException) {
                    x0.showToast(applyListFragment0.getContext(), Z0.ApplyBoard_toast_unknown_network_connection);
                    return;
                }
                x0.showToast(applyListFragment0.getContext(), Z0.ApplyBoard_toast_internal_error);
            }
        }
    }
}

