package androidx.compose.foundation;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.animation.j0;
import androidx.compose.foundation.interaction.n;
import androidx.compose.foundation.interaction.o;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.s;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.l1;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.w;
import java.util.Map;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlinx.coroutines.V;

public abstract class ClickableKt {
    public static final z CombinedClickableNode-nSzSaCc(a a0, String s, a a1, a a2, o o0, Y y0, boolean z, String s1, l l0) {
        return new CombinedClickableNodeImpl(a0, s, a1, a2, o0, y0, z, s1, l0, null);
    }

    public static final w clickable-O2vRcR0(w w0, o o0, U u0, boolean z, String s, l l0, a a0) {
        if(u0 instanceof Y) {
            return w0.then(new ClickableElement(o0, ((Y)u0), z, s, l0, a0, null));
        }
        if(u0 == null) {
            return w0.then(new ClickableElement(o0, null, z, s, l0, a0, null));
        }
        if(o0 != null) {
            return w0.then(IndicationKt.indication(w.Companion, o0, u0).then(new ClickableElement(o0, null, z, s, l0, a0, null)));
        }
        androidx.compose.foundation.ClickableKt.clickable-O2vRcR0..inlined.clickableWithIndicationIfNeeded.1 clickableKt$clickable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$10 = new q(u0, z, s, l0, a0) {
            final boolean $enabled$inlined;
            final U $indication;
            final a $onClick$inlined;
            final String $onClickLabel$inlined;
            final l $role$inlined;

            {
                this.$indication = u0;
                this.$enabled$inlined = z;
                this.$onClickLabel$inlined = s;
                this.$role$inlined = l0;
                this.$onClick$inlined = a0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                ((s)o0).startReplaceGroup(0xA50F4C47);
                Object object0 = ((s)o0).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = n.MutableInteractionSource();
                    ((s)o0).updateRememberedValue(object0);
                }
                w w1 = IndicationKt.indication(w.Companion, ((o)object0), this.$indication).then(new ClickableElement(((o)object0), null, this.$enabled$inlined, this.$onClickLabel$inlined, this.$role$inlined, this.$onClick$inlined, null));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        };
        return w0.then(androidx.compose.ui.n.composed$default(w.Companion, null, clickableKt$clickable-O2vRcR0$$inlined$clickableWithIndicationIfNeeded$10, 1, null));
    }

    public static w clickable-O2vRcR0$default(w w0, o o0, U u0, boolean z, String s, l l0, a a0, int v, Object object0) {
        if((v & 4) != 0) {
            z = true;
        }
        String s1 = (v & 8) == 0 ? s : null;
        return (v & 16) == 0 ? ClickableKt.clickable-O2vRcR0(w0, o0, u0, z, s1, l0, a0) : ClickableKt.clickable-O2vRcR0(w0, o0, u0, z, s1, null, a0);
    }

    // 去混淆评级： 低(20)
    public static final w clickable-XHw0xAI(w w0, boolean z, String s, l l0, a a0) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? androidx.compose.ui.n.composed(w0, new U7.l(z, s, l0, a0) {
            final boolean $enabled$inlined;
            final a $onClick$inlined;
            final String $onClickLabel$inlined;
            final l $role$inlined;

            {
                this.$enabled$inlined = z;
                this.$onClickLabel$inlined = s;
                this.$role$inlined = l0;
                this.$onClick$inlined = a0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("clickable");
                j0.k(this.$enabled$inlined, n00.getProperties(), "enabled", n00).set("onClickLabel", this.$onClickLabel$inlined);
                n00.getProperties().set("role", this.$role$inlined);
                n00.getProperties().set("onClick", this.$onClick$inlined);
            }
        }, new q(z, s, l0, a0) {
            final boolean $enabled;
            final a $onClick;
            final String $onClickLabel;
            final l $role;

            {
                this.$enabled = z;
                this.$onClickLabel = s;
                this.$role = l0;
                this.$onClick = a0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                o o1;
                ((s)o0).startReplaceGroup(0xD2EF1E09);
                Object object0 = ((s)o0).consume(IndicationKt.getLocalIndication());
                if(((U)object0) instanceof Y) {
                    ((s)o0).startReplaceGroup(0x24C8CFF8);
                    ((s)o0).endReplaceGroup();
                    o1 = null;
                }
                else {
                    ((s)o0).startReplaceGroup(0x24CA75BD);
                    Object object1 = ((s)o0).rememberedValue();
                    if(object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object1 = n.MutableInteractionSource();
                        ((s)o0).updateRememberedValue(object1);
                    }
                    o1 = (o)object1;
                    ((s)o0).endReplaceGroup();
                }
                w w1 = ClickableKt.clickable-O2vRcR0(w.Companion, o1, ((U)object0), this.$enabled, this.$onClickLabel, this.$role, this.$onClick);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        }) : androidx.compose.ui.n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(z, s, l0, a0) {
            final boolean $enabled;
            final a $onClick;
            final String $onClickLabel;
            final l $role;

            {
                this.$enabled = z;
                this.$onClickLabel = s;
                this.$role = l0;
                this.$onClick = a0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                o o1;
                ((s)o0).startReplaceGroup(0xD2EF1E09);
                Object object0 = ((s)o0).consume(IndicationKt.getLocalIndication());
                if(((U)object0) instanceof Y) {
                    ((s)o0).startReplaceGroup(0x24C8CFF8);
                    ((s)o0).endReplaceGroup();
                    o1 = null;
                }
                else {
                    ((s)o0).startReplaceGroup(0x24CA75BD);
                    Object object1 = ((s)o0).rememberedValue();
                    if(object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object1 = n.MutableInteractionSource();
                        ((s)o0).updateRememberedValue(object1);
                    }
                    o1 = (o)object1;
                    ((s)o0).endReplaceGroup();
                }
                w w1 = ClickableKt.clickable-O2vRcR0(w.Companion, o1, ((U)object0), this.$enabled, this.$onClickLabel, this.$role, this.$onClick);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        });
    }

    public static w clickable-XHw0xAI$default(w w0, boolean z, String s, l l0, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            s = null;
        }
        if((v & 4) != 0) {
            l0 = null;
        }
        return ClickableKt.clickable-XHw0xAI(w0, z, s, l0, a0);
    }

    public static final w clickableWithIndicationIfNeeded(w w0, o o0, U u0, p p0) {
        if(u0 instanceof Y) {
            return w0.then(((w)p0.invoke(o0, u0)));
        }
        if(u0 == null) {
            return w0.then(((w)p0.invoke(o0, null)));
        }
        if(o0 != null) {
            return w0.then(IndicationKt.indication(w.Companion, o0, u0).then(((w)p0.invoke(o0, null))));
        }
        androidx.compose.foundation.ClickableKt.clickableWithIndicationIfNeeded.1 clickableKt$clickableWithIndicationIfNeeded$10 = new q(u0, p0) {
            final p $createClickable;
            final U $indication;

            {
                this.$indication = u0;
                this.$createClickable = p0;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                ((s)o0).startReplaceGroup(0xA50F4C47);
                Object object0 = ((s)o0).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = n.MutableInteractionSource();
                    ((s)o0).updateRememberedValue(object0);
                }
                w w1 = IndicationKt.indication(w.Companion, ((o)object0), this.$indication).then(((w)this.$createClickable.invoke(((o)object0), null)));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        };
        return w0.then(androidx.compose.ui.n.composed$default(w.Companion, null, clickableKt$clickableWithIndicationIfNeeded$10, 1, null));
    }

    public static final w combinedClickable-XVZzFYc(w w0, o o0, U u0, boolean z, String s, l l0, String s1, a a0, a a1, a a2) {
        if(u0 instanceof Y) {
            return w0.then(new CombinedClickableElement(o0, ((Y)u0), z, s, l0, a2, s1, a0, a1, null));
        }
        if(u0 == null) {
            return w0.then(new CombinedClickableElement(o0, null, z, s, l0, a2, s1, a0, a1, null));
        }
        if(o0 != null) {
            return w0.then(IndicationKt.indication(w.Companion, o0, u0).then(new CombinedClickableElement(o0, null, z, s, l0, a2, s1, a0, a1, null)));
        }
        androidx.compose.foundation.ClickableKt.combinedClickable-XVZzFYc..inlined.clickableWithIndicationIfNeeded.1 clickableKt$combinedClickable-XVZzFYc$$inlined$clickableWithIndicationIfNeeded$10 = new q(u0, z, s, l0, a2, s1, a0, a1) {
            final boolean $enabled$inlined;
            final U $indication;
            final a $onClick$inlined;
            final String $onClickLabel$inlined;
            final a $onDoubleClick$inlined;
            final a $onLongClick$inlined;
            final String $onLongClickLabel$inlined;
            final l $role$inlined;

            {
                this.$indication = u0;
                this.$enabled$inlined = z;
                this.$onClickLabel$inlined = s;
                this.$role$inlined = l0;
                this.$onClick$inlined = a0;
                this.$onLongClickLabel$inlined = s1;
                this.$onLongClick$inlined = a1;
                this.$onDoubleClick$inlined = a2;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                ((s)o0).startReplaceGroup(0xA50F4C47);
                Object object0 = ((s)o0).rememberedValue();
                if(object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                    object0 = n.MutableInteractionSource();
                    ((s)o0).updateRememberedValue(object0);
                }
                w w1 = IndicationKt.indication(w.Companion, ((o)object0), this.$indication).then(new CombinedClickableElement(((o)object0), null, this.$enabled$inlined, this.$onClickLabel$inlined, this.$role$inlined, this.$onClick$inlined, this.$onLongClickLabel$inlined, this.$onLongClick$inlined, this.$onDoubleClick$inlined, null));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        };
        return w0.then(androidx.compose.ui.n.composed$default(w.Companion, null, clickableKt$combinedClickable-XVZzFYc$$inlined$clickableWithIndicationIfNeeded$10, 1, null));
    }

    public static w combinedClickable-XVZzFYc$default(w w0, o o0, U u0, boolean z, String s, l l0, String s1, a a0, a a1, a a2, int v, Object object0) {
        boolean z1 = (v & 4) == 0 ? z : true;
        String s2 = (v & 8) == 0 ? s : null;
        l l1 = (v & 16) == 0 ? l0 : null;
        String s3 = (v & 0x20) == 0 ? s1 : null;
        a a3 = (v & 0x40) == 0 ? a0 : null;
        return (v & 0x80) == 0 ? ClickableKt.combinedClickable-XVZzFYc(w0, o0, u0, z1, s2, l1, s3, a3, a1, a2) : ClickableKt.combinedClickable-XVZzFYc(w0, o0, u0, z1, s2, l1, s3, a3, null, a2);
    }

    // 去混淆评级： 低(20)
    public static final w combinedClickable-cJG_KMw(w w0, boolean z, String s, l l0, String s1, a a0, a a1, a a2) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? androidx.compose.ui.n.composed(w0, new U7.l(z, s, l0, a2, a1, a0, s1) {
            final boolean $enabled$inlined;
            final a $onClick$inlined;
            final String $onClickLabel$inlined;
            final a $onDoubleClick$inlined;
            final a $onLongClick$inlined;
            final String $onLongClickLabel$inlined;
            final l $role$inlined;

            {
                this.$enabled$inlined = z;
                this.$onClickLabel$inlined = s;
                this.$role$inlined = l0;
                this.$onClick$inlined = a0;
                this.$onDoubleClick$inlined = a1;
                this.$onLongClick$inlined = a2;
                this.$onLongClickLabel$inlined = s1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("combinedClickable");
                j0.k(this.$enabled$inlined, n00.getProperties(), "enabled", n00).set("onClickLabel", this.$onClickLabel$inlined);
                n00.getProperties().set("role", this.$role$inlined);
                n00.getProperties().set("onClick", this.$onClick$inlined);
                n00.getProperties().set("onDoubleClick", this.$onDoubleClick$inlined);
                n00.getProperties().set("onLongClick", this.$onLongClick$inlined);
                n00.getProperties().set("onLongClickLabel", this.$onLongClickLabel$inlined);
            }
        }, new q(z, s, l0, s1, a0, a1, a2) {
            final boolean $enabled;
            final a $onClick;
            final String $onClickLabel;
            final a $onDoubleClick;
            final a $onLongClick;
            final String $onLongClickLabel;
            final l $role;

            {
                this.$enabled = z;
                this.$onClickLabel = s;
                this.$role = l0;
                this.$onLongClickLabel = s1;
                this.$onLongClick = a0;
                this.$onDoubleClick = a1;
                this.$onClick = a2;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                o o1;
                ((s)o0).startReplaceGroup(0x755F393B);
                Object object0 = ((s)o0).consume(IndicationKt.getLocalIndication());
                if(((U)object0) instanceof Y) {
                    ((s)o0).startReplaceGroup(0x99103A7D);
                    ((s)o0).endReplaceGroup();
                    o1 = null;
                }
                else {
                    ((s)o0).startReplaceGroup(0x9911E042);
                    Object object1 = ((s)o0).rememberedValue();
                    if(object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object1 = n.MutableInteractionSource();
                        ((s)o0).updateRememberedValue(object1);
                    }
                    o1 = (o)object1;
                    ((s)o0).endReplaceGroup();
                }
                w w1 = ClickableKt.combinedClickable-XVZzFYc(w.Companion, o1, ((U)object0), this.$enabled, this.$onClickLabel, this.$role, this.$onLongClickLabel, this.$onLongClick, this.$onDoubleClick, this.$onClick);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        }) : androidx.compose.ui.n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q(z, s, l0, s1, a0, a1, a2) {
            final boolean $enabled;
            final a $onClick;
            final String $onClickLabel;
            final a $onDoubleClick;
            final a $onLongClick;
            final String $onLongClickLabel;
            final l $role;

            {
                this.$enabled = z;
                this.$onClickLabel = s;
                this.$role = l0;
                this.$onLongClickLabel = s1;
                this.$onLongClick = a0;
                this.$onDoubleClick = a1;
                this.$onClick = a2;
                super(3);
            }

            public final w invoke(w w0, androidx.compose.runtime.o o0, int v) {
                o o1;
                ((s)o0).startReplaceGroup(0x755F393B);
                Object object0 = ((s)o0).consume(IndicationKt.getLocalIndication());
                if(((U)object0) instanceof Y) {
                    ((s)o0).startReplaceGroup(0x99103A7D);
                    ((s)o0).endReplaceGroup();
                    o1 = null;
                }
                else {
                    ((s)o0).startReplaceGroup(0x9911E042);
                    Object object1 = ((s)o0).rememberedValue();
                    if(object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                        object1 = n.MutableInteractionSource();
                        ((s)o0).updateRememberedValue(object1);
                    }
                    o1 = (o)object1;
                    ((s)o0).endReplaceGroup();
                }
                w w1 = ClickableKt.combinedClickable-XVZzFYc(w.Companion, o1, ((U)object0), this.$enabled, this.$onClickLabel, this.$role, this.$onLongClickLabel, this.$onLongClick, this.$onDoubleClick, this.$onClick);
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((androidx.compose.runtime.o)object1), ((Number)object2).intValue());
            }
        });
    }

    public static w combinedClickable-cJG_KMw$default(w w0, boolean z, String s, l l0, String s1, a a0, a a1, a a2, int v, Object object0) {
        boolean z1 = (v & 1) == 0 ? z : true;
        String s2 = (v & 2) == 0 ? s : null;
        l l1 = (v & 4) == 0 ? l0 : null;
        String s3 = (v & 8) == 0 ? s1 : null;
        a a3 = (v & 16) == 0 ? a0 : null;
        return (v & 0x20) == 0 ? ClickableKt.combinedClickable-cJG_KMw(w0, z1, s2, l1, s3, a3, a1, a2) : ClickableKt.combinedClickable-cJG_KMw(w0, z1, s2, l1, s3, a3, null, a2);
    }

    public static final w genericClickableWithoutGesture-Kqv-Bsg(w w0, o o0, U u0, V v0, Map map0, a2 a20, boolean z, String s, l l0, String s1, a a0, a a1) {
        return w0.then(FocusableKt.focusableInNonTouchMode(T.hoverable(IndicationKt.indication(androidx.compose.ui.input.key.a.onKeyEvent(new ClickableSemanticsElement(z, l0, s1, a0, s, a1, null), new ClickableKt.genericClickableWithoutGesture.detectPressAndClickFromKey.1(z, map0, a20, v0, a1, o0)), o0, u0), o0, z), z, o0));
    }

    public static w genericClickableWithoutGesture-Kqv-Bsg$default(w w0, o o0, U u0, V v0, Map map0, a2 a20, boolean z, String s, l l0, String s1, a a0, a a1, int v1, Object object0) {
        boolean z1 = (v1 & 0x20) == 0 ? z : true;
        String s2 = (v1 & 0x40) == 0 ? s : null;
        l l1 = (v1 & 0x80) == 0 ? l0 : null;
        String s3 = (v1 & 0x100) == 0 ? s1 : null;
        return (v1 & 0x200) == 0 ? ClickableKt.genericClickableWithoutGesture-Kqv-Bsg(w0, o0, u0, v0, map0, a20, z1, s2, l1, s3, a0, a1) : ClickableKt.genericClickableWithoutGesture-Kqv-Bsg(w0, o0, u0, v0, map0, a20, z1, s2, l1, s3, null, a1);
    }

    public static final boolean hasScrollableContainer(k1 k10) {
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        androidx.compose.foundation.ClickableKt.hasScrollableContainer.1 clickableKt$hasScrollableContainer$10 = new U7.l(ref$BooleanRef0) {
            final Ref.BooleanRef $hasScrollable;

            {
                this.$hasScrollable = ref$BooleanRef0;
                super(1);
            }

            public final Boolean invoke(k1 k10) {
                boolean z;
                Ref.BooleanRef ref$BooleanRef0 = this.$hasScrollable;
                if(ref$BooleanRef0.element) {
                    z = true;
                }
                else {
                    A.checkNotNull(k10, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
                    z = ((androidx.compose.foundation.gestures.L)k10).getEnabled();
                }
                ref$BooleanRef0.element = z;
                return Boolean.valueOf(!this.$hasScrollable.element);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((k1)object0));
            }
        };
        l1.traverseAncestors(k10, androidx.compose.foundation.gestures.L.TraverseKey, clickableKt$hasScrollableContainer$10);
        return ref$BooleanRef0.element;
    }
}

