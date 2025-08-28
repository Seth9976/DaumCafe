package androidx.glance.appwidget;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build.VERSION;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.widget.C;
import androidx.glance.appwidget.translators.ImageTranslatorKt;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.b;
import androidx.glance.layout.c;
import androidx.glance.layout.d;
import androidx.glance.layout.e;
import androidx.glance.layout.f;
import androidx.glance.layout.k;
import androidx.glance.layout.l;
import androidx.glance.layout.m;
import androidx.glance.n;
import androidx.glance.o;
import androidx.glance.y;
import c1.h;
import c1.i;
import g0.j;
import g0.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.t;

public abstract class v0 {
    public static Boolean a;

    public static final void a(List list0) {
        int v;
        if(!(list0 instanceof Collection) || !list0.isEmpty()) {
            v = 0;
            for(Object object0: list0) {
                if(((n)object0) instanceof I && ((I)(((n)object0))).getChecked()) {
                    ++v;
                    if(v < 0) {
                        h0.throwCountOverflow();
                    }
                }
            }
        }
        else {
            v = 0;
        }
        if(v > 1) {
            throw new IllegalStateException("When using GlanceModifier.selectableGroup(), no more than one RadioButton may be checked at a time.");
        }
    }

    public static final void addChildView(RemoteViews remoteViews0, int v, RemoteViews remoteViews1, int v1) {
        if(Build.VERSION.SDK_INT >= 0x1F) {
            u0.INSTANCE.addChildView(remoteViews0, v, remoteViews1, v1);
            return;
        }
        remoteViews0.addView(v, remoteViews1);
    }

    public static final Boolean getForceRtl() {
        return v0.a;
    }

    public static void getForceRtl$annotations() {
    }

    public static final RemoteViews remoteViews(J0 j00, int v) {
        return new RemoteViews(j00.getContext().getPackageName(), v);
    }

    public static final void setChildren(RemoteViews remoteViews0, J0 j00, a0 a00, List list0) {
        int v = 0;
        for(Object object0: s0.take(list0, 10)) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            v0.translateChild(remoteViews0, j00.forChild(a00, v), ((n)object0));
            ++v;
        }
    }

    public static final void setForceRtl(Boolean boolean0) {
        v0.a = boolean0;
    }

    public static final int toGravity(f f0) {
        int v = v0.toGravity-uMT2-20(f0.getHorizontal-PGIyAqw());
        return v0.toGravity-Je2gTW8(f0.getVertical-mnfRV0w()) | v;
    }

    public static final int toGravity-Je2gTW8(int v) {
        d d0 = e.Companion;
        if(!e.equals-impl0(v, d0.getTop-mnfRV0w())) {
            if(e.equals-impl0(v, d0.getBottom-mnfRV0w())) {
                return 80;
            }
            if(e.equals-impl0(v, d0.getCenterVertically-mnfRV0w())) {
                return 16;
            }
            Log.w("GlanceAppWidget", "Unknown vertical alignment: " + e.toString-impl(v));
        }
        return 0x30;
    }

    public static final int toGravity-uMT2-20(int v) {
        b b0 = c.Companion;
        if(!c.equals-impl0(v, b0.getStart-PGIyAqw())) {
            if(c.equals-impl0(v, b0.getEnd-PGIyAqw())) {
                return 0x800005;
            }
            if(c.equals-impl0(v, b0.getCenterHorizontally-PGIyAqw())) {
                return 1;
            }
            Log.w("GlanceAppWidget", "Unknown horizontal alignment: " + c.toString-impl(v));
        }
        return 0x800003;
    }

    public static final String toSizeString-EaSLcWc(long v) {
        return v == q.Companion.getUnspecified-MYxV2XQ() ? "Unspecified" : j.toString-impl(q.getWidth-D9Ej5fM(v)) + 'x' + j.toString-impl(q.getHeight-D9Ej5fM(v));
    }

    public static final void translateChild(RemoteViews remoteViews0, J0 j00, n n0) {
        RemoteViews remoteViews1;
        if(n0 instanceof k) {
            y y0 = ((k)n0).getModifier();
            c c0 = c.box-impl(((k)n0).getContentAlignment().getHorizontal-PGIyAqw());
            e e0 = e.box-impl(((k)n0).getContentAlignment().getVertical-mnfRV0w());
            a0 a00 = LayoutSelectionKt.insertContainerView-nVsUan0(remoteViews0, j00, LayoutType.Box, ((k)n0).getChildren().size(), y0, c0, e0);
            ApplyModifiersKt.applyModifiers(j00, remoteViews0, ((k)n0).getModifier(), a00);
            for(Object object0: ((k)n0).getChildren()) {
                ((n)object0).setModifier(((n)object0).getModifier().then(new a(((k)n0).getContentAlignment())));
            }
            v0.setChildren(remoteViews0, j00, a00, ((k)n0).getChildren());
            return;
        }
        if(n0 instanceof o) {
            if(Build.VERSION.SDK_INT < 0x1F) {
                throw new IllegalStateException("Buttons in Android R and below are emulated using a EmittableBox containing the text.");
            }
            a0 a01 = LayoutSelectionKt.insertView(remoteViews0, j00, LayoutType.Button, ((o)n0).getModifier());
            c1.n.setText(remoteViews0, j00, a01.getMainViewId(), ((o)n0).getText(), ((o)n0).getStyle(), ((o)n0).getMaxLines(), 16);
            ((o)n0).setModifier(B.cornerRadius-3ABfNKs(g.enabled(((o)n0).getModifier(), ((o)n0).getEnabled()), 16.0f));
            if(((o)n0).getModifier().foldIn(null, RemoteViewsTranslatorKt.translateEmittableButton..inlined.findModifier.1.INSTANCE) == null) {
                ((o)n0).setModifier(PaddingKt.padding-VpY3zN4(((o)n0).getModifier(), 16.0f, 8.0f));
            }
            ApplyModifiersKt.applyModifiers(j00, remoteViews0, ((o)n0).getModifier(), a01);
            return;
        }
        if(n0 instanceof m) {
            a0 a02 = LayoutSelectionKt.insertContainerView-nVsUan0(remoteViews0, j00, (Build.VERSION.SDK_INT < 0x1F || !RadioButtonKt.isSelectableGroup(((m)n0).getModifier()) ? LayoutType.Row : LayoutType.RadioRow), ((m)n0).getChildren().size(), ((m)n0).getModifier(), null, e.box-impl(((m)n0).getVerticalAlignment-mnfRV0w()));
            C.setLinearLayoutGravity(remoteViews0, a02.getMainViewId(), v0.toGravity(new f(((m)n0).getHorizontalAlignment-PGIyAqw(), ((m)n0).getVerticalAlignment-mnfRV0w(), null)));
            ApplyModifiersKt.applyModifiers(j00.canUseSelectableGroup(), remoteViews0, ((m)n0).getModifier(), a02);
            v0.setChildren(remoteViews0, j00, a02, ((m)n0).getChildren());
            if(!RadioButtonKt.isSelectableGroup(((m)n0).getModifier())) {
                return;
            }
            v0.a(((m)n0).getChildren());
            return;
        }
        if(n0 instanceof l) {
            a0 a03 = LayoutSelectionKt.insertContainerView-nVsUan0(remoteViews0, j00, (Build.VERSION.SDK_INT < 0x1F || !RadioButtonKt.isSelectableGroup(((l)n0).getModifier()) ? LayoutType.Column : LayoutType.RadioColumn), ((l)n0).getChildren().size(), ((l)n0).getModifier(), c.box-impl(((l)n0).getHorizontalAlignment-PGIyAqw()), null);
            C.setLinearLayoutGravity(remoteViews0, a03.getMainViewId(), v0.toGravity(new f(((l)n0).getHorizontalAlignment-PGIyAqw(), ((l)n0).getVerticalAlignment-mnfRV0w(), null)));
            ApplyModifiersKt.applyModifiers(j00.canUseSelectableGroup(), remoteViews0, ((l)n0).getModifier(), a03);
            v0.setChildren(remoteViews0, j00, a03, ((l)n0).getChildren());
            if(!RadioButtonKt.isSelectableGroup(((l)n0).getModifier())) {
                return;
            }
            v0.a(((l)n0).getChildren());
            return;
        }
        if(n0 instanceof androidx.glance.text.a) {
            c1.n.translateEmittableText(remoteViews0, j00, ((androidx.glance.text.a)n0));
            return;
        }
        if(n0 instanceof androidx.glance.appwidget.lazy.c) {
            h.translateEmittableLazyListItem(remoteViews0, j00, ((androidx.glance.appwidget.lazy.c)n0));
            return;
        }
        if(n0 instanceof androidx.glance.appwidget.lazy.a) {
            h.translateEmittableLazyColumn(remoteViews0, j00, ((androidx.glance.appwidget.lazy.a)n0));
            return;
        }
        if(n0 instanceof D) {
            if(((D)n0).getChildren().isEmpty()) {
                remoteViews1 = ((D)n0).getRemoteViews();
            }
            else if(((D)n0).getContainerViewId() != -1) {
                RemoteViews remoteViews2 = ((D)n0).getRemoteViews();
                remoteViews1 = t0.INSTANCE.copyRemoteViews(remoteViews2);
                remoteViews1.removeAllViews(((D)n0).getContainerViewId());
                int v = 0;
                for(Object object1: ((D)n0).getChildren()) {
                    if(v < 0) {
                        h0.throwIndexOverflow();
                    }
                    r0 r00 = LayoutSelectionKt.createRootView(j00, ((n)object1).getModifier(), v);
                    RemoteViews remoteViews3 = r00.getRemoteViews();
                    v0.translateChild(remoteViews3, j00.forRoot(r00), ((n)object1));
                    v0.addChildView(remoteViews1, ((D)n0).getContainerViewId(), remoteViews3, v);
                    ++v;
                }
            }
            else {
                throw new IllegalStateException("To add children to an `AndroidRemoteViews`, its `containerViewId` must be set.");
            }
            a0 a04 = LayoutSelectionKt.insertView(remoteViews0, j00, LayoutType.Frame, ((D)n0).getModifier());
            ApplyModifiersKt.applyModifiers(j00, remoteViews0, ((D)n0).getModifier(), a04);
            remoteViews0.removeAllViews(a04.getMainViewId());
            v0.addChildView(remoteViews0, a04.getMainViewId(), remoteViews1, 0);
            return;
        }
        if(n0 instanceof E) {
            c1.a.translateEmittableCheckBox(remoteViews0, j00, ((E)n0));
            return;
        }
        if(n0 instanceof androidx.glance.layout.n) {
            y y1 = ((androidx.glance.layout.n)n0).getModifier();
            ApplyModifiersKt.applyModifiers(j00, remoteViews0, ((androidx.glance.layout.n)n0).getModifier(), LayoutSelectionKt.insertView(remoteViews0, j00, LayoutType.Frame, y1));
            return;
        }
        if(n0 instanceof K) {
            c1.l.translateEmittableSwitch(remoteViews0, j00, ((K)n0));
            return;
        }
        if(n0 instanceof androidx.glance.q) {
            ImageTranslatorKt.translateEmittableImage(remoteViews0, j00, ((androidx.glance.q)n0));
            return;
        }
        if(n0 instanceof H) {
            c1.j.translateEmittableLinearProgressIndicator(remoteViews0, j00, ((H)n0));
            return;
        }
        if(n0 instanceof F) {
            c1.b.translateEmittableCircularProgressIndicator(remoteViews0, j00, ((F)n0));
            return;
        }
        if(n0 instanceof androidx.glance.appwidget.lazy.d) {
            i.translateEmittableLazyVerticalGrid(remoteViews0, j00, ((androidx.glance.appwidget.lazy.d)n0));
            return;
        }
        if(n0 instanceof androidx.glance.appwidget.lazy.f) {
            i.translateEmittableLazyVerticalGridListItem(remoteViews0, j00, ((androidx.glance.appwidget.lazy.f)n0));
            return;
        }
        if(n0 instanceof I) {
            c1.k.translateEmittableRadioButton(remoteViews0, j00, ((I)n0));
            return;
        }
        if(!(n0 instanceof J)) {
            throw new IllegalArgumentException("Unknown element type " + n0.getClass().getCanonicalName());
        }
        v0.translateEmittableSizeBox(remoteViews0, j00, ((J)n0));
    }

    public static final RemoteViews translateComposition(J0 j00, List list0, int v) {
        if(!(list0 instanceof Collection) || !list0.isEmpty()) {
            for(Object object0: list0) {
                if(!(((n)object0) instanceof J)) {
                    n n0 = (n)s0.single(list0);
                    r0 r00 = LayoutSelectionKt.createRootView(j00, n0.getModifier(), v);
                    RemoteViews remoteViews0 = r00.getRemoteViews();
                    v0.translateChild(remoteViews0, j00.forRoot(r00), n0);
                    return remoteViews0;
                }
                if(false) {
                    break;
                }
            }
        }
        Object object1 = s0.first(list0);
        A.checkNotNull(object1, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
        B0 b00 = ((J)object1).getSizeMode();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object2: list0) {
            A.checkNotNull(((n)object2), "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
            long v1 = ((J)(((n)object2))).getSize-MYxV2XQ();
            r0 r01 = LayoutSelectionKt.createRootView(j00, ((n)object2).getModifier(), v);
            RemoteViews remoteViews1 = r01.getRemoteViews();
            v0.translateChild(remoteViews1, j00.forRootAndSize-6HolHcs(r01, v1), ((n)object2));
            arrayList0.add(t.to(AppWidgetUtilsKt.toSizeF-EaSLcWc(v1), remoteViews1));
        }
        if(b00 instanceof A0) {
            return (RemoteViews)((Pair)s0.single(arrayList0)).getSecond();
        }
        if(!(b00 instanceof z0 ? true : A.areEqual(b00, y0.INSTANCE))) {
            throw new NoWhenBranchMatchedException();
        }
        if(Build.VERSION.SDK_INT >= 0x1F) {
            Map map0 = G0.toMap(arrayList0);
            return androidx.glance.appwidget.b.INSTANCE.createRemoteViews(map0);
        }
        if(arrayList0.size() == 1 || arrayList0.size() == 2) {
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
            for(Object object3: arrayList0) {
                arrayList1.add(((RemoteViews)((Pair)object3).getSecond()));
            }
            switch(arrayList1.size()) {
                case 1: {
                    return (RemoteViews)arrayList1.get(0);
                }
                case 2: {
                    return new RemoteViews(((RemoteViews)arrayList1.get(0)), ((RemoteViews)arrayList1.get(1)));
                }
                default: {
                    throw new IllegalArgumentException("There must be between 1 and 2 views.");
                }
            }
        }
        throw new IllegalArgumentException("unsupported views size");
    }

    public static final RemoteViews translateComposition-KpG6l20(Context context0, int v, androidx.glance.appwidget.s0 s00, LayoutConfiguration layoutConfiguration0, int v1, long v2, ComponentName componentName0) {
        Boolean boolean0 = v0.a;
        if(boolean0 != null) {
            return v0.translateComposition(new J0(context0, v, boolean0.booleanValue(), layoutConfiguration0, -1, false, null, null, null, v2, 0, 0, false, null, componentName0, 0x3DE0, null), s00.getChildren(), v1);
        }
        return context0.getResources().getConfiguration().getLayoutDirection() == 1 ? v0.translateComposition(new J0(context0, v, true, layoutConfiguration0, -1, false, null, null, null, v2, 0, 0, false, null, componentName0, 0x3DE0, null), s00.getChildren(), v1) : v0.translateComposition(new J0(context0, v, false, layoutConfiguration0, -1, false, null, null, null, v2, 0, 0, false, null, componentName0, 0x3DE0, null), s00.getChildren(), v1);
    }

    public static RemoteViews translateComposition-KpG6l20$default(Context context0, int v, androidx.glance.appwidget.s0 s00, LayoutConfiguration layoutConfiguration0, int v1, long v2, ComponentName componentName0, int v3, Object object0) {
        return (v3 & 0x40) == 0 ? v0.translateComposition-KpG6l20(context0, v, s00, layoutConfiguration0, v1, v2, componentName0) : v0.translateComposition-KpG6l20(context0, v, s00, layoutConfiguration0, v1, v2, null);
    }

    public static final void translateEmittableSizeBox(RemoteViews remoteViews0, J0 j00, J j0) {
        if(j0.getChildren().size() > 1) {
            throw new IllegalArgumentException(("Size boxes can only have at most one child " + j0.getChildren().size() + ". The normalization of the composition tree failed.").toString());
        }
        n n0 = (n)s0.firstOrNull(j0.getChildren());
        if(n0 != null) {
            v0.translateChild(remoteViews0, j00, n0);
        }
    }
}

