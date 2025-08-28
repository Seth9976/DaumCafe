package aa;

import U7.a;
import android.content.Intent;
import android.net.Uri;
import java.util.Map;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.text.G;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.external.b;
import net.daum.android.cafe.util.z;
import qb.i;

public final class n implements a {
    public final int b;
    public final w c;
    public final String d;
    public final String e;
    public final String f;

    public n(w w0, String s, String s1, String s2, int v) {
        this.b = v;
        this.c = w0;
        this.d = s;
        this.e = s1;
        this.f = s2;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            A.checkNotNull(this.d);
            A.checkNotNull(this.e);
            A.checkNotNull(this.f);
            w w0 = this.c;
            String s = G.trimIndent(("\n            " + z.getTemplateMessage(w0.getActivity(), Z0.CreateResultView_message, new String[]{this.d, this.e}).toString() + "\n            " + androidx.compose.ui.contentcapture.a.p(w0.a(Z0.CreateResultView_invite_url_base), this.f) + "\n            "));
            Intent intent0 = new Intent("android.intent.action.SENDTO");
            intent0.setData(Uri.parse("smsto:"));
            intent0.putExtra("sms_body", s);
            if(intent0.resolveActivity(w0.getActivity().getPackageManager()) != null) {
                w0.getActivity().startActivity(intent0);
                return L.INSTANCE;
            }
            w0.toast(w0.a(Z0.CommentPopUpMenu_url_not_exist_application));
            return L.INSTANCE;
        }
        A.checkNotNull(this.d);
        A.checkNotNull(this.e);
        A.checkNotNull(this.f);
        String s1 = z.getTemplateMessage(this.c.getActivity(), Z0.CreateResultView_message, new String[]{this.d, this.e}).toString();
        Map map0 = new i(this.f).schemeParams();
        b.share$default(this.c.getActivity(), s1, "https://i1.daumcdn.net/cafeimg/161017_mw/cafe_meta_image.png", map0, null, 0, 0x30, null);
        return L.INSTANCE;
    }
}

