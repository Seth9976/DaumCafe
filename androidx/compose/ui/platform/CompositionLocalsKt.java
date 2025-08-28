package androidx.compose.ui.platform;

import N.d;
import R.a;
import S.c;
import U7.p;
import androidx.compose.runtime.B;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.input.pointer.v;
import androidx.compose.ui.node.X0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import kotlin.L;
import kotlin.f;

public abstract class CompositionLocalsKt {
    public static final Z0 a;
    public static final Z0 b;
    public static final Z0 c;
    public static final Z0 d;
    public static final Z0 e;
    public static final Z0 f;
    public static final Z0 g;
    public static final Z0 h;
    public static final Z0 i;
    public static final Z0 j;
    public static final Z0 k;
    public static final Z0 l;
    public static final Z0 m;
    public static final Z0 n;
    public static final Z0 o;
    public static final Z0 p;
    public static final Z0 q;
    public static final Z0 r;
    public static final Z0 s;
    public static final Z0 t;

    static {
        CompositionLocalsKt.a = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalAccessibilityManager.1.INSTANCE);
        CompositionLocalsKt.b = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalAutofill.1.INSTANCE);
        CompositionLocalsKt.c = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalAutofillTree.1.INSTANCE);
        CompositionLocalsKt.d = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalClipboardManager.1.INSTANCE);
        CompositionLocalsKt.e = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalGraphicsContext.1.INSTANCE);
        CompositionLocalsKt.f = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalDensity.1.INSTANCE);
        CompositionLocalsKt.g = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalFocusManager.1.INSTANCE);
        CompositionLocalsKt.h = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalFontLoader.1.INSTANCE);
        CompositionLocalsKt.i = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalFontFamilyResolver.1.INSTANCE);
        CompositionLocalsKt.j = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalHapticFeedback.1.INSTANCE);
        CompositionLocalsKt.k = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalInputModeManager.1.INSTANCE);
        CompositionLocalsKt.l = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalLayoutDirection.1.INSTANCE);
        CompositionLocalsKt.m = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalTextInputService.1.INSTANCE);
        CompositionLocalsKt.n = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalSoftwareKeyboardController.1.INSTANCE);
        CompositionLocalsKt.o = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalTextToolbar.1.INSTANCE);
        CompositionLocalsKt.p = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalUriHandler.1.INSTANCE);
        CompositionLocalsKt.q = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalViewConfiguration.1.INSTANCE);
        CompositionLocalsKt.r = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalWindowInfo.1.INSTANCE);
        CompositionLocalsKt.s = CompositionLocalKt.staticCompositionLocalOf(CompositionLocalsKt.LocalPointerIconService.1.INSTANCE);
        CompositionLocalsKt.t = CompositionLocalKt.compositionLocalOf$default(null, CompositionLocalsKt.LocalProvidableScrollCaptureInProgress.1.INSTANCE, 1, null);
    }

    public static final void ProvideCommonCompositionLocals(X0 x00, u1 u10, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x34224BAD);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(x00) : ((s)o1).changedInstance(x00)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((v & 0x40) == 0 ? ((s)o1).changed(u10) : ((s)o1).changedInstance(u10)) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            n n0 = ((AndroidComposeView)x00).getAccessibilityManager();
            a1 a10 = CompositionLocalsKt.a.provides(n0);
            d d0 = ((AndroidComposeView)x00).getAutofill();
            a1 a11 = CompositionLocalsKt.b.provides(d0);
            a1 a12 = CompositionLocalsKt.c.provides(((AndroidComposeView)x00).getAutofillTree());
            x0 x01 = ((AndroidComposeView)x00).getClipboardManager();
            a1 a13 = CompositionLocalsKt.d.provides(x01);
            e e0 = ((AndroidComposeView)x00).getDensity();
            a1 a14 = CompositionLocalsKt.f.provides(e0);
            a1 a15 = CompositionLocalsKt.g.provides(((AndroidComposeView)x00).getFocusOwner());
            androidx.compose.ui.text.font.p p1 = ((AndroidComposeView)x00).getFontLoader();
            a1 a16 = CompositionLocalsKt.h.providesDefault(p1);
            androidx.compose.ui.text.font.s s0 = ((AndroidComposeView)x00).getFontFamilyResolver();
            a1 a17 = CompositionLocalsKt.i.providesDefault(s0);
            a a0 = ((AndroidComposeView)x00).getHapticFeedBack();
            a1 a18 = CompositionLocalsKt.j.provides(a0);
            c c0 = ((AndroidComposeView)x00).getInputModeManager();
            a1 a19 = CompositionLocalsKt.k.provides(c0);
            LayoutDirection layoutDirection0 = ((AndroidComposeView)x00).getLayoutDirection();
            a1 a110 = CompositionLocalsKt.l.provides(layoutDirection0);
            a1 a111 = CompositionLocalsKt.m.provides(((AndroidComposeView)x00).getTextInputService());
            r1 r10 = ((AndroidComposeView)x00).getSoftwareKeyboardController();
            a1 a112 = CompositionLocalsKt.n.provides(r10);
            s1 s10 = ((AndroidComposeView)x00).getTextToolbar();
            a1 a113 = CompositionLocalsKt.o.provides(s10);
            a1 a114 = CompositionLocalsKt.p.provides(u10);
            F1 f10 = ((AndroidComposeView)x00).getViewConfiguration();
            a1 a115 = CompositionLocalsKt.q.provides(f10);
            R1 r11 = ((AndroidComposeView)x00).getWindowInfo();
            a1 a116 = CompositionLocalsKt.r.provides(r11);
            v v2 = ((AndroidComposeView)x00).getPointerIconService();
            CompositionLocalKt.CompositionLocalProvider(new a1[]{a10, a11, a12, a13, a14, a15, a16, a17, a18, a19, a110, a111, a112, a113, a114, a115, a116, CompositionLocalsKt.s.provides(v2), CompositionLocalsKt.e.provides(((AndroidComposeView)x00).getGraphicsContext())}, p0, o1, v1 >> 3 & 0x70 | a1.$stable);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        androidx.compose.runtime.u1 u11 = ((s)o1).endRestartGroup();
        if(u11 != null) {
            ((RecomposeScopeImpl)u11).updateScope(new p(x00, u10, p0, v) {
                final int $$changed;
                final p $content;
                final X0 $owner;
                final u1 $uriHandler;

                {
                    this.$owner = x00;
                    this.$uriHandler = u10;
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    CompositionLocalsKt.ProvideCommonCompositionLocals(this.$owner, this.$uriHandler, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final Void access$noLocalProvidedFor(String s) {
        throw new IllegalStateException(("CompositionLocal " + s + " not present").toString());
    }

    public static final Z0 getLocalAccessibilityManager() {
        return CompositionLocalsKt.a;
    }

    public static final Z0 getLocalAutofill() {
        return CompositionLocalsKt.b;
    }

    public static void getLocalAutofill$annotations() {
    }

    public static final Z0 getLocalAutofillTree() {
        return CompositionLocalsKt.c;
    }

    public static void getLocalAutofillTree$annotations() {
    }

    public static final Z0 getLocalClipboardManager() {
        return CompositionLocalsKt.d;
    }

    public static final Z0 getLocalDensity() {
        return CompositionLocalsKt.f;
    }

    public static final Z0 getLocalFocusManager() {
        return CompositionLocalsKt.g;
    }

    public static final Z0 getLocalFontFamilyResolver() {
        return CompositionLocalsKt.i;
    }

    public static final Z0 getLocalFontLoader() {
        return CompositionLocalsKt.h;
    }

    @f
    public static void getLocalFontLoader$annotations() {
    }

    public static final Z0 getLocalGraphicsContext() {
        return CompositionLocalsKt.e;
    }

    public static final Z0 getLocalHapticFeedback() {
        return CompositionLocalsKt.j;
    }

    public static final Z0 getLocalInputModeManager() {
        return CompositionLocalsKt.k;
    }

    public static final Z0 getLocalLayoutDirection() {
        return CompositionLocalsKt.l;
    }

    public static final Z0 getLocalPointerIconService() {
        return CompositionLocalsKt.s;
    }

    public static final Z0 getLocalProvidableScrollCaptureInProgress() {
        return CompositionLocalsKt.t;
    }

    public static final B getLocalScrollCaptureInProgress() {
        return CompositionLocalsKt.t;
    }

    public static final Z0 getLocalSoftwareKeyboardController() {
        return CompositionLocalsKt.n;
    }

    public static final Z0 getLocalTextInputService() {
        return CompositionLocalsKt.m;
    }

    @f
    public static void getLocalTextInputService$annotations() {
    }

    public static final Z0 getLocalTextToolbar() {
        return CompositionLocalsKt.o;
    }

    public static final Z0 getLocalUriHandler() {
        return CompositionLocalsKt.p;
    }

    public static final Z0 getLocalViewConfiguration() {
        return CompositionLocalsKt.q;
    }

    public static final Z0 getLocalWindowInfo() {
        return CompositionLocalsKt.r;
    }
}

