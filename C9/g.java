package C9;

import N8.a;
import S9.d;
import Vc.m0;
import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeEventType;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.homemain.apphome.AppHomeRepository;
import net.daum.android.cafe.activity.image.n;
import net.daum.android.cafe.activity.setting.keyword.j;
import net.daum.android.cafe.activity.write.memo.e;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.homeedit.AppHomeDownloadResult;
import net.daum.android.cafe.util.x0;
import sc.c;

public final class g implements A7.g {
    public final int b;
    public final Object c;

    public g(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                Integer integer0 = (Integer)object0;
                ((i)object1).getClass();
                t.click(Section.cafe, Page.openchat_list, Layer.openchat_start_btn);
                ((i)object1).h.validateAndCreateChat(((i)object1).j.getText().toString(), ((i)object1).m.getText().toString(), ((i)object1).p.getText().toString(), ((int)(((Integer)((i)object1).t.getTag()))), ((int)(((Integer)((i)object1).s.getTag()))), ((int)(((Integer)((i)object1).u.getTag()))), ((i)object1).v.getText().toString());
                return;
            }
            case 1: {
                ((a)object1).invoke(object0);
                return;
            }
            case 2: {
                A.checkNotNull(((Throwable)object0));
                x0.showToast(((Context)object1), c.getBlockRequestFailureResId(((Throwable)object0)));
                return;
            }
            case 3: {
                ((a)object1).invoke(object0);
                return;
            }
            case 4: {
                ((S9.c)object1).invoke(object0);
                return;
            }
            case 5: {
                ((d)object1).invoke(object0);
                return;
            }
            case 6: {
                ((d)object1).invoke(object0);
                return;
            }
            case 7: {
                ((d)object1).invoke(object0);
                return;
            }
            case 8: {
                ((d)object1).invoke(object0);
                return;
            }
            case 9: {
                ((Bc.c)object1).invoke(object0);
                return;
            }
            case 10: {
                ((d)object1).invoke(object0);
                return;
            }
            case 11: {
                ((d)object1).invoke(object0);
                return;
            }
            case 12: {
                ((d)object1).invoke(object0);
                return;
            }
            case 13: {
                ((d)object1).invoke(object0);
                return;
            }
            case 14: {
                Throwable throwable0 = (Throwable)object0;
                x0.showToast(((X8.a)object1).b, Z0.ArticleView_toast_message_cannot_go_scrap_article);
                return;
            }
            case 15: {
                Throwable throwable1 = (Throwable)object0;
                ((CafeHomeViewModel)object1).setEvent(CafeHomeEventType.UnblockFailure);
                return;
            }
            case 16: {
                A.checkNotNull(((AppHomeDownloadResult)object0));
                ((AppHomeRepository)object1).requestUpdateAppHome(((AppHomeDownloadResult)object0));
                return;
            }
            case 17: {
                ((a)object1).invoke(object0);
                return;
            }
            case 18: {
                ((n)object1).invoke(object0);
                return;
            }
            case 19: {
                ((n)object1).invoke(object0);
                return;
            }
            case 20: {
                ((n)object1).invoke(object0);
                return;
            }
            case 21: {
                ((n)object1).invoke(object0);
                return;
            }
            case 22: {
                ((o)object1).invoke(object0);
                return;
            }
            case 23: {
                ((e)object1).invoke(object0);
                return;
            }
            case 24: {
                ((net.daum.android.cafe.activity.write.article.o)object1).invoke(object0);
                return;
            }
            case 25: {
                ((e)object1).invoke(object0);
                return;
            }
            case 26: {
                ((net.daum.android.cafe.activity.write.article.o)object1).invoke(object0);
                return;
            }
            case 27: {
                ((j)object1).invoke(object0);
                return;
            }
            case 28: {
                ((m0)object1).invoke(object0);
                return;
            }
            default: {
                ((j)object1).invoke(object0);
            }
        }
    }
}

