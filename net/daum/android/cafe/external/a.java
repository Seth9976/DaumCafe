package net.daum.android.cafe.external;

import Vc.j0;
import android.content.Context;
import com.kakao.sdk.partner.share.ShareClientKt;
import com.kakao.sdk.share.ShareClient;
import com.kakao.sdk.template.model.Button;
import com.kakao.sdk.template.model.Content;
import com.kakao.sdk.template.model.FeedTemplate;
import com.kakao.sdk.template.model.Link;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class a implements U7.a {
    public final String b;
    public final String c;
    public final Context d;
    public final int e;
    public final Map f;
    public final String g;

    public a(Context context0, String s, String s1, Map map0, String s2, int v) {
        super();
        this.b = s;
        this.c = s1;
        this.d = context0;
        this.e = v;
        this.f = map0;
        this.g = s2;
    }

    @Override  // U7.a
    public final Object invoke() {
        Context context0 = this.d;
        String s = context0.getString(this.e);
        A.checkNotNullExpressionValue(s, "getString(...)");
        b.INSTANCE.getClass();
        Link link0 = new Link(this.g, this.g, null, null, 12, null);
        Content content0 = new Content(this.b, this.c, link0, null, null, null, 56, null);
        LinkedHashMap linkedHashMap0 = b.b(this.f);
        LinkedHashMap linkedHashMap1 = b.b(this.f);
        FeedTemplate feedTemplate0 = new FeedTemplate(content0, null, null, f0.listOf(new Button(s, new Link(this.g, this.g, linkedHashMap0, linkedHashMap1))), null, 22, null);
        try {
            ShareClient shareClient0 = ShareClient.Companion.getInstance();
            String s1 = context0.getString(Z0.kakao_extra_app_key);
            A.checkNotNullExpressionValue(s1, "getString(...)");
            ShareClientKt.shareDefaultForPartner$default(shareClient0, context0, s1, feedTemplate0, null, new j0(context0, 2), 8, null);
        }
        catch(Exception exception0) {
            b.INSTANCE.getClass();
            b.c(context0, exception0);
        }
        return L.INSTANCE;
    }
}

