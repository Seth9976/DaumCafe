package androidx.compose.foundation.layout;

import U7.l;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class WindowInsetsPadding_androidKt {
    // 去混淆评级： 低(20)
    public static final w captionBarPadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("captionBarPadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getCaptionBar());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getCaptionBar());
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

    // 去混淆评级： 低(20)
    public static final w displayCutoutPadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("displayCutoutPadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getDisplayCutout());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getDisplayCutout());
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

    // 去混淆评级： 低(20)
    public static final w imePadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("imePadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getIme());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getIme());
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

    // 去混淆评级： 低(20)
    public static final w mandatorySystemGesturesPadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("mandatorySystemGesturesPadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getMandatorySystemGestures());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getMandatorySystemGestures());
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

    // 去混淆评级： 低(20)
    public static final w navigationBarsPadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("navigationBarsPadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getNavigationBars());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getNavigationBars());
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

    // 去混淆评级： 低(20)
    public static final w safeContentPadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("safeContentPadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getSafeContent());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getSafeContent());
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

    // 去混淆评级： 低(20)
    public static final w safeDrawingPadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("safeDrawingPadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getSafeDrawing());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getSafeDrawing());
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

    // 去混淆评级： 低(20)
    public static final w safeGesturesPadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("safeGesturesPadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getSafeGestures());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getSafeGestures());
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

    // 去混淆评级： 低(20)
    public static final w statusBarsPadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("statusBarsPadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getStatusBars());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getStatusBars());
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

    // 去混淆评级： 低(20)
    public static final w systemBarsPadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("systemBarsPadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getSystemBars());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getSystemBars());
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

    // 去混淆评级： 低(20)
    public static final w systemGesturesPadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("systemGesturesPadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getSystemGestures());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getSystemGestures());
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

    // 去混淆评级： 低(20)
    public static final w waterfallPadding(w w0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("waterfallPadding");
            }
        }, new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getWaterfall());
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceGroup();
                return (InsetsPaddingModifier)object0;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            {
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x15733969);
                s1 s10 = s1.Companion.current(((s)o0), 6);
                boolean z = ((s)o0).changed(s10);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new InsetsPaddingModifier(s10.getWaterfall());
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

