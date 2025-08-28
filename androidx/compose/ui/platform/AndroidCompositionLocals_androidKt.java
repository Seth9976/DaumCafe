package androidx.compose.ui.platform;

import U7.l;
import U7.p;
import Z.f;
import Z.i;
import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.h;
import androidx.compose.runtime.u1;
import kotlin.L;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001A%\u0010\u0005\u001A\u00020\u00032\u0006\u0010\u0001\u001A\u00020\u00002\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\"\u001D\u0010\r\u001A\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u000B\u0010\f\"\u001D\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u000E0\u00078\u0006¢\u0006\f\n\u0004\b\u000F\u0010\n\u001A\u0004\b\u0010\u0010\f\" \u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00120\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\n\u001A\u0004\b\u0014\u0010\f\" \u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00160\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\n\u001A\u0004\b\u0018\u0010\f\"\u001D\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001A0\u00078\u0006¢\u0006\f\n\u0004\b\u001B\u0010\n\u001A\u0004\b\u001C\u0010\f\"\u001D\u0010!\u001A\b\u0012\u0004\u0012\u00020\u001E0\u00078\u0006¢\u0006\f\n\u0004\b\u001F\u0010\n\u001A\u0004\b \u0010\f\" \u0010&\u001A\b\u0012\u0004\u0012\u00020\"0\u00078FX\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010%\u001A\u0004\b#\u0010\f¨\u0006(²\u0006\u000E\u0010\'\u001A\u00020\b8\n@\nX\u008A\u008E\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "Lkotlin/Function0;", "Lkotlin/L;", "content", "ProvideAndroidCompositionLocals", "(Landroidx/compose/ui/platform/AndroidComposeView;LU7/p;Landroidx/compose/runtime/o;I)V", "Landroidx/compose/runtime/Z0;", "Landroid/content/res/Configuration;", "a", "Landroidx/compose/runtime/Z0;", "getLocalConfiguration", "()Landroidx/compose/runtime/Z0;", "LocalConfiguration", "Landroid/content/Context;", "b", "getLocalContext", "LocalContext", "LZ/f;", "c", "getLocalImageVectorCache", "LocalImageVectorCache", "LZ/i;", "d", "getLocalResourceIdCache", "LocalResourceIdCache", "Landroidx/savedstate/k;", "e", "getLocalSavedStateRegistryOwner", "LocalSavedStateRegistryOwner", "Landroid/view/View;", "f", "getLocalView", "LocalView", "Landroidx/lifecycle/F;", "getLocalLifecycleOwner", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "configuration", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 0x30)
public final class AndroidCompositionLocals_androidKt {
    public static final Z0 a;
    public static final Z0 b;
    public static final Z0 c;
    public static final Z0 d;
    public static final Z0 e;
    public static final Z0 f;

    static {
        AndroidCompositionLocals_androidKt.a = CompositionLocalKt.compositionLocalOf$default(null, AndroidCompositionLocals_androidKt.LocalConfiguration.1.INSTANCE, 1, null);
        AndroidCompositionLocals_androidKt.b = CompositionLocalKt.staticCompositionLocalOf(AndroidCompositionLocals_androidKt.LocalContext.1.INSTANCE);
        AndroidCompositionLocals_androidKt.c = CompositionLocalKt.staticCompositionLocalOf(AndroidCompositionLocals_androidKt.LocalImageVectorCache.1.INSTANCE);
        AndroidCompositionLocals_androidKt.d = CompositionLocalKt.staticCompositionLocalOf(AndroidCompositionLocals_androidKt.LocalResourceIdCache.1.INSTANCE);
        AndroidCompositionLocals_androidKt.e = CompositionLocalKt.staticCompositionLocalOf(AndroidCompositionLocals_androidKt.LocalSavedStateRegistryOwner.1.INSTANCE);
        AndroidCompositionLocals_androidKt.f = CompositionLocalKt.staticCompositionLocalOf(AndroidCompositionLocals_androidKt.LocalView.1.INSTANCE);
    }

    public static final void ProvideAndroidCompositionLocals(AndroidComposeView androidComposeView0, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(1396852028);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(androidComposeView0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 19) == 18 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
        }
        else {
            Context context0 = androidComposeView0.getContext();
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(new Configuration(context0.getResources().getConfiguration()), null, 2, null);
                s0.updateRememberedValue(object0);
            }
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new l(((D0)object0)) {
                    final D0 $configuration$delegate;

                    {
                        this.$configuration$delegate = d00;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Configuration)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Configuration configuration0) {
                        Configuration configuration1 = new Configuration(configuration0);
                        AndroidCompositionLocals_androidKt.access$ProvideAndroidCompositionLocals$lambda$2(this.$configuration$delegate, configuration1);
                    }
                };
                s0.updateRememberedValue(object1);
            }
            androidComposeView0.setConfigurationChangeObserver(((l)object1));
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = new l0(context0);
                s0.updateRememberedValue(object2);
            }
            w w0 = androidComposeView0.getViewTreeOwners();
            if(w0 == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object object3 = s0.rememberedValue();
            if(object3 == n0.getEmpty()) {
                object3 = DisposableSaveableStateRegistry_androidKt.DisposableSaveableStateRegistry(androidComposeView0, w0.getSavedStateRegistryOwner());
                s0.updateRememberedValue(object3);
            }
            L l0 = L.INSTANCE;
            boolean z = s0.changedInstance(((androidx.compose.ui.platform.D0)object3));
            Object object4 = s0.rememberedValue();
            if(z || object4 == n0.getEmpty()) {
                object4 = new l(((androidx.compose.ui.platform.D0)object3)) {
                    final androidx.compose.ui.platform.D0 $saveableStateRegistry;

                    {
                        this.$saveableStateRegistry = d00;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        return new androidx.compose.ui.platform.Y(this.$saveableStateRegistry);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                s0.updateRememberedValue(object4);
            }
            EffectsKt.DisposableEffect(l0, ((l)object4), s0, 6);
            Configuration configuration0 = (Configuration)((D0)object0).getValue();
            Object object5 = s0.rememberedValue();
            if(object5 == n0.getEmpty()) {
                object5 = new f();
                s0.updateRememberedValue(object5);
            }
            Object object6 = s0.rememberedValue();
            if(object6 == n0.getEmpty()) {
                object6 = new Configuration();
                if(configuration0 != null) {
                    ((Configuration)object6).setTo(configuration0);
                }
                s0.updateRememberedValue(object6);
            }
            Object object7 = s0.rememberedValue();
            if(object7 == n0.getEmpty()) {
                object7 = new androidx.compose.ui.platform.a0(((Configuration)object6), ((f)object5));
                s0.updateRememberedValue(object7);
            }
            boolean z1 = s0.changedInstance(context0);
            Object object8 = s0.rememberedValue();
            if(z1 || object8 == n0.getEmpty()) {
                object8 = new AndroidCompositionLocals_androidKt.obtainImageVectorCache.1.1(context0, ((androidx.compose.ui.platform.a0)object7));
                s0.updateRememberedValue(object8);
            }
            EffectsKt.DisposableEffect(((f)object5), ((l)object8), s0, 0);
            Object object9 = s0.rememberedValue();
            if(object9 == n0.getEmpty()) {
                object9 = new i();
                s0.updateRememberedValue(object9);
            }
            Object object10 = s0.rememberedValue();
            if(object10 == n0.getEmpty()) {
                object10 = new c0(((i)object9));
                s0.updateRememberedValue(object10);
            }
            boolean z2 = s0.changedInstance(context0);
            Object object11 = s0.rememberedValue();
            if(z2 || object11 == n0.getEmpty()) {
                object11 = new AndroidCompositionLocals_androidKt.obtainResourceIdCache.1.1(context0, ((c0)object10));
                s0.updateRememberedValue(object11);
            }
            EffectsKt.DisposableEffect(((i)object9), ((l)object11), s0, 0);
            boolean z3 = ((Boolean)s0.consume(CompositionLocalsKt.getLocalScrollCaptureInProgress())).booleanValue();
            boolean z4 = androidComposeView0.getScrollCaptureInProgress$ui_release();
            Configuration configuration1 = (Configuration)((D0)object0).getValue();
            CompositionLocalKt.CompositionLocalProvider(new a1[]{AndroidCompositionLocals_androidKt.a.provides(configuration1), AndroidCompositionLocals_androidKt.b.provides(context0), androidx.lifecycle.compose.p.getLocalLifecycleOwner().provides(w0.getLifecycleOwner()), AndroidCompositionLocals_androidKt.e.provides(w0.getSavedStateRegistryOwner()), h.getLocalSaveableStateRegistry().provides(((androidx.compose.ui.platform.D0)object3)), AndroidCompositionLocals_androidKt.f.provides(androidComposeView0), AndroidCompositionLocals_androidKt.c.provides(((f)object5)), AndroidCompositionLocals_androidKt.d.provides(((i)object9)), CompositionLocalsKt.getLocalProvidableScrollCaptureInProgress().provides(Boolean.valueOf(((boolean)(z3 | z4))))}, b.rememberComposableLambda(0x57B729FC, true, new p(androidComposeView0, ((l0)object2), p0) {
                final p $content;
                final AndroidComposeView $owner;
                final l0 $uriHandler;

                {
                    this.$owner = androidComposeView0;
                    this.$uriHandler = l00;
                    this.$content = p0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    CompositionLocalsKt.ProvideCommonCompositionLocals(this.$owner, this.$uriHandler, this.$content, o0, 0);
                }
            }, s0, 54), s0, a1.$stable | 0x30);
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(androidComposeView0, p0, v) {
                final int $$changed;
                final p $content;
                final AndroidComposeView $owner;

                {
                    this.$owner = androidComposeView0;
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
                    AndroidCompositionLocals_androidKt.ProvideAndroidCompositionLocals(this.$owner, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void access$ProvideAndroidCompositionLocals$lambda$2(D0 d00, Configuration configuration0) {
        d00.setValue(configuration0);
    }

    public static final Void access$noLocalProvidedFor(String s) {
        throw new IllegalStateException(("CompositionLocal " + s + " not present").toString());
    }

    public static final Z0 getLocalConfiguration() {
        return AndroidCompositionLocals_androidKt.a;
    }

    public static final Z0 getLocalContext() {
        return AndroidCompositionLocals_androidKt.b;
    }

    public static final Z0 getLocalImageVectorCache() {
        return AndroidCompositionLocals_androidKt.c;
    }

    public static final Z0 getLocalLifecycleOwner() {
        return androidx.lifecycle.compose.p.getLocalLifecycleOwner();
    }

    @kotlin.f
    public static void getLocalLifecycleOwner$annotations() {
    }

    public static final Z0 getLocalResourceIdCache() {
        return AndroidCompositionLocals_androidKt.d;
    }

    public static final Z0 getLocalSavedStateRegistryOwner() {
        return AndroidCompositionLocals_androidKt.e;
    }

    public static final Z0 getLocalView() {
        return AndroidCompositionLocals_androidKt.f;
    }
}

