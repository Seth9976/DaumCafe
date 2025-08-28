package fa;

import A7.g;
import Ab.b;
import Kd.c;
import android.widget.Toast;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.join.JoinActivity;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.model.join.Join;
import xd.m;

public final class a implements g {
    public final int b;
    public final JoinActivity c;

    public a(JoinActivity joinActivity0, int v) {
        this.b = v;
        this.c = joinActivity0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        JoinActivity joinActivity0 = this.c;
        switch(this.b) {
            case 0: {
                c c1 = joinActivity0.u;
                A.checkNotNull(c1);
                c1.dismiss();
                joinActivity0.joinFormFragment(((Join)object0));
                return;
            }
            case 1: {
                Throwable throwable0 = (Throwable)object0;
                c c2 = joinActivity0.u;
                A.checkNotNull(c2);
                c2.dismiss();
                joinActivity0.s = "";
                Toast.makeText(joinActivity0, Z0.JoinQuizFragment_wrong_answer, 0).show();
                return;
            }
            case 2: {
                c c3 = joinActivity0.u;
                A.checkNotNull(c3);
                c3.dismiss();
                A.checkNotNull(((Join)object0));
                CafeInfo cafeInfo0 = ((Join)object0).getCafeInfo();
                int v1 = cafeInfo0 == null || !cafeInfo0.getUseJoinApproval() ? Z0.JoinSuccess_normal : Z0.JoinSuccess_join_approval;
                new m(joinActivity0, 0, 2, null).setMessage(v1).setPositiveButton(Z0.ok, new b(joinActivity0, 6)).show();
                return;
            }
            case 3: {
                c c4 = joinActivity0.u;
                A.checkNotNull(c4);
                c4.dismiss();
                if(((Throwable)object0) instanceof NestedCafeException) {
                    String s3 = ((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode();
                    String s4 = ((NestedCafeException)(((Throwable)object0))).getNestException().getResultMessage();
                    A.checkNotNullExpressionValue(s4, "getResultMessage(...)");
                    String s5 = N.replace$default(s4, "<br />", "\n", false, 4, null);
                    if(s3 != null) {
                        switch(s3) {
                            case "20004": 
                            case "20018": {
                                s5 = joinActivity0.getResources().getString(Z0.MCAFE_MEMBER_JOIN_NORMAL_SAMENICKEXIST);
                                A.checkNotNullExpressionValue(s5, "getString(...)");
                                break;
                            }
                            case "20035": 
                            case "20041": 
                            case "20042": {
                                s5 = joinActivity0.getResources().getString(Z0.CreateView_join_nickname_contains_banned_or_symbols);
                                A.checkNotNullExpressionValue(s5, "getString(...)");
                                break;
                            }
                            case "20066": {
                                s5 = joinActivity0.getResources().getString(Z0.ProfileSetting_cannot_use_emoji);
                                A.checkNotNullExpressionValue(s5, "getString(...)");
                            }
                        }
                    }
                    Toast.makeText(joinActivity0, s5, 0).show();
                }
                return;
            }
            case 4: {
                A.checkNotNullParameter(((Join)object0), "join");
                joinActivity0.getClass();
                if(!((Join)object0).isResultOk()) {
                    d d1 = d.newInstance(((Join)object0));
                    A.checkNotNullExpressionValue(d1, "newInstance(...)");
                    joinActivity0.i(d1);
                }
                else if(((Join)object0).hasJoinQuiz()) {
                    fa.g g0 = fa.g.newInstance(((Join)object0));
                    A.checkNotNullExpressionValue(g0, "newInstance(...)");
                    joinActivity0.i(g0);
                }
                else {
                    joinActivity0.joinFormFragment(((Join)object0));
                }
                c c5 = joinActivity0.u;
                A.checkNotNull(c5);
                c5.dismiss();
                return;
            }
            default: {
                c c0 = joinActivity0.u;
                A.checkNotNull(c0);
                c0.dismiss();
                if(((Throwable)object0) instanceof NestedCafeException) {
                    RequestResult requestResult0 = new RequestResult();
                    String s = ((NestedCafeException)(((Throwable)object0))).getNestException().getResultCode();
                    A.checkNotNullExpressionValue(s, "getResultCode(...)");
                    int v = Integer.parseInt(s);
                    if(20003 == v) {
                        Toast.makeText(joinActivity0, Z0.MCAFE_MEMBER_JOIN_NORMAL_ALREADYJOIN, 0).show();
                        joinActivity0.finish();
                        return;
                    }
                    if(A.areEqual("MREGISTER_FORBIDDEN_DAYS", ((NestedCafeException)(((Throwable)object0))).getNestException().getExceptionCode())) {
                        String s1 = joinActivity0.getApplicationContext().getResources().getString(Z0.Join_not_period_join);
                        A.checkNotNullExpressionValue(s1, "getString(...)");
                        requestResult0.setResultMessage(s1);
                    }
                    else {
                        requestResult0.setResultCode(v);
                        String s2 = ((NestedCafeException)(((Throwable)object0))).getNestException().getResultMessage();
                        A.checkNotNullExpressionValue(s2, "getResultMessage(...)");
                        requestResult0.setResultMessage(N.replace$default(s2, "<br />", "\n", false, 4, null));
                    }
                    d d0 = d.newInstance(requestResult0);
                    A.checkNotNullExpressionValue(d0, "newInstance(...)");
                    joinActivity0.i(d0);
                    return;
                }
                ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Throwable)object0));
                A.checkNotNullExpressionValue(exceptionCode0, "getExceptionCode(...)");
                joinActivity0.v.onCommonFail(joinActivity0, exceptionCode0);
            }
        }
    }
}

