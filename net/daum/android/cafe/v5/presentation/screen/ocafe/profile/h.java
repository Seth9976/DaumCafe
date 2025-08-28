package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import U7.l;
import android.content.Context;
import android.text.Editable;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;

public final class h implements l {
    public final int b;
    public final OcafeProfileCreateOrEditFragment c;

    public h(OcafeProfileCreateOrEditFragment ocafeProfileCreateOrEditFragment0, int v) {
        this.b = v;
        this.c = ocafeProfileCreateOrEditFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OcafeProfileCreateOrEditFragment ocafeProfileCreateOrEditFragment0 = this.c;
        switch(this.b) {
            case 0: {
                boolean z = ((Boolean)object0).booleanValue();
                if(z) {
                    ocafeProfileCreateOrEditFragment0.getClass();
                    Context context0 = ocafeProfileCreateOrEditFragment0.requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    WebBrowserActivity.Companion.intent(context0).url("https://m.cafe.daum.net/_agreement").start();
                }
                ocafeProfileCreateOrEditFragment0.n().updateCafeTermAgree(z);
                return L.INSTANCE;
            }
            case 1: {
                ocafeProfileCreateOrEditFragment0.n().updateDraftProfileName(((CharSequence)object0).toString());
                return L.INSTANCE;
            }
            default: {
                ocafeProfileCreateOrEditFragment0.n().updateDescription(String.valueOf(((Editable)object0)));
                return L.INSTANCE;
            }
        }
    }
}

