package Q8;

import Ab.w;
import D9.q;
import M8.c;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import androidx.fragment.app.O;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.I;
import net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity;
import net.daum.android.cafe.activity.write.article.data.dto.BoardHasCDMTemplate;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Rolecode;
import net.daum.android.cafe.model.profile.Member;
import net.daum.android.cafe.util.x0;
import v7.N;

public final class e implements DialogInterface.OnClickListener {
    public final int b;
    public final Object c;
    public final Serializable d;
    public final Object e;

    public e(int v, Serializable serializable0, Object object0, Object object1) {
        this.b = v;
        this.e = object0;
        this.c = object1;
        this.d = serializable0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        Serializable serializable0 = this.d;
        Object object0 = this.c;
        Object object1 = this.e;
        switch(this.b) {
            case 0: {
                dialogInterface0.dismiss();
                ((f)object1).getClass();
                w.startWriteArticleActivity(((O)object0), ((Article)serializable0).getCafeInfo().getGrpcode(), ((Article)serializable0).getFldid(), ((Article)serializable0), RequestCode.WRITE_ACTIVITY_EDIT.getCode());
                return;
            }
            case 1: {
                ((m)object1).getClass();
                String s = ((Article)serializable0).getGrpcode();
                N n0 = ((m)object1).b.getBoardList(s);
                A.checkNotNullExpressionValue(n0, "getBoardList(...)");
                k k0 = new k(((m)object1), ((Article)serializable0), ((O)object0), 0);
                l l0 = new l(((O)object0), 0);
                ((m)object1).a.subscribe(n0, k0, l0);
                dialogInterface0.dismiss();
                return;
            }
            case 2: {
                ((r)object1).getClass();
                String s1 = ((Article)serializable0).getGrpcode();
                N n1 = ((r)object1).b.spamArticle(s1, ((Article)serializable0).getFldid(), ((Article)serializable0).getDataidToString());
                A.checkNotNullExpressionValue(n1, "spamArticle(...)");
                c c0 = new c(((O)object0), 9, ((r)object1), ((Article)serializable0));
                q q0 = new q(9, ((r)object1), ((O)object0));
                ((r)object1).a.subscribe(n1, c0, q0);
                dialogInterface0.dismiss();
                return;
            }
            case 3: {
                ((gb.f)object1).i.unSubscribe(((String)object0), ((String)serializable0));
                dialogInterface0.dismiss();
                return;
            }
            case 4: {
                if(v < 0 || v >= ((List)object1).size()) {
                    x0.showToast(((I)object0).a, Z0.ProfileSetting_modify_grade_fail);
                }
                else {
                    ((I)object0).getClass();
                    String s2 = ((Rolecode)((List)object1).get(v)).getCode();
                    if(A.areEqual(((Member)serializable0).getRolecode(), s2)) {
                        x0.showToast(((I)object0).a, Z0.ProfileSetting_modify_grade);
                    }
                    else {
                        A.checkNotNull(s2);
                        ((I)object0).c.changeRoleCode(((Member)serializable0).getUserid(), s2);
                    }
                }
                dialogInterface0.dismiss();
                return;
            }
            default: {
                dialogInterface0.dismiss();
                ((CafeWriteArticleActivity)object1).h(((BoardHasCDMTemplate)object0), ((String)serializable0));
            }
        }
    }
}

