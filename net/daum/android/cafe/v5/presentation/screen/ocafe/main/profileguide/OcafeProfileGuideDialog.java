package net.daum.android.cafe.v5.presentation.screen.ocafe.main.profileguide;

import Id.h;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.v5.presentation.screen.ocafe.i;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rH\u0016J\r\u0010\u000E\u001A\u00020\u000FH\u0017¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001A\u00020\u000FH\u0002J\b\u0010\u0012\u001A\u00020\u000FH\u0002J\b\u0010\u0013\u001A\u00020\u000FH\u0002R\u001C\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/main/profileguide/OcafeProfileGuideDialog;", "Lnet/daum/android/cafe/widget/popup/CafeComposeBottomSheetMenu;", "<init>", "()V", "listener", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/main/profileguide/OcafeProfileGuideDialog$Listener;", "getListener", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/main/profileguide/OcafeProfileGuideDialog$Listener;", "setListener", "(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/main/profileguide/OcafeProfileGuideDialog$Listener;)V", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "onCreateClick", "onLaterClick", "startGuideActivity", "Listener", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileGuideDialog extends h {
    public static final int $stable;
    public static final a Companion;
    public b c;
    public static final String d;

    static {
        OcafeProfileGuideDialog.Companion = new a(null);
        OcafeProfileGuideDialog.$stable = 8;
        String s = OcafeProfileGuideDialog.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        OcafeProfileGuideDialog.d = s;
    }

    public OcafeProfileGuideDialog() {
        super();
    }

    @Override  // Id.h
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xC56F53A4);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            boolean z = ((s)o1).changedInstance(this);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new U7.a() {
                    {
                        super(0, object0, OcafeProfileGuideDialog.class, "startGuideActivity", "startGuideActivity()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        OcafeProfileGuideDialog.access$startGuideActivity(((OcafeProfileGuideDialog)this.receiver));
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            boolean z1 = ((s)o1).changedInstance(this);
            Object object1 = ((s)o1).rememberedValue();
            if(z1 || object1 == o.Companion.getEmpty()) {
                object1 = new U7.a() {
                    {
                        super(0, object0, OcafeProfileGuideDialog.class, "onLaterClick", "onLaterClick()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        OcafeProfileGuideDialog.access$onLaterClick(((OcafeProfileGuideDialog)this.receiver));
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            boolean z2 = ((s)o1).changedInstance(this);
            Object object2 = ((s)o1).rememberedValue();
            if(z2 || object2 == o.Companion.getEmpty()) {
                object2 = new U7.a() {
                    {
                        super(0, object0, OcafeProfileGuideDialog.class, "onCreateClick", "onCreateClick()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        OcafeProfileGuideDialog.access$onCreateClick(((OcafeProfileGuideDialog)this.receiver));
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            d.OcafeProfileGuideScreen(((U7.a)object0), ((U7.a)object1), ((U7.a)object2), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 20));
        }
    }

    public static final void access$onCreateClick(OcafeProfileGuideDialog ocafeProfileGuideDialog0) {
        ocafeProfileGuideDialog0.dismissAllowingStateLoss();
        b b0 = ocafeProfileGuideDialog0.c;
        if(b0 != null) {
            ((i)b0).onClickCreateProfile();
        }
    }

    public static final void access$onLaterClick(OcafeProfileGuideDialog ocafeProfileGuideDialog0) {
        ocafeProfileGuideDialog0.dismissAllowingStateLoss();
        b b0 = ocafeProfileGuideDialog0.c;
        if(b0 != null) {
            ((i)b0).onClickCreateLater();
        }
    }

    public static final void access$startGuideActivity(OcafeProfileGuideDialog ocafeProfileGuideDialog0) {
        ocafeProfileGuideDialog0.getClass();
        Context context0 = ocafeProfileGuideDialog0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        WebBrowserActivity.Companion.intent(context0).url("https://cafe.daum.net/supporters/N2Kx/2").start();
        t.click$default(Section.top, Page.table, Layer.popup_info_btn, null, null, null, 56, null);
    }

    public final b getListener() {
        return this.c;
    }

    @Override  // U4.r
    public Dialog onCreateDialog(Bundle bundle0) {
        Dialog dialog0 = super.onCreateDialog(bundle0);
        A.checkNotNullExpressionValue(dialog0, "onCreateDialog(...)");
        dialog0.setOnShowListener(new com.kakao.keditor.plugin.common.b(dialog0, 1));
        return dialog0;
    }

    public final void setListener(b b0) {
        this.c = b0;
    }
}

