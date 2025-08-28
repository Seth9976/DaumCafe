package g9;

import A7.g;
import java.util.ArrayList;
import java.util.Iterator;
import net.daum.android.cafe.activity.cafe.apply.event.a;
import net.daum.android.cafe.model.apply.ApplyAnswer;
import net.daum.android.cafe.model.apply.ApplyDetailResult;
import net.daum.android.cafe.model.apply.ApplyFormResult;
import net.daum.android.cafe.model.apply.ApplyQuestion;
import net.daum.android.cafe.model.apply.ApplyWriteResult;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class z implements g {
    public final int b;
    public final C c;

    public z(C c0, int v) {
        this.b = v;
        this.c = c0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        C c0 = this.c;
        switch(this.b) {
            case 0: {
                c0.applyEventBus.produceEvent(new a(c0.y, ((ApplyWriteResult)object0).getConfig().getArticleId()));
                c0.j();
                return;
            }
            case 1: {
                c0.p(((Throwable)object0));
                return;
            }
            case 2: {
                c0.getClass();
                if(((ApplyFormResult)object0) == null) {
                    c0.q(ErrorLayoutType.API_RESULT_EXCEPTION);
                    return;
                }
                if(!((ApplyFormResult)object0).isProgressing()) {
                    c0.q(ErrorLayoutType.APPLY_WRITE_OVER_WRITE_PERIOD);
                    return;
                }
                c0.s.setVisibility(8);
                c0.E.setQuestionData(((ApplyFormResult)object0).getForm().getQuestions(), true);
                c0.n();
                return;
            }
            case 3: {
                c0.getClass();
                c0.q(C.m(((Throwable)object0)));
                return;
            }
            default: {
                c0.getClass();
                if(((ApplyDetailResult)object0) == null) {
                    c0.q(ErrorLayoutType.API_RESULT_EXCEPTION);
                    return;
                }
                if(!((ApplyDetailResult)object0).isProgressing()) {
                    c0.q(ErrorLayoutType.APPLY_WRITE_OVER_WRITE_PERIOD);
                    return;
                }
                c0.n();
                ArrayList arrayList0 = ((ApplyDetailResult)object0).getApply().getForm().getQuestions();
                Iterator iterator0 = arrayList0.iterator();
                while(iterator0.hasNext()) {
                    String s = "";
                    Object object1 = iterator0.next();
                    int v = ((ApplyQuestion)object1).getQuestionId();
                    for(Object object2: ((ApplyDetailResult)object0).getAnswers()) {
                        ApplyAnswer applyAnswer0 = (ApplyAnswer)object2;
                        if(applyAnswer0.getQuestionId() == v) {
                            s = applyAnswer0.getAnswer();
                            break;
                        }
                    }
                    ((ApplyQuestion)object1).setAnswer(s);
                }
                c0.s.setVisibility(8);
                c0.E.setQuestionData(arrayList0, true);
            }
        }
    }
}

