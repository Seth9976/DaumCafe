package androidx.activity.compose;

import U7.l;
import androidx.activity.result.f;
import androidx.activity.result.m;
import androidx.activity.result.n;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import j.b;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class ActivityResultRegistryKt {
    public static final j rememberLauncherForActivityResult(b b0, l l0, o o0, int v) {
        s s0 = (s)o0;
        s0.startReplaceableGroup(0xAC0BEC09);
        a2 a20 = N1.rememberUpdatedState(b0, s0, v & 14);
        a2 a21 = N1.rememberUpdatedState(l0, s0, v >> 3 & 14);
        Object object0 = RememberSaveableKt.rememberSaveable(new Object[0], null, null, androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult.key.1.INSTANCE, s0, 0xC00, 6);
        n n0 = g.INSTANCE.getCurrent(s0, 6);
        if(n0 == null) {
            throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
        }
        m m0 = n0.getActivityResultRegistry();
        s0.startReplaceableGroup(0x9C4B9E1C);
        Object object1 = s0.rememberedValue();
        androidx.compose.runtime.n n1 = o.Companion;
        if(object1 == n1.getEmpty()) {
            object1 = new a();
            s0.updateRememberedValue(object1);
        }
        s0.endReplaceableGroup();
        s0.startReplaceableGroup(-1672765850);
        Object object2 = s0.rememberedValue();
        if(object2 == n1.getEmpty()) {
            object2 = new j(((a)object1), a20);
            s0.updateRememberedValue(object2);
        }
        s0.endReplaceableGroup();
        s0.startReplaceableGroup(0x9C4B9F72);
        boolean z = s0.changed(((a)object1));
        boolean z1 = s0.changed(m0);
        boolean z2 = s0.changed(((String)object0));
        boolean z3 = s0.changed(b0);
        boolean z4 = s0.changed(a21);
        Object object3 = s0.rememberedValue();
        if((z | z1 | z2 | z3 | z4) != 0 || object3 == n1.getEmpty()) {
            androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult.1.1 activityResultRegistryKt$rememberLauncherForActivityResult$1$10 = new l(((a)object1), m0, ((String)object0), b0, a21) {
                final m $activityResultRegistry;
                final b $contract;
                final a2 $currentOnResult;
                final String $key;
                final a $realLauncher;

                {
                    this.$realLauncher = a0;
                    this.$activityResultRegistry = m0;
                    this.$key = s;
                    this.$contract = b0;
                    this.$currentOnResult = a20;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    androidx.activity.compose.b b0 = new androidx.activity.compose.b(this.$currentOnResult);
                    f f0 = this.$activityResultRegistry.register(this.$key, this.$contract, b0);
                    this.$realLauncher.setLauncher(f0);
                    return new c(this.$realLauncher);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }

                private static final void invoke$lambda$0(a2 a20, Object object0) {
                    ((l)a20.getValue()).invoke(object0);
                }
            };
            s0.updateRememberedValue(activityResultRegistryKt$rememberLauncherForActivityResult$1$10);
            object3 = activityResultRegistryKt$rememberLauncherForActivityResult$1$10;
        }
        s0.endReplaceableGroup();
        EffectsKt.DisposableEffect(m0, ((String)object0), b0, ((l)object3), s0, v << 6 & 0x380);
        s0.endReplaceableGroup();
        return (j)object2;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "I", "O", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult.key.1 extends Lambda implements U7.a {
            public static final androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult.key.1 INSTANCE;

            static {
                androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult.key.1.INSTANCE = new androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult.key.1();
            }

            public androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult.key.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final String invoke() {
                return UUID.randomUUID().toString();
            }
        }

    }
}

