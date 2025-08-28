package androidx.glance.appwidget;

import U7.l;
import a1.c;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.glance.B;
import androidx.glance.ButtonKt;
import androidx.glance.ImageKt;
import androidx.glance.d;
import androidx.glance.e;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.f;
import androidx.glance.layout.j;
import androidx.glance.layout.k;
import androidx.glance.layout.v;
import androidx.glance.n;
import androidx.glance.o;
import androidx.glance.q;
import androidx.glance.r;
import androidx.glance.s;
import androidx.glance.u;
import androidx.glance.w;
import androidx.glance.y;
import f1.a;
import f1.h;
import f1.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.t;

public abstract class NormalizeCompositionTreeKt {
    // 去混淆评级： 低(40)
    public static final boolean a(n n0) {
        return n0 instanceof K || n0 instanceof I || n0 instanceof E || n0 instanceof o && Build.VERSION.SDK_INT >= 0x1F;
    }

    public static final boolean access$hasBuiltinRipple(n n0) {
        return NormalizeCompositionTreeKt.a(n0);
    }

    public static final void access$normalizeLazyListItem(r r0) {
        k k0 = new k();
        n0.addAll(k0.getChildren(), r0.getChildren());
        k0.setContentAlignment(r0.getAlignment());
        k0.setModifier(r0.getModifier());
        r0.getChildren().clear();
        r0.getChildren().add(k0);
        r0.setAlignment(f.Companion.getCenterStart());
    }

    public static final n access$transformBackgroundImageAndActionRipple(n n0) {
        q q1;
        B b0;
        q q0;
        if(!(n0 instanceof r) && !(n0 instanceof J)) {
            boolean z = n0 instanceof o;
            if(z && Build.VERSION.SDK_INT > 30) {
                y y0 = n0.getModifier();
                Pair pair0 = y0.any(NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.1.INSTANCE) ? ((Pair)y0.foldIn(t.to(null, y.Companion), NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.2.INSTANCE)) : t.to(null, y0);
                y y1 = (y)pair0.component2();
                if(((e)pair0.component1()) != null) {
                    Log.w("GlanceAppWidget", "Glance Buttons should not have a background image modifier. Consider an image with a clickable modifier.");
                    n0.setModifier(y1);
                }
                y y2 = n0.getModifier();
                Pair pair1 = y2.any(NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.3.INSTANCE) ? ((Pair)y2.foldIn(t.to(null, y.Companion), NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.4.INSTANCE)) : t.to(null, y2);
                y y3 = (y)pair1.component2();
                if(((e)pair1.component1()) != null) {
                    Log.w("GlanceAppWidget", "Glance Buttons should not have a background color modifier. Consider a tinted image with a clickable modifier");
                    n0.setModifier(y3);
                }
            }
            if(n0.getModifier().any(new NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple.shouldWrapTargetInABox.1(z, n0))) {
                ArrayList arrayList0 = new ArrayList();
                ArrayList arrayList1 = new ArrayList();
                y y4 = n0.getModifier();
                Pair pair2 = y4.any(NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.5.INSTANCE) ? ((Pair)y4.foldIn(t.to(null, y.Companion), NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.6.INSTANCE)) : t.to(null, y4);
                androidx.glance.f f0 = (androidx.glance.f)pair2.component1();
                y y5 = (y)pair2.component2();
                if(f0 == null) {
                    q0 = null;
                }
                else if(z) {
                    q0 = new q();
                    q0.setModifier(v.fillMaxSize(y.Companion));
                    q0.setProvider(ImageKt.ImageProvider(g0.glance_button_outline));
                    d d0 = f0 instanceof d ? ((d)f0) : null;
                    if(d0 != null) {
                        a a0 = d0.getColorProvider();
                        if(a0 != null) {
                            q0.setColorFilterParams(new G0(a0));
                        }
                    }
                    q0.setContentScale-HwT0Evw(j.Companion.getFillBounds-Ae3V0ko());
                }
                else if(f0 instanceof e) {
                    q0 = new q();
                    q0.setModifier(v.fillMaxSize(y.Companion));
                    q0.setProvider(((e)f0).getImageProvider());
                    q0.setContentScale-HwT0Evw(((e)f0).getContentScale-Ae3V0ko());
                    androidx.glance.k k0 = ((e)f0).getColorFilter();
                    q0.setColorFilterParams((k0 == null ? null : k0.getColorFilterParams()));
                }
                else {
                    if(f0 instanceof d) {
                        arrayList1.add(f0);
                    }
                    q0 = null;
                }
                if(((Number)y5.foldIn(0, NormalizeCompositionTreeKt.warnIfMultipleClickableActions.actionCount.1.INSTANCE)).intValue() > 1) {
                    Log.w("GlanceAppWidget", "More than one clickable defined on the same GlanceModifier, only the last one will be used.");
                }
                Pair pair3 = y5.any(NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.7.INSTANCE) ? ((Pair)y5.foldIn(t.to(null, y.Companion), NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.extractModifier.8.INSTANCE)) : t.to(null, y5);
                c c0 = (c)pair3.component1();
                y y6 = (y)pair3.component2();
                arrayList0.add(c0);
                if(c0 == null || NormalizeCompositionTreeKt.a(n0)) {
                    q1 = null;
                }
                else {
                    int v = c0.getRippleOverride();
                    if(v == 0) {
                        b0 = z ? ImageKt.ImageProvider(g0.glance_button_ripple) : ImageKt.ImageProvider(g0.glance_ripple);
                    }
                    else {
                        b0 = ImageKt.ImageProvider(v);
                    }
                    q1 = new q();
                    q1.setModifier(v.fillMaxSize(y.Companion));
                    q1.setProvider(b0);
                }
                M m0 = y6.any(NormalizeCompositionTreeKt.extractSizeAndCornerRadiusModifiers.1.INSTANCE) ? ((M)y6.foldIn(new M(null, null, 3, null), NormalizeCompositionTreeKt.extractSizeAndCornerRadiusModifiers.2.INSTANCE)) : new M(null, y6, 1, null);
                arrayList0.add(m0.component1());
                arrayList1.add(v.fillMaxSize(m0.component2()));
                if(n0 instanceof o) {
                    w w0 = y.Companion;
                    arrayList0.add(g.enabled(w0, ((o)n0).getEnabled()));
                    n0 = ButtonKt.toEmittableText(((o)n0));
                    if(n0.getModifier().foldIn(null, NormalizeCompositionTreeKt.transformBackgroundImageAndActionRipple..inlined.findModifier.1.INSTANCE) == null) {
                        arrayList1.add(PaddingKt.padding-VpY3zN4(w0, 16.0f, 8.0f));
                    }
                }
                k k1 = new k();
                y y7 = y.Companion;
                for(Object object0: arrayList0) {
                    y y8 = (y)object0;
                    if(y8 != null) {
                        y y9 = y7.then(y8);
                        if(y9 != null) {
                            y7 = y9;
                        }
                    }
                }
                k1.setModifier(y7);
                y y10 = y.Companion;
                for(Object object1: arrayList1) {
                    y y11 = (y)object1;
                    if(y11 != null) {
                        y y12 = y10.then(y11);
                        if(y12 != null) {
                            y10 = y12;
                        }
                    }
                }
                n0.setModifier(y10);
                if(z) {
                    k1.setContentAlignment(f.Companion.getCenter());
                }
                u.addChildIfNotNull(k1, q0);
                u.addChild(k1, n0);
                u.addChildIfNotNull(k1, q1);
                return k1;
            }
        }
        return n0;
    }

    public static final void b(s s0) {
        i i1;
        i i0;
        for(Object object0: s0.getChildren()) {
            n n0 = (n)object0;
            if(n0 instanceof s) {
                NormalizeCompositionTreeKt.b(((s)n0));
            }
        }
        androidx.glance.layout.o o0 = (androidx.glance.layout.o)s0.getModifier().foldIn(null, NormalizeCompositionTreeKt.normalizeSizes..inlined.findModifier.1.INSTANCE);
        if(o0 == null) {
            i0 = h.INSTANCE;
        }
        else {
            i0 = o0.getHeight();
            if(i0 == null) {
                i0 = h.INSTANCE;
            }
        }
        if(i0 instanceof h) {
            Iterable iterable0 = s0.getChildren();
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                for(Object object1: iterable0) {
                    androidx.glance.layout.o o1 = (androidx.glance.layout.o)((n)object1).getModifier().foldIn(null, NormalizeCompositionTreeKt.normalizeSizes.lambda.2..inlined.findModifier.1.INSTANCE);
                    if((o1 == null ? null : o1.getHeight()) instanceof f1.f) {
                        s0.setModifier(v.fillMaxHeight(s0.getModifier()));
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        androidx.glance.layout.w w0 = (androidx.glance.layout.w)s0.getModifier().foldIn(null, NormalizeCompositionTreeKt.normalizeSizes..inlined.findModifier.2.INSTANCE);
        if(w0 == null) {
            i1 = h.INSTANCE;
        }
        else {
            i1 = w0.getWidth();
            if(i1 == null) {
                i1 = h.INSTANCE;
            }
        }
        if(i1 instanceof h) {
            Iterable iterable1 = s0.getChildren();
            if(!(iterable1 instanceof Collection) || !((Collection)iterable1).isEmpty()) {
                for(Object object2: iterable1) {
                    androidx.glance.layout.w w1 = (androidx.glance.layout.w)((n)object2).getModifier().foldIn(null, NormalizeCompositionTreeKt.normalizeSizes.lambda.3..inlined.findModifier.1.INSTANCE);
                    if((w1 == null ? null : w1.getWidth()) instanceof f1.f) {
                        s0.setModifier(v.fillMaxWidth(s0.getModifier()));
                        return;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
    }

    public static final void c(s s0, l l0) {
        int v = 0;
        for(Object object0: s0.getChildren()) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            n n0 = (n)l0.invoke(((n)object0));
            s0.getChildren().set(v, n0);
            if(n0 instanceof s) {
                NormalizeCompositionTreeKt.c(((s)n0), l0);
            }
            ++v;
        }
    }

    public static final void normalizeCompositionTree(s0 s00) {
        if(s00.getChildren().isEmpty()) {
        label_20:
            if(s00.getChildren().size() != 1) {
                k k1 = new k();
                n0.addAll(k1.getChildren(), s00.getChildren());
                s00.getChildren().clear();
                s00.getChildren().add(k1);
            }
        }
        else {
            Iterable iterable0 = s00.getChildren();
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                for(Object object0: iterable0) {
                    if(((n)object0) instanceof J) {
                        continue;
                    }
                    goto label_20;
                }
            }
            for(Object object1: s00.getChildren()) {
                A.checkNotNull(((n)object1), "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
                J j0 = (J)(((n)object1));
                if(j0.getChildren().size() != 1) {
                    k k0 = new k();
                    n0.addAll(k0.getChildren(), j0.getChildren());
                    j0.getChildren().clear();
                    j0.getChildren().add(k0);
                }
            }
        }
        NormalizeCompositionTreeKt.b(s00);
        NormalizeCompositionTreeKt.c(s00, androidx.glance.appwidget.NormalizeCompositionTreeKt.normalizeCompositionTree.1.INSTANCE);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/glance/n;", "view", "invoke", "(Landroidx/glance/n;)Landroidx/glance/n;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.appwidget.NormalizeCompositionTreeKt.normalizeCompositionTree.1 extends Lambda implements l {
            public static final androidx.glance.appwidget.NormalizeCompositionTreeKt.normalizeCompositionTree.1 INSTANCE;

            static {
                androidx.glance.appwidget.NormalizeCompositionTreeKt.normalizeCompositionTree.1.INSTANCE = new androidx.glance.appwidget.NormalizeCompositionTreeKt.normalizeCompositionTree.1();
            }

            public androidx.glance.appwidget.NormalizeCompositionTreeKt.normalizeCompositionTree.1() {
                super(1);
            }

            public final n invoke(n n0) {
                if(n0 instanceof r) {
                    NormalizeCompositionTreeKt.access$normalizeLazyListItem(((r)n0));
                }
                return NormalizeCompositionTreeKt.access$transformBackgroundImageAndActionRipple(n0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((n)object0));
            }
        }

    }

    public static final Map updateLambdaActionKeys(s s0) {
        Pair pair1;
        Map map0 = new LinkedHashMap();
        int v = 0;
        for(Object object0: s0.getChildren()) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            y y0 = ((n)object0).getModifier();
            Pair pair0 = y0.any(NormalizeCompositionTreeKt.extractLambdaAction..inlined.extractModifier.1.INSTANCE) ? ((Pair)y0.foldIn(t.to(null, y.Companion), NormalizeCompositionTreeKt.extractLambdaAction..inlined.extractModifier.2.INSTANCE)) : t.to(null, y0);
            c c0 = (c)pair0.component1();
            y y1 = (y)pair0.component2();
            a1.a a0 = c0 == null ? null : c0.getAction();
            if(a0 instanceof a1.h) {
                pair1 = t.to(a0, y1);
            }
            else {
                pair1 = !(a0 instanceof androidx.glance.appwidget.action.g) || !(((androidx.glance.appwidget.action.g)a0).getInnerAction() instanceof a1.h) ? t.to(null, y1) : t.to(((androidx.glance.appwidget.action.g)a0).getInnerAction(), y1);
            }
            a1.h h0 = (a1.h)pair1.component1();
            y y2 = (y)pair1.component2();
            if(h0 != null && !(((n)object0) instanceof J) && !(((n)object0) instanceof r)) {
                String s1 = h0.getKey() + '+' + v;
                a1.h h1 = new a1.h(s1, h0.getBlock());
                Object object1 = map0.get(s1);
                if(object1 == null) {
                    object1 = new ArrayList();
                    map0.put(s1, object1);
                }
                ((List)object1).add(h1);
                ((n)object0).setModifier(y2.then(new c(h1, 0, 2, null)));
            }
            if(((n)object0) instanceof s) {
                for(Object object2: NormalizeCompositionTreeKt.updateLambdaActionKeys(((s)(((n)object0)))).entrySet()) {
                    String s2 = (String)((Map.Entry)object2).getKey();
                    List list0 = (List)((Map.Entry)object2).getValue();
                    Object object3 = map0.get(s2);
                    if(object3 == null) {
                        object3 = new ArrayList();
                        map0.put(s2, object3);
                    }
                    ((List)object3).addAll(list0);
                }
            }
            ++v;
        }
        return map0;
    }
}

