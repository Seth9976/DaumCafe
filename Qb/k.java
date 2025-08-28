package qb;

import android.app.Activity;
import android.content.Intent;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.share.ShareType;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.external.b;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.util.H;

public abstract class k {
    public static final int $stable = 8;
    public final Activity a;
    public final int b;

    public k(Activity activity0) {
        A.checkNotNullParameter(activity0, "hostActivity");
        super();
        this.a = activity0;
        this.b = Z0.kakao_link_button;
    }

    public void a() {
        Intent intent0 = new Intent("android.intent.action.SEND");
        intent0.setType("text/plain");
        intent0.putExtra("android.intent.extra.SUBJECT", "다음카페");
        intent0.putExtra("android.intent.extra.TEXT", U.fromHtml$default(this.getShareTitle(), null, 1, null) + " " + this.getShareLinkUrl());
        Intent intent1 = Intent.createChooser(intent0, this.a.getResources().getString(Z0.SendShare_choose_application));
        A.checkNotNullExpressionValue(intent1, "createChooser(...)");
        A.checkNotNullParameter(intent1, "intent");
        Activity activity0 = this.a;
        if(!activity0.isFinishing()) {
            activity0.startActivity(intent1);
        }
    }

    public int getButtonRes() {
        return this.b;
    }

    public abstract String getImgUrl();

    public abstract Page getPage();

    public abstract Map getSchemeParams();

    public abstract Section getSection();

    public abstract String getShareDesc();

    public abstract String getShareLinkUrl();

    public abstract String getShareTitle();

    public final void selectPlatform(ShareType shareType0) {
        Layer layer0;
        A.checkNotNullParameter(shareType0, "which");
        int[] arr_v = j.$EnumSwitchMapping$0;
        switch(arr_v[shareType0.ordinal()]) {
            case 1: {
                String s = this.getShareLinkUrl();
                H.copy(this.a, s, Z0.ShareArticleExecutor_toast_url_copy_success);
                break;
            }
            case 2: {
                this.sendKakaoTalk();
                break;
            }
            case 3: {
                this.a();
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        Section section0 = this.getSection();
        Page page0 = this.getPage();
        switch(arr_v[shareType0.ordinal()]) {
            case 1: {
                layer0 = Layer.urlcopy_btn;
                break;
            }
            case 2: {
                layer0 = Layer.kakaotalk_btn;
                break;
            }
            case 3: {
                layer0 = Layer.more_btn_2;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        t.click$default(section0, page0, layer0, null, null, null, 56, null);
    }

    public void sendKakaoTalk() {
        String s = this.getShareTitle();
        String s1 = this.getImgUrl();
        Map map0 = this.getSchemeParams();
        String s2 = this.getShareLinkUrl();
        int v = this.getButtonRes();
        b.share(this.a, s, s1, map0, s2, v);
    }
}

