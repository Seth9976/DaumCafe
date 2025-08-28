package androidx.glance.appwidget;

import U7.p;
import a1.c;
import android.content.Context;
import android.os.Build.VERSION;
import android.util.DisplayMetrics;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.compose.ui.graphics.e0;
import androidx.core.widget.C;
import androidx.glance.B;
import androidx.glance.E;
import androidx.glance.Visibility;
import androidx.glance.a;
import androidx.glance.layout.o;
import androidx.glance.layout.r;
import androidx.glance.layout.s;
import androidx.glance.layout.w;
import androidx.glance.x;
import androidx.glance.y;
import e1.b;
import f1.d;
import f1.e;
import f1.f;
import f1.g;
import f1.h;
import f1.i;
import f1.j;
import f1.k;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;

public abstract class ApplyModifiersKt {
    public static final boolean a(i i0) {
        if(!(i0 instanceof d ? true : i0 instanceof g)) {
            if(!((A.areEqual(i0, e.INSTANCE) ? true : A.areEqual(i0, f.INSTANCE)) ? true : A.areEqual(i0, h.INSTANCE)) && i0 != null) {
                throw new NoWhenBranchMatchedException();
            }
            return false;
        }
        return true;
    }

    public static final void access$applyBackgroundModifier(Context context0, RemoteViews remoteViews0, androidx.glance.f f0, a0 a00) {
        int v = a00.getMainViewId();
        if(f0 instanceof androidx.glance.e) {
            B b0 = ((androidx.glance.e)f0).getImageProvider();
            if(b0 instanceof a) {
                C.setViewBackgroundResource(remoteViews0, v, ((a)b0).getResId());
            }
        }
        else if(f0 instanceof androidx.glance.d) {
            f1.a a0 = ((androidx.glance.d)f0).getColorProvider();
            if(a0 instanceof j) {
                C.setViewBackgroundColor(remoteViews0, v, e0.toArgb-8_81llA(((j)a0).getColor-0d7_KjU()));
                return;
            }
            if(a0 instanceof k) {
                C.setViewBackgroundColorResource(remoteViews0, v, ((k)a0).getResId());
                return;
            }
            if(a0 instanceof b) {
                if(Build.VERSION.SDK_INT >= 0x1F) {
                    C.setViewBackgroundColor(remoteViews0, v, e0.toArgb-8_81llA(((b)a0).getDay-0d7_KjU()), e0.toArgb-8_81llA(((b)a0).getNight-0d7_KjU()));
                    return;
                }
                C.setViewBackgroundColor(remoteViews0, v, e0.toArgb-8_81llA(a0.getColor-vNxB06k(context0)));
                return;
            }
            Log.w("GlanceAppWidget", "Unexpected background color modifier: " + a0);
        }
    }

    public static final void applyModifiers(J0 j00, RemoteViews remoteViews0, y y0, a0 a00) {
        boolean z3;
        boolean z2;
        int v1;
        i i0 = null;
        Context context0 = j00.getContext();
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        Ref.ObjectRef ref$ObjectRef1 = new Ref.ObjectRef();
        Ref.ObjectRef ref$ObjectRef2 = new Ref.ObjectRef();
        Ref.ObjectRef ref$ObjectRef3 = new Ref.ObjectRef();
        Ref.ObjectRef ref$ObjectRef4 = new Ref.ObjectRef();
        ref$ObjectRef4.element = Visibility.Visible;
        Ref.ObjectRef ref$ObjectRef5 = new Ref.ObjectRef();
        Ref.ObjectRef ref$ObjectRef6 = new Ref.ObjectRef();
        Ref.ObjectRef ref$ObjectRef7 = new Ref.ObjectRef();
        Ref.ObjectRef ref$ObjectRef8 = new Ref.ObjectRef();
        androidx.glance.appwidget.ApplyModifiersKt.applyModifiers.1 applyModifiersKt$applyModifiers$10 = new p(ref$ObjectRef5, ref$ObjectRef0, ref$ObjectRef1, context0, remoteViews0, a00, ref$ObjectRef2, ref$ObjectRef4, ref$ObjectRef3, j00, ref$ObjectRef7, ref$ObjectRef6, ref$ObjectRef8) {
            final Ref.ObjectRef $actionModifier;
            final Ref.ObjectRef $clipToOutline;
            final Context $context;
            final Ref.ObjectRef $cornerRadius;
            final Ref.ObjectRef $enabled;
            final Ref.ObjectRef $heightModifier;
            final Ref.ObjectRef $paddingModifiers;
            final RemoteViews $rv;
            final Ref.ObjectRef $semanticsModifier;
            final J0 $translationContext;
            final a0 $viewDef;
            final Ref.ObjectRef $visibility;
            final Ref.ObjectRef $widthModifier;

            {
                this.$actionModifier = ref$ObjectRef0;
                this.$widthModifier = ref$ObjectRef1;
                this.$heightModifier = ref$ObjectRef2;
                this.$context = context0;
                this.$rv = remoteViews0;
                this.$viewDef = a00;
                this.$paddingModifiers = ref$ObjectRef3;
                this.$visibility = ref$ObjectRef4;
                this.$cornerRadius = ref$ObjectRef5;
                this.$translationContext = j00;
                this.$clipToOutline = ref$ObjectRef6;
                this.$enabled = ref$ObjectRef7;
                this.$semanticsModifier = ref$ObjectRef8;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((L)object0), ((x)object1));
                return L.INSTANCE;
            }

            public final void invoke(L l0, x x0) {
                s s1;
                if(x0 instanceof c) {
                    if(this.$actionModifier.element != null) {
                        Log.w("GlanceAppWidget", "More than one clickable defined on the same GlanceModifier, only the last one will be used.");
                    }
                    this.$actionModifier.element = x0;
                    return;
                }
                if(x0 instanceof w) {
                    this.$widthModifier.element = x0;
                    return;
                }
                if(x0 instanceof o) {
                    this.$heightModifier.element = x0;
                    return;
                }
                if(x0 instanceof androidx.glance.f) {
                    ApplyModifiersKt.access$applyBackgroundModifier(this.$context, this.$rv, ((androidx.glance.f)x0), this.$viewDef);
                    return;
                }
                if(x0 instanceof s) {
                    Ref.ObjectRef ref$ObjectRef0 = this.$paddingModifiers;
                    s s0 = (s)ref$ObjectRef0.element;
                    if(s0 == null) {
                        s1 = (s)x0;
                    }
                    else {
                        s1 = s0.plus(((s)x0));
                        if(s1 == null) {
                            s1 = (s)x0;
                        }
                    }
                    ref$ObjectRef0.element = s1;
                    return;
                }
                if(x0 instanceof E) {
                    this.$visibility.element = ((E)x0).getVisibility();
                    return;
                }
                if(x0 instanceof androidx.glance.appwidget.C) {
                    this.$cornerRadius.element = ((androidx.glance.appwidget.C)x0).getRadius();
                    return;
                }
                if(!(x0 instanceof androidx.glance.appwidget.d)) {
                    if(x0 instanceof x0) {
                        if(!this.$translationContext.getCanUseSelectableGroup()) {
                            throw new IllegalStateException("GlanceModifier.selectableGroup() can only be used on Row or Column composables.");
                        }
                    }
                    else if(!(x0 instanceof androidx.glance.appwidget.a)) {
                        if(x0 instanceof androidx.glance.appwidget.s) {
                            this.$clipToOutline.element = x0;
                            return;
                        }
                        if(x0 instanceof androidx.glance.appwidget.L) {
                            this.$enabled.element = x0;
                            return;
                        }
                        if(x0 instanceof androidx.glance.semantics.a) {
                            this.$semanticsModifier.element = x0;
                            return;
                        }
                        Log.w("GlanceAppWidget", "Unknown modifier \'" + x0 + "\', nothing done.");
                    }
                }
            }
        };
        y0.foldIn(L.INSTANCE, applyModifiersKt$applyModifiers$10);
        w w0 = (w)ref$ObjectRef0.element;
        o o0 = (o)ref$ObjectRef1.element;
        Context context1 = j00.getContext();
        int v = 0;
        if(LayoutSelectionKt.isSimple(a00)) {
            if(w0 != null) {
                ApplyModifiersKt.applySimpleWidthModifier(context1, remoteViews0, w0, a00.getMainViewId());
            }
            if(o0 == null) {
                goto label_69;
            }
            ApplyModifiersKt.applySimpleHeightModifier(context1, remoteViews0, o0, a00.getMainViewId());
        }
        else if(Build.VERSION.SDK_INT < 0x1F) {
            i i1 = w0 == null ? null : w0.getWidth();
            if(o0 != null) {
                i0 = o0.getHeight();
            }
            if(ApplyModifiersKt.a(i1) || ApplyModifiersKt.a(i0)) {
                boolean z = i1 instanceof f || i1 instanceof e;
                boolean z1 = i0 instanceof f || i0 instanceof e;
                if(z && z1) {
                    v1 = i0.size_match_match;
                }
                else if(z) {
                    v1 = i0.size_match_wrap;
                }
                else {
                    v1 = z1 ? i0.size_wrap_match : i0.size_wrap_wrap;
                }
                int v2 = M0.inflateViewStub$default(remoteViews0, j00, h0.sizeViewStub, v1, null, 8, null);
                if(i1 instanceof d) {
                    C.setTextViewWidth(remoteViews0, v2, M0.toPixels-D5KLDUw(((d)i1).getDp-D9Ej5fM(), context1));
                }
                else if(i1 instanceof g) {
                    C.setTextViewWidth(remoteViews0, v2, context1.getResources().getDimensionPixelSize(((g)i1).getRes()));
                }
                else {
                    if(((A.areEqual(i1, e.INSTANCE) ? true : A.areEqual(i1, f.INSTANCE)) ? true : A.areEqual(i1, h.INSTANCE))) {
                        z2 = true;
                    }
                    else if(i1 != null) {
                        z2 = false;
                    }
                    else {
                        z2 = true;
                    }
                    if(!z2) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                if(i0 instanceof d) {
                    C.setTextViewHeight(remoteViews0, v2, M0.toPixels-D5KLDUw(((d)i0).getDp-D9Ej5fM(), context1));
                }
                else if(i0 instanceof g) {
                    C.setTextViewHeight(remoteViews0, v2, context1.getResources().getDimensionPixelSize(((g)i0).getRes()));
                }
                else {
                    if(((A.areEqual(i0, e.INSTANCE) ? true : A.areEqual(i0, f.INSTANCE)) ? true : A.areEqual(i0, h.INSTANCE))) {
                        z3 = true;
                    }
                    else if(i0 != null) {
                        z3 = false;
                    }
                    else {
                        z3 = true;
                    }
                    if(!z3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
        else {
            throw new IllegalStateException("There is currently no valid use case where a complex view is used on Android S");
        }
    label_69:
        c c0 = (c)ref$ObjectRef5.element;
        if(c0 != null) {
            androidx.glance.appwidget.action.f.applyAction(j00, remoteViews0, c0.getAction(), a00.getMainViewId());
        }
        i i2 = (i)ref$ObjectRef3.element;
        if(i2 != null) {
            int v3 = a00.getMainViewId();
            if(Build.VERSION.SDK_INT >= 0x1F) {
                m.INSTANCE.applyRoundedCorners(remoteViews0, v3, i2);
            }
            else {
                Log.w("GlanceAppWidget", "Cannot set the rounded corner of views before Api 31.");
            }
        }
        s s0 = (s)ref$ObjectRef2.element;
        if(s0 != null) {
            r r0 = s0.toDp(context0.getResources()).toAbsolute(j00.isRtl());
            DisplayMetrics displayMetrics0 = context0.getResources().getDisplayMetrics();
            remoteViews0.setViewPadding(a00.getMainViewId(), M0.toPixels-D5KLDUw(r0.getLeft-D9Ej5fM(), displayMetrics0), M0.toPixels-D5KLDUw(r0.getTop-D9Ej5fM(), displayMetrics0), M0.toPixels-D5KLDUw(r0.getRight-D9Ej5fM(), displayMetrics0), M0.toPixels-D5KLDUw(r0.getBottom-D9Ej5fM(), displayMetrics0));
        }
        androidx.glance.appwidget.s s1 = (androidx.glance.appwidget.s)ref$ObjectRef7.element;
        if(s1 != null && Build.VERSION.SDK_INT >= 0x1F) {
            remoteViews0.setBoolean(a00.getMainViewId(), "setClipToOutline", s1.getClip());
        }
        androidx.glance.appwidget.L l0 = (androidx.glance.appwidget.L)ref$ObjectRef6.element;
        if(l0 != null) {
            remoteViews0.setBoolean(a00.getMainViewId(), "setEnabled", l0.getEnabled());
        }
        androidx.glance.semantics.a a0 = (androidx.glance.semantics.a)ref$ObjectRef8.element;
        if(a0 != null) {
            List list0 = (List)a0.getConfiguration().getOrNull(androidx.glance.semantics.c.INSTANCE.getContentDescription());
            if(list0 != null) {
                remoteViews0.setContentDescription(a00.getMainViewId(), s0.joinToString$default(list0, null, null, null, 0, null, null, 0x3F, null));
            }
        }
        int v4 = a00.getMainViewId();
        switch(n.$EnumSwitchMapping$0[((Visibility)ref$ObjectRef4.element).ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                v = 4;
                break;
            }
            case 3: {
                v = 8;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        remoteViews0.setViewVisibility(v4, v);
    }

    public static final void applySimpleHeightModifier(Context context0, RemoteViews remoteViews0, o o0, int v) {
        i i0 = o0.getHeight();
        int v1 = Build.VERSION.SDK_INT;
        if(v1 < 0x1F) {
            if(!kotlin.collections.h0.listOf(new i[]{h.INSTANCE, f.INSTANCE, e.INSTANCE}).contains(LayoutSelectionKt.resolveDimension(i0, context0))) {
                throw new IllegalArgumentException("Using a height of " + i0 + " requires a complex layout before API 31");
            }
            return;
        }
        if(v1 < 33 && kotlin.collections.h0.listOf(new i[]{h.INSTANCE, e.INSTANCE}).contains(i0)) {
            return;
        }
        m.INSTANCE.setViewHeight(remoteViews0, v, i0);
    }

    public static final void applySimpleWidthModifier(Context context0, RemoteViews remoteViews0, w w0, int v) {
        i i0 = w0.getWidth();
        int v1 = Build.VERSION.SDK_INT;
        if(v1 < 0x1F) {
            if(!kotlin.collections.h0.listOf(new i[]{h.INSTANCE, f.INSTANCE, e.INSTANCE}).contains(LayoutSelectionKt.resolveDimension(i0, context0))) {
                throw new IllegalArgumentException("Using a width of " + i0 + " requires a complex layout before API 31");
            }
            return;
        }
        if(v1 < 33 && kotlin.collections.h0.listOf(new i[]{h.INSTANCE, e.INSTANCE}).contains(i0)) {
            return;
        }
        m.INSTANCE.setViewWidth(remoteViews0, v, i0);
    }
}

