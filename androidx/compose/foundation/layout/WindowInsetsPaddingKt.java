package androidx.compose.foundation.layout;

import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.modifier.e;
import androidx.compose.ui.modifier.l;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class WindowInsetsPaddingKt {
    public static final l a;

    static {
        WindowInsetsPaddingKt.a = e.modifierLocalOf(WindowInsetsPaddingKt.ModifierLocalConsumedWindowInsets.1.INSTANCE);
    }

    // 去混淆评级： 低(20)
    public static final w consumeWindowInsets(w w0, O0 o00) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new U7.l(o00) {
            final O0 $paddingValues$inlined;

            {
                this.$paddingValues$inlined = o00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("consumeWindowInsets");
                n00.getProperties().set("paddingValues", this.$paddingValues$inlined);
            }
        }, new q(o00) {
            final O0 $paddingValues;

            {
                this.$paddingValues = o00;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x6D618AE);
                boolean z = ((s)o0).changed(this.$paddingValues);
                O0 o00 = this.$paddingValues;
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new P0(o00);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (P0)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(o00) {
            final O0 $paddingValues;

            {
                this.$paddingValues = o00;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x6D618AE);
                boolean z = ((s)o0).changed(this.$paddingValues);
                O0 o00 = this.$paddingValues;
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new P0(o00);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (P0)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        });
    }

    // 去混淆评级： 低(20)
    public static final w consumeWindowInsets(w w0, p1 p10) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new U7.l(p10) {
            final p1 $insets$inlined;

            {
                this.$insets$inlined = p10;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("consumeWindowInsets");
                n00.getProperties().set("insets", this.$insets$inlined);
            }
        }, new q(p10) {
            final p1 $insets;

            {
                this.$insets = p10;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x2F06228F);
                boolean z = ((s)o0).changed(this.$insets);
                p1 p10 = this.$insets;
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new l1(p10);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (l1)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(p10) {
            final p1 $insets;

            {
                this.$insets = p10;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x2F06228F);
                boolean z = ((s)o0).changed(this.$insets);
                p1 p10 = this.$insets;
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new l1(p10);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (l1)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        });
    }

    public static final l getModifierLocalConsumedWindowInsets() {
        return WindowInsetsPaddingKt.a;
    }

    // 去混淆评级： 低(20)
    public static final w onConsumedWindowInsetsChanged(w w0, U7.l l0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new U7.l(l0) {
            final U7.l $block$inlined;

            {
                this.$block$inlined = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("onConsumedWindowInsetsChanged");
                n00.getProperties().set("block", this.$block$inlined);
            }
        }, new q(l0) {
            final U7.l $block;

            {
                this.$block = l0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0xA02567B9);
                boolean z = ((s)o0).changed(this.$block);
                U7.l l0 = this.$block;
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new I(l0);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (I)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(l0) {
            final U7.l $block;

            {
                this.$block = l0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0xA02567B9);
                boolean z = ((s)o0).changed(this.$block);
                U7.l l0 = this.$block;
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new I(l0);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (I)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        });
    }

    // 去混淆评级： 低(20)
    public static final w windowInsetsPadding(w w0, p1 p10) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new U7.l(p10) {
            final p1 $insets$inlined;

            {
                this.$insets$inlined = p10;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("windowInsetsPadding");
                n00.getProperties().set("insets", this.$insets$inlined);
            }
        }, new q(p10) {
            final p1 $insets;

            {
                this.$insets = p10;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0xAB9E59A6);
                boolean z = ((s)o0).changed(this.$insets);
                p1 p10 = this.$insets;
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(p10);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(p10) {
            final p1 $insets;

            {
                this.$insets = p10;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0xAB9E59A6);
                boolean z = ((s)o0).changed(this.$insets);
                p1 p10 = this.$insets;
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(p10);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        });
    }
}

