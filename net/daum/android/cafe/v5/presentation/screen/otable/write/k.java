package net.daum.android.cafe.v5.presentation.screen.otable.write;

import Ib.r;
import U7.a;
import java.util.Map;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.Y;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.c;

public final class k implements a {
    public final int b;
    public final OtableWriteActivity c;
    public final r d;

    public k(OtableWriteActivity otableWriteActivity0, r r0, int v) {
        this.b = v;
        this.c = otableWriteActivity0;
        this.d = r0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Map map0;
        r r0 = this.d;
        if(this.b != 0) {
            A.checkNotNullExpressionValue(r0.etTitle, "etTitle");
            OtableWriteActivity otableWriteActivity0 = this.c;
            j j0 = new j(otableWriteActivity0, 2);
            otableWriteActivity0.getClass();
            String s = r0.etTitle.getText().toString();
            if(s.length() == 0) {
                Y.toast(Z0.WriteArticleActivity_no_subject);
                map0 = null;
            }
            else if(otableWriteActivity0.h().isEmpty()) {
                Y.toast(Z0.WriteArticleActivity_no_content);
                map0 = null;
            }
            else {
                otableWriteActivity0.i().writeWithTable(s, j0);
                map0 = otableWriteActivity0.D.length() <= 0 || otableWriteActivity0.E.length() <= 0 ? null : new c(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, otableWriteActivity0.D, otableWriteActivity0.E, null, null, 0x67FFFFF, null).toMap();
            }
            net.daum.android.cafe.activity.a.clickCode$default(otableWriteActivity0, Layer.post_btn, null, null, map0, 6, null);
            return L.INSTANCE;
        }
        this.c.i().copyForDebug(r0.keditorView.exportToJson());
        Y.toast("copy");
        return L.INSTANCE;
    }
}

