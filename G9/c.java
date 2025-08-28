package g9;

import A7.g;
import android.os.Bundle;
import com.kakao.tiara.data.Meta.Builder;
import com.kakao.tiara.data.Meta;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.apply.ApplyDetailFragment;
import net.daum.android.cafe.activity.cafe.apply.ApplyEventType;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.apply.ApplyAnswer;
import net.daum.android.cafe.model.apply.ApplyDetailResult;
import net.daum.android.cafe.model.apply.ApplyQuestion;
import net.daum.android.cafe.util.W;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class c implements g {
    public final int b;
    public final ApplyDetailFragment c;

    public c(ApplyDetailFragment applyDetailFragment0, int v) {
        this.b = v;
        this.c = applyDetailFragment0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        ErrorLayoutType errorLayoutType0;
        String s1;
        switch(this.b) {
            case 0: {
                RequestResult requestResult0 = (RequestResult)object0;
                this.c.getClass();
                Bundle bundle0 = new Bundle();
                bundle0.putString("GRPCODE", this.c.q.getGrpCode());
                bundle0.putString("FLDID", this.c.r.getFldId());
                this.c.r.getAction().setValue(new a(ApplyEventType.ApplyListUpdate, bundle0));
                this.c.j();
                return;
            }
            case 1: {
                ApplyDetailFragment applyDetailFragment1 = this.c;
                applyDetailFragment1.u.setVisibility(8);
                applyDetailFragment1.A.setVisibility(8);
                applyDetailFragment1.t.setVisibility(0);
                applyDetailFragment1.A.hide();
                applyDetailFragment1.x.showTabBar();
                applyDetailFragment1.w = ((ApplyDetailResult)object0).getApply().isLevelUp();
                if(!LoginFacade.INSTANCE.isLoggedIn() || !LoginFacade.INSTANCE.getUserId().equals(((ApplyDetailResult)object0).getWriter().getUserId())) {
                    applyDetailFragment1.x.hideTabBar();
                }
                else {
                    applyDetailFragment1.x.findTabBarButtonByType_Java(TabBarButton.Type.EDIT).setEnabled(((ApplyDetailResult)object0).isProgressing());
                }
                applyDetailFragment1.y.setApplyObject(((ApplyDetailResult)object0).getApply());
                applyDetailFragment1.y.setApplyReply(((ApplyDetailResult)object0).getReply());
                applyDetailFragment1.y.setApplyWriter(((ApplyDetailResult)object0).getWriter());
                applyDetailFragment1.y.setStatus(((ApplyDetailResult)object0).getStatus());
                applyDetailFragment1.y.render();
                String s = ((ApplyDetailResult)object0).getApply().getTitle();
                applyDetailFragment1.r.setTitle(s);
                applyDetailFragment1.v = ((ApplyDetailResult)object0).getApply().getPeriod().isHasPeriod() ? ((ApplyDetailResult)object0).getApply().getPeriod().getPeriod() : applyDetailFragment1.getContext().getResources().getString(Z0.ApplyBoard_text_not_period_in_detail);
                ArrayList arrayList0 = ((ApplyDetailResult)object0).getApply().getForm().getQuestions();
                Iterator iterator0 = arrayList0.iterator();
                while(true) {
                    s1 = "";
                    if(!iterator0.hasNext()) {
                        break;
                    }
                    Object object1 = iterator0.next();
                    int v = ((ApplyQuestion)object1).getQuestionId();
                    for(Object object2: ((ApplyDetailResult)object0).getAnswers()) {
                        ApplyAnswer applyAnswer0 = (ApplyAnswer)object2;
                        if(applyAnswer0.getQuestionId() == v) {
                            s1 = applyAnswer0.getAnswer();
                            break;
                        }
                        if(false) {
                            break;
                        }
                    }
                    ((ApplyQuestion)object1).setAnswer(s1);
                }
                applyDetailFragment1.z.setQuestionData(arrayList0, false);
                String s2 = applyDetailFragment1.q.getGrpCode() == null ? "" : applyDetailFragment1.q.getGrpCode();
                if(applyDetailFragment1.r.getFldId() != null) {
                    s1 = applyDetailFragment1.r.getFldId();
                }
                String s3 = Integer.toString(applyDetailFragment1.r.getArticleId());
                Map map0 = new net.daum.android.cafe.external.tiara.a().grpCode(s2).fldId(s1).dataId(s3).build();
                Meta meta0 = new Builder().id(s2 + "_" + s1 + "_" + s3).name(((ApplyDetailResult)object0).getApply().getTitle()).author(((ApplyDetailResult)object0).getWriter().getNickName()).authorId(((ApplyDetailResult)object0).getWriter().getUserId()).build();
                t.pageViewWithQuery((applyDetailFragment1.w ? Section.level : Section.apply), Page.article_view, map0, meta0);
                W.updateCafePageInfo(applyDetailFragment1.q.getGrpCode(), applyDetailFragment1.r.getFldId(), String.valueOf(applyDetailFragment1.r.getArticleId()));
                applyDetailFragment1.x.setNavigationBarTitle(((ApplyDetailResult)object0).getApply().getTitle());
                return;
            }
            default: {
                ApplyDetailFragment applyDetailFragment0 = this.c;
                applyDetailFragment0.getClass();
                if(!(((Throwable)object0) instanceof NestedCafeException)) {
                    errorLayoutType0 = ((Throwable)object0) instanceof UnknownHostException ? ErrorLayoutType.BAD_NETWORK : ErrorLayoutType.INTERNAL_ERROR;
                }
                else if("40000".equals(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode())) {
                    errorLayoutType0 = ErrorLayoutType.APPLY_BOARD_DELETED;
                }
                else if("60051".equals(((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode())) {
                    errorLayoutType0 = ErrorLayoutType.APPLY_ARTICLE_DELETED;
                }
                else {
                    errorLayoutType0 = ((NestedCafeException)(((Throwable)object0))).getExceptionCode().getErrorLayoutType();
                }
                applyDetailFragment0.u.setVisibility(8);
                applyDetailFragment0.A.setVisibility(0);
                applyDetailFragment0.t.setVisibility(8);
                applyDetailFragment0.A.show(errorLayoutType0);
                applyDetailFragment0.x.hideTabBar();
            }
        }
    }
}

