package net.daum.android.cafe.v5.presentation.screen.view;

import Fa.W;
import U7.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.a;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.v5.presentation.screen.composable.common.F0;
import ud.c;
import ud.i;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u00100\u001A\u00020$2\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005J\u0010\u00101\u001A\u00020$2\u0006\u00102\u001A\u00020\u000BH\u0016J\r\u00103\u001A\u00020$H\u0017¢\u0006\u0002\u00104J\u0010\u00105\u001A\u00020$2\u0006\u00106\u001A\u00020\u000BH\u0002J\u0010\u00107\u001A\u00020\u00132\u0006\u0010\f\u001A\u00020\u000BH\u0002R+\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u000B8F@FX\u0086\u008E\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R+\u0010\u0014\u001A\u00020\u00132\u0006\u0010\n\u001A\u00020\u00138F@FX\u0086\u008E\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0012\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010\u001A\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u000B8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u001D\u0010\u0012\u001A\u0004\b\u001B\u0010\u000E\"\u0004\b\u001C\u0010\u0010R+\u0010\u001E\u001A\u00020\u00132\u0006\u0010\n\u001A\u00020\u00138F@FX\u0086\u008E\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0012\u001A\u0004\b\u001F\u0010\u0016\"\u0004\b \u0010\u0018R4\u0010\"\u001A\u001C\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020$\u0018\u00010#j\n\u0012\u0004\u0012\u00020\u000B\u0018\u0001`%X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R\u001C\u0010*\u001A\u0004\u0018\u00010+X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00068"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/view/CafeSwitchComposeView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "<set-?>", "", "checked", "getChecked", "()Z", "setChecked", "(Z)V", "checked$delegate", "Landroidx/compose/runtime/MutableState;", "", "label", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "label$delegate", "composeEnabled", "getComposeEnabled", "setComposeEnabled", "composeEnabled$delegate", "composeContentDescription", "getComposeContentDescription", "setComposeContentDescription", "composeContentDescription$delegate", "listener", "Lkotlin/Function1;", "", "Lnet/daum/android/cafe/extension/CafeConsumer;", "getListener", "()Lkotlin/jvm/functions/Function1;", "setListener", "(Lkotlin/jvm/functions/Function1;)V", "onItemClickListener", "Landroid/view/View$OnClickListener;", "getOnItemClickListener", "()Landroid/view/View$OnClickListener;", "setOnItemClickListener", "(Landroid/view/View$OnClickListener;)V", "init", "setEnabled", "enabled", "Content", "(Landroidx/compose/runtime/Composer;I)V", "onCheckedChange", "value", "makeContentDescription", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeSwitchComposeView extends a {
    public static final int $stable = 8;
    public final D0 j;
    public final D0 k;
    public final D0 l;
    public final D0 m;
    public l n;
    public View.OnClickListener o;

    public CafeSwitchComposeView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafeSwitchComposeView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeSwitchComposeView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.j = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.k = S1.mutableStateOf$default("", null, 2, null);
        this.l = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.m = S1.mutableStateOf$default("", null, 2, null);
        this.init(attributeSet0);
    }

    public CafeSwitchComposeView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // androidx.compose.ui.platform.a
    public void Content(o o0, int v) {
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xFF985CCD);
        if((((v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            i.CafeTheme(false, false, b.rememberComposableLambda(-1183158580, true, new W(this, 20), o1, 54), o1, 0x180, 3);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(this, v, 9));
        }
    }

    public static L c(CafeSwitchComposeView cafeSwitchComposeView0, o o0, int v) {
        if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return L.INSTANCE;
        }
        t t0 = w.Companion;
        boolean z = ((androidx.compose.runtime.s)o0).changedInstance(cafeSwitchComposeView0);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new e(cafeSwitchComposeView0, 0);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        w w0 = q.clearAndSetSemantics(t0, ((l)object0));
        boolean z1 = cafeSwitchComposeView0.getComposeEnabled();
        boolean z2 = cafeSwitchComposeView0.getChecked();
        String s = cafeSwitchComposeView0.getLabel();
        k0 k00 = k0.copy-p1EtxEg$default(c.INSTANCE.getTypography(((androidx.compose.runtime.s)o0), 6).getBody3(), c.INSTANCE.getColors(((androidx.compose.runtime.s)o0), 6).getType1(((androidx.compose.runtime.s)o0), 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 0xFFFFFE, null);
        boolean z3 = ((androidx.compose.runtime.s)o0).changedInstance(cafeSwitchComposeView0);
        Object object1 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z3 || object1 == o.Companion.getEmpty()) {
            object1 = new e(cafeSwitchComposeView0, 1);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object1);
        }
        F0.CafeSwitch(w0, s, k00, z1, z2, ((l)object1), ((androidx.compose.runtime.s)o0), 0, 0);
        return L.INSTANCE;
    }

    public final boolean getChecked() {
        return ((Boolean)this.j.getValue()).booleanValue();
    }

    public final String getComposeContentDescription() {
        return (String)this.m.getValue();
    }

    private final boolean getComposeEnabled() {
        return ((Boolean)this.l.getValue()).booleanValue();
    }

    public final String getLabel() {
        return (String)this.k.getValue();
    }

    public final l getListener() {
        return this.n;
    }

    public final View.OnClickListener getOnItemClickListener() {
        return this.o;
    }

    public final void init(AttributeSet attributeSet0) {
        if(attributeSet0 == null) {
            return;
        }
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, b1.CafeSwitchComposeView);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        this.setEnabled(typedArray0.getBoolean(b1.CafeSwitchComposeView_enabled, true));
        this.setChecked(typedArray0.getBoolean(b1.CafeSwitchComposeView_checked, false));
        String s = typedArray0.getString(b1.CafeSwitchComposeView_label);
        if(s == null) {
            s = "";
        }
        this.setLabel(s);
        typedArray0.recycle();
        CharSequence charSequence0 = this.getContentDescription();
        if(charSequence0 != null) {
            this.setComposeContentDescription(charSequence0.toString());
        }
        this.setImportantForAccessibility(2);
    }

    public final void setChecked(boolean z) {
        this.j.setValue(Boolean.valueOf(z));
    }

    public final void setComposeContentDescription(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.m.setValue(s);
    }

    private final void setComposeEnabled(boolean z) {
        this.l.setValue(Boolean.valueOf(z));
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.setComposeEnabled(z);
    }

    public final void setLabel(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.k.setValue(s);
    }

    public final void setListener(l l0) {
        this.n = l0;
    }

    public final void setOnItemClickListener(View.OnClickListener view$OnClickListener0) {
        this.o = view$OnClickListener0;
    }
}

