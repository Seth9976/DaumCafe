package androidx.compose.ui.contentcapture;

import U7.a;
import U7.l;
import Y.e;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View.OnAttachStateChangeListener;
import android.view.View;
import android.view.autofill.AutofillId;
import androidx.collection.Q;
import androidx.collection.S;
import androidx.collection.h;
import androidx.collection.v;
import androidx.collection.w;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.n1;
import androidx.compose.ui.platform.o1;
import androidx.compose.ui.platform.p1;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.u;
import androidx.compose.ui.text.Z;
import androidx.compose.ui.text.a0;
import androidx.lifecycle.F;
import androidx.lifecycle.i;
import g0.E;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;

public final class AndroidContentCaptureManager implements View.OnAttachStateChangeListener, d, i {
    public static final int $stable = 8;
    public final AndroidComposeView b;
    public a c;
    public e d;
    public final Q e;
    public final S f;
    public final long g;
    public AndroidContentCaptureManager.TranslateStatus h;
    public boolean i;
    public final h j;
    public final k k;
    public final Handler l;
    public v m;
    public long n;
    public final Q o;
    public n1 p;
    public boolean q;
    public final Ab.k r;

    public AndroidContentCaptureManager(AndroidComposeView androidComposeView0, a a0) {
        super();
        this.b = androidComposeView0;
        this.c = a0;
        this.e = new Q(0, 1, null);
        this.f = new S(0, 1, null);
        this.g = 100L;
        this.h = AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL;
        this.i = true;
        this.j = new h(0, 1, null);
        this.k = n.Channel$default(1, null, null, 6, null);
        this.l = new Handler(Looper.getMainLooper());
        this.m = w.intObjectMapOf();
        this.o = w.mutableIntObjectMapOf();
        this.p = new n1(androidComposeView0.getSemanticsOwner().getUnmergedRootSemanticsNode(), w.intObjectMapOf());
        this.r = new Ab.k(this, 13);
    }

    public final void a() {
        ArrayList arrayList3;
        ArrayList arrayList1;
        e e0 = this.d;
        if(e0 == null) {
            return;
        }
        if(Build.VERSION.SDK_INT < 29) {
            return;
        }
        Q q0 = this.e;
        if(q0.isNotEmpty()) {
            ArrayList arrayList0 = new ArrayList();
            Object[] arr_object = q0.values;
            long[] arr_v = q0.metadata;
            int v = arr_v.length - 2;
            if(v >= 0) {
                int v1 = 0;
                while(true) {
                    long v2 = arr_v[v1];
                    if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_24;
                    }
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((v2 & 0xFFL) < 0x80L) {
                            arrayList0.add(((Y.k)arr_object[(v1 << 3) + v4]));
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                    label_24:
                        if(v1 != v) {
                            ++v1;
                            continue;
                        }
                    }
                    goto label_27;
                }
            }
            else {
            label_27:
                arrayList1 = new ArrayList(arrayList0.size());
                int v5 = arrayList0.size();
            }
            for(int v6 = 0; v6 < v5; ++v6) {
                arrayList1.add(((Y.k)arrayList0.get(v6)).toViewStructure());
            }
            e0.notifyViewsAppeared(arrayList1);
            q0.clear();
        }
        S s0 = this.f;
        if(s0.isNotEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int[] arr_v1 = s0.elements;
            long[] arr_v2 = s0.metadata;
            int v7 = arr_v2.length - 2;
            if(v7 >= 0) {
                int v8 = 0;
                while(true) {
                    long v9 = arr_v2[v8];
                    if((~v9 << 7 & v9 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_55;
                    }
                    int v10 = 8 - (~(v8 - v7) >>> 0x1F);
                    for(int v11 = 0; v11 < v10; ++v11) {
                        if((v9 & 0xFFL) < 0x80L) {
                            arrayList2.add(((int)arr_v1[(v8 << 3) + v11]));
                        }
                        v9 >>= 8;
                    }
                    if(v10 == 8) {
                    label_55:
                        if(v8 != v7) {
                            ++v8;
                            continue;
                        }
                    }
                    goto label_58;
                }
            }
            else {
            label_58:
                arrayList3 = new ArrayList(arrayList2.size());
                int v12 = arrayList2.size();
            }
            for(int v13 = 0; v13 < v12; ++v13) {
                arrayList3.add(((long)((Number)arrayList2.get(v13)).intValue()));
            }
            e0.notifyViewsDisappeared(s0.toLongArray(arrayList3));
            s0.clear();
        }
    }

    public final void b(SemanticsNode semanticsNode0, n1 n10) {
        int v9;
        List list1;
        List list0 = semanticsNode0.getReplacedChildren$ui_release();
        int v = list0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            SemanticsNode semanticsNode1 = (SemanticsNode)list0.get(v2);
            if(this.getCurrentSemanticsNodes$ui_release().contains(semanticsNode1.getId()) && !n10.getChildren().contains(semanticsNode1.getId())) {
                this.e(semanticsNode1);
            }
        }
        Q q0 = this.o;
        int[] arr_v = q0.keys;
        long[] arr_v1 = q0.metadata;
        int v3 = arr_v1.length - 2;
        if(v3 >= 0) {
            int v4 = 0;
            while(true) {
                long v5 = arr_v1[v4];
                if((~v5 << 7 & v5 & 0x8080808080808080L) == 0x8080808080808080L) {
                    goto label_36;
                }
                int v6 = 8 - (~(v4 - v3) >>> 0x1F);
                for(int v7 = 0; v7 < v6; ++v7) {
                    if((0xFFL & v5) < 0x80L) {
                        int v8 = arr_v[(v4 << 3) + v7];
                        if(!this.getCurrentSemanticsNodes$ui_release().contains(v8)) {
                            Q q1 = this.e;
                            if(q1.containsKey(v8)) {
                                q1.remove(v8);
                            }
                            else {
                                this.f.add(v8);
                            }
                        }
                    }
                    v5 >>= 8;
                }
                if(v6 == 8) {
                label_36:
                    if(v4 != v3) {
                        ++v4;
                        continue;
                    }
                    break;
                }
                else {
                    list1 = semanticsNode0.getReplacedChildren$ui_release();
                    v9 = list1.size();
                }
                goto label_44;
            }
        }
        list1 = semanticsNode0.getReplacedChildren$ui_release();
        v9 = list1.size();
    label_44:
        for(int v1 = 0; v1 < v9; ++v1) {
            SemanticsNode semanticsNode2 = (SemanticsNode)list1.get(v1);
            if(this.getCurrentSemanticsNodes$ui_release().contains(semanticsNode2.getId()) && q0.contains(semanticsNode2.getId())) {
                Object object0 = q0.get(semanticsNode2.getId());
                if(object0 == null) {
                    throw androidx.compose.ui.contentcapture.a.y("node not present in pruned tree before this change");
                }
                this.b(semanticsNode2, ((n1)object0));
                continue;
            }
        }
    }

    public final Object boundsUpdatesEventLoop$ui_release(kotlin.coroutines.d d0) {
        m m1;
        m m0;
        AndroidContentCaptureManager androidContentCaptureManager0;
        androidx.compose.ui.contentcapture.AndroidContentCaptureManager.boundsUpdatesEventLoop.1 androidContentCaptureManager$boundsUpdatesEventLoop$10;
        if(d0 instanceof androidx.compose.ui.contentcapture.AndroidContentCaptureManager.boundsUpdatesEventLoop.1) {
            androidContentCaptureManager$boundsUpdatesEventLoop$10 = (androidx.compose.ui.contentcapture.AndroidContentCaptureManager.boundsUpdatesEventLoop.1)d0;
            int v = androidContentCaptureManager$boundsUpdatesEventLoop$10.label;
            if((v & 0x80000000) == 0) {
                androidContentCaptureManager$boundsUpdatesEventLoop$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        AndroidContentCaptureManager.this = androidContentCaptureManager0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AndroidContentCaptureManager.this.boundsUpdatesEventLoop$ui_release(this);
                    }
                };
            }
            else {
                androidContentCaptureManager$boundsUpdatesEventLoop$10.label = v ^ 0x80000000;
            }
        }
        else {
            androidContentCaptureManager$boundsUpdatesEventLoop$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    AndroidContentCaptureManager.this = androidContentCaptureManager0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AndroidContentCaptureManager.this.boundsUpdatesEventLoop$ui_release(this);
                }
            };
        }
        Object object0 = androidContentCaptureManager$boundsUpdatesEventLoop$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(androidContentCaptureManager$boundsUpdatesEventLoop$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    androidContentCaptureManager0 = this;
                    m0 = this.k.iterator();
                    androidContentCaptureManager0 = this;
                    goto label_26;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                m1 = (m)androidContentCaptureManager$boundsUpdatesEventLoop$10.L$1;
                androidContentCaptureManager0 = (AndroidContentCaptureManager)androidContentCaptureManager$boundsUpdatesEventLoop$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_33;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 2: {
                m m2 = (m)androidContentCaptureManager$boundsUpdatesEventLoop$10.L$1;
                androidContentCaptureManager0 = (AndroidContentCaptureManager)androidContentCaptureManager$boundsUpdatesEventLoop$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    while(true) {
                        m0 = m2;
                    label_26:
                        androidContentCaptureManager$boundsUpdatesEventLoop$10.L$0 = androidContentCaptureManager0;
                        androidContentCaptureManager$boundsUpdatesEventLoop$10.L$1 = m0;
                        androidContentCaptureManager$boundsUpdatesEventLoop$10.label = 1;
                        m1 = (g)m0;
                        object0 = ((g)m1).hasNext(androidContentCaptureManager$boundsUpdatesEventLoop$10);
                        if(object0 == object1) {
                            return object1;
                        }
                    label_33:
                        if(!((Boolean)object0).booleanValue()) {
                            goto label_51;
                        }
                        m2 = (g)m1;
                        ((g)m2).next();
                        if(androidContentCaptureManager0.isEnabled$ui_release()) {
                            androidContentCaptureManager0.a();
                        }
                        if(!androidContentCaptureManager0.q) {
                            androidContentCaptureManager0.q = true;
                            androidContentCaptureManager0.l.post(androidContentCaptureManager0.r);
                        }
                        androidContentCaptureManager0.j.clear();
                        androidContentCaptureManager$boundsUpdatesEventLoop$10.L$0 = androidContentCaptureManager0;
                        androidContentCaptureManager$boundsUpdatesEventLoop$10.L$1 = m2;
                        androidContentCaptureManager$boundsUpdatesEventLoop$10.label = 2;
                        if(DelayKt.delay(androidContentCaptureManager0.g, androidContentCaptureManager$boundsUpdatesEventLoop$10) != object1) {
                            continue;
                        }
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        androidContentCaptureManager0.j.clear();
        throw throwable0;
    label_51:
        androidContentCaptureManager0.j.clear();
        return L.INSTANCE;
    }

    public final void c(int v, String s) {
        if(Build.VERSION.SDK_INT < 29) {
            return;
        }
        e e0 = this.d;
        if(e0 == null) {
            return;
        }
        AutofillId autofillId0 = e0.newAutofillId(((long)v));
        if(autofillId0 == null) {
            throw androidx.compose.ui.contentcapture.a.y("Invalid content capture ID");
        }
        e0.notifyViewTextChanged(autofillId0, s);
    }

    public final void d(SemanticsNode semanticsNode0, n1 n10) {
        int v8;
        List list1;
        k k0;
        S s0 = new S(0, 1, null);
        List list0 = semanticsNode0.getReplacedChildren$ui_release();
        int v1 = list0.size();
        for(int v2 = 0; true; ++v2) {
            k0 = this.k;
            h h0 = this.j;
            if(v2 >= v1) {
                break;
            }
            SemanticsNode semanticsNode1 = (SemanticsNode)list0.get(v2);
            if(this.getCurrentSemanticsNodes$ui_release().contains(semanticsNode1.getId())) {
                if(!n10.getChildren().contains(semanticsNode1.getId())) {
                    if(h0.add(semanticsNode0.getLayoutNode$ui_release())) {
                        k0.trySend-JP2dKIU(L.INSTANCE);
                    }
                    return;
                }
                s0.add(semanticsNode1.getId());
            }
        }
        S s1 = n10.getChildren();
        int[] arr_v = s1.elements;
        long[] arr_v1 = s1.metadata;
        int v3 = arr_v1.length - 2;
        if(v3 >= 0) {
            int v4 = 0;
            while(true) {
                long v5 = arr_v1[v4];
                if((~v5 << 7 & v5 & 0x8080808080808080L) == 0x8080808080808080L) {
                    goto label_39;
                }
                int v6 = 8 - (~(v4 - v3) >>> 0x1F);
                for(int v7 = 0; v7 < v6; ++v7) {
                    if((0xFFL & v5) < 0x80L && !s0.contains(arr_v[(v4 << 3) + v7])) {
                        if(h0.add(semanticsNode0.getLayoutNode$ui_release())) {
                            k0.trySend-JP2dKIU(L.INSTANCE);
                        }
                        return;
                    }
                    v5 >>= 8;
                }
                if(v6 == 8) {
                label_39:
                    if(v4 != v3) {
                        ++v4;
                        continue;
                    }
                    break;
                }
                else {
                    list1 = semanticsNode0.getReplacedChildren$ui_release();
                    v8 = list1.size();
                }
                goto label_47;
            }
        }
        list1 = semanticsNode0.getReplacedChildren$ui_release();
        v8 = list1.size();
    label_47:
        for(int v = 0; v < v8; ++v) {
            SemanticsNode semanticsNode2 = (SemanticsNode)list1.get(v);
            if(this.getCurrentSemanticsNodes$ui_release().contains(semanticsNode2.getId())) {
                Object object0 = this.o.get(semanticsNode2.getId());
                if(object0 == null) {
                    throw androidx.compose.ui.contentcapture.a.y("node not present in pruned tree before this change");
                }
                this.d(semanticsNode2, ((n1)object0));
                continue;
            }
        }
    }

    public final void e(SemanticsNode semanticsNode0) {
        AutofillId autofillId0;
        if(!this.isEnabled$ui_release()) {
            return;
        }
        o o0 = semanticsNode0.getUnmergedConfig$ui_release();
        u u0 = u.INSTANCE;
        Boolean boolean0 = (Boolean)SemanticsConfigurationKt.getOrNull(o0, u0.getIsShowingTextSubstitution());
        if(this.h == AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL && A.areEqual(boolean0, Boolean.TRUE)) {
            androidx.compose.ui.semantics.a a0 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(o0, androidx.compose.ui.semantics.n.INSTANCE.getShowTextSubstitution());
            if(a0 != null) {
                l l0 = (l)a0.getAction();
                if(l0 != null) {
                    Boolean boolean1 = (Boolean)l0.invoke(Boolean.FALSE);
                }
            }
        }
        else if(this.h == AndroidContentCaptureManager.TranslateStatus.SHOW_TRANSLATED && A.areEqual(boolean0, Boolean.FALSE)) {
            androidx.compose.ui.semantics.a a1 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(o0, androidx.compose.ui.semantics.n.INSTANCE.getShowTextSubstitution());
            if(a1 != null) {
                l l1 = (l)a1.getAction();
                if(l1 != null) {
                    Boolean boolean2 = (Boolean)l1.invoke(Boolean.TRUE);
                }
            }
        }
        int v = semanticsNode0.getId();
        e e0 = this.d;
        Object object0 = null;
        if(e0 != null && Build.VERSION.SDK_INT >= 29) {
            Y.a a2 = Y.i.getAutofillId(this.b);
            if(a2 != null) {
                SemanticsNode semanticsNode1 = semanticsNode0.getParent();
                if(semanticsNode1 == null) {
                    autofillId0 = a2.toAutofillId();
                label_31:
                    Y.k k0 = e0.newVirtualViewStructure(autofillId0, ((long)semanticsNode0.getId()));
                    if(k0 != null) {
                        o o1 = semanticsNode0.getUnmergedConfig$ui_release();
                        if(!o1.contains(u0.getPassword())) {
                            Bundle bundle0 = k0.getExtras();
                            if(bundle0 != null) {
                                bundle0.putLong("android.view.contentcapture.EventTimestamp", this.n);
                            }
                            String s = (String)SemanticsConfigurationKt.getOrNull(o1, u0.getTestTag());
                            if(s != null) {
                                k0.setId(semanticsNode0.getId(), null, null, s);
                            }
                            Object object1 = SemanticsConfigurationKt.getOrNull(o1, u0.getText());
                            if(((List)object1) != null) {
                                k0.setClassName("android.widget.TextView");
                                k0.setText(i0.a.fastJoinToString$default(((List)object1), "\n", null, null, 0, null, null, 62, null));
                            }
                            androidx.compose.ui.text.i i0 = (androidx.compose.ui.text.i)SemanticsConfigurationKt.getOrNull(o1, u0.getEditableText());
                            if(i0 != null) {
                                k0.setClassName("android.widget.EditText");
                                k0.setText(i0);
                            }
                            Object object2 = SemanticsConfigurationKt.getOrNull(o1, u0.getContentDescription());
                            if(((List)object2) != null) {
                                k0.setContentDescription(i0.a.fastJoinToString$default(((List)object2), "\n", null, null, 0, null, null, 62, null));
                            }
                            androidx.compose.ui.semantics.l l2 = (androidx.compose.ui.semantics.l)SemanticsConfigurationKt.getOrNull(o1, u0.getRole());
                            if(l2 != null) {
                                String s1 = p1.toLegacyClassName-V4PA4sw(l2.unbox-impl());
                                if(s1 != null) {
                                    k0.setClassName(s1);
                                }
                            }
                            a0 a00 = p1.getTextLayoutResult(o1);
                            if(a00 != null) {
                                Z z0 = a00.getLayoutInput();
                                float f = E.getValue-impl(z0.getStyle().getFontSize-XSAIIZE());
                                float f1 = z0.getDensity().getDensity();
                                k0.setTextStyle(z0.getDensity().getFontScale() * (f1 * f), 0, 0, 0);
                            }
                            O.l l3 = semanticsNode0.getBoundsInParent$ui_release();
                            k0.setDimens(((int)l3.getLeft()), ((int)l3.getTop()), 0, 0, ((int)l3.getWidth()), ((int)l3.getHeight()));
                            object0 = k0;
                        }
                    }
                }
                else {
                    autofillId0 = e0.newAutofillId(((long)semanticsNode1.getId()));
                    if(autofillId0 != null) {
                        goto label_31;
                    }
                }
            }
        }
        if(object0 != null) {
            S s2 = this.f;
            if(s2.contains(v)) {
                s2.remove(v);
            }
            else {
                this.e.set(v, object0);
            }
        }
        List list0 = semanticsNode0.getReplacedChildren$ui_release();
        int v2 = list0.size();
        for(int v1 = 0; v1 < v2; ++v1) {
            this.e(((SemanticsNode)list0.get(v1)));
        }
    }

    public final void f(SemanticsNode semanticsNode0) {
        if(!this.isEnabled$ui_release()) {
            return;
        }
        int v = semanticsNode0.getId();
        Q q0 = this.e;
        if(q0.containsKey(v)) {
            q0.remove(v);
        }
        else {
            this.f.add(v);
        }
        List list0 = semanticsNode0.getReplacedChildren$ui_release();
        int v1 = list0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            this.f(((SemanticsNode)list0.get(v2)));
        }
    }

    public final e getContentCaptureSession$ui_release() {
        return this.d;
    }

    public static void getContentCaptureSession$ui_release$annotations() {
    }

    public final v getCurrentSemanticsNodes$ui_release() {
        if(this.i) {
            this.i = false;
            this.m = p1.getAllUncoveredSemanticsNodesToIntObjectMap(this.b.getSemanticsOwner());
            this.n = System.currentTimeMillis();
        }
        return this.m;
    }

    public final Handler getHandler$ui_release() {
        return this.l;
    }

    public final a getOnContentCaptureSession() {
        return this.c;
    }

    public final AndroidComposeView getView() {
        return this.b;
    }

    public final boolean isEnabled$ui_release() {
        return d.Companion.isEnabled() && this.d != null;
    }

    public static void isEnabled$ui_release$annotations() {
    }

    public final void onClearTranslation$ui_release() {
        this.h = AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL;
        v v0 = this.getCurrentSemanticsNodes$ui_release();
        Object[] arr_object = v0.values;
        long[] arr_v = v0.metadata;
        int v1 = arr_v.length - 2;
        if(v1 >= 0) {
            int v2 = 0;
            while(true) {
                long v3 = arr_v[v2];
                if((~v3 << 7 & v3 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                    for(int v5 = 0; v5 < v4; ++v5) {
                        if((0xFFL & v3) < 0x80L) {
                            o o0 = ((o1)arr_object[(v2 << 3) + v5]).getSemanticsNode().getUnmergedConfig$ui_release();
                            if(SemanticsConfigurationKt.getOrNull(o0, u.INSTANCE.getIsShowingTextSubstitution()) != null) {
                                androidx.compose.ui.semantics.a a0 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(o0, androidx.compose.ui.semantics.n.INSTANCE.getClearTextSubstitution());
                                if(a0 != null) {
                                    a a1 = (a)a0.getAction();
                                    if(a1 != null) {
                                        Boolean boolean0 = (Boolean)a1.invoke();
                                    }
                                }
                            }
                        }
                        v3 >>= 8;
                    }
                    if(v4 == 8) {
                        goto label_24;
                    }
                    break;
                }
            label_24:
                if(v2 == v1) {
                    break;
                }
                ++v2;
            }
        }
    }

    @Override  // androidx.lifecycle.i
    public void onCreate(F f0) {
        i.super.onCreate(f0);
    }

    public final void onCreateVirtualViewTranslationRequests$ui_release(long[] arr_v, int[] arr_v1, Consumer consumer0) {
        b.INSTANCE.onCreateVirtualViewTranslationRequests(this, arr_v, arr_v1, consumer0);
    }

    @Override  // androidx.lifecycle.i
    public void onDestroy(F f0) {
        i.super.onDestroy(f0);
    }

    public final void onHideTranslation$ui_release() {
        this.h = AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL;
        v v0 = this.getCurrentSemanticsNodes$ui_release();
        Object[] arr_object = v0.values;
        long[] arr_v = v0.metadata;
        int v1 = arr_v.length - 2;
        if(v1 >= 0) {
            int v2 = 0;
            while(true) {
                long v3 = arr_v[v2];
                if((~v3 << 7 & v3 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                    for(int v5 = 0; v5 < v4; ++v5) {
                        if((0xFFL & v3) < 0x80L) {
                            o o0 = ((o1)arr_object[(v2 << 3) + v5]).getSemanticsNode().getUnmergedConfig$ui_release();
                            if(A.areEqual(SemanticsConfigurationKt.getOrNull(o0, u.INSTANCE.getIsShowingTextSubstitution()), Boolean.TRUE)) {
                                androidx.compose.ui.semantics.a a0 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(o0, androidx.compose.ui.semantics.n.INSTANCE.getShowTextSubstitution());
                                if(a0 != null) {
                                    l l0 = (l)a0.getAction();
                                    if(l0 != null) {
                                        Boolean boolean0 = (Boolean)l0.invoke(Boolean.FALSE);
                                    }
                                }
                            }
                        }
                        v3 >>= 8;
                    }
                    if(v4 == 8) {
                        goto label_24;
                    }
                    break;
                }
            label_24:
                if(v2 == v1) {
                    break;
                }
                ++v2;
            }
        }
    }

    public final void onLayoutChange$ui_release(LayoutNode layoutNode0) {
        this.i = true;
        if(this.isEnabled$ui_release() && this.j.add(layoutNode0)) {
            this.k.trySend-JP2dKIU(L.INSTANCE);
        }
    }

    @Override  // androidx.lifecycle.i
    public void onPause(F f0) {
        i.super.onPause(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onResume(F f0) {
        i.super.onResume(f0);
    }

    public final void onSemanticsChange$ui_release() {
        this.i = true;
        if(this.isEnabled$ui_release() && !this.q) {
            this.q = true;
            this.l.post(this.r);
        }
    }

    public final void onShowTranslation$ui_release() {
        this.h = AndroidContentCaptureManager.TranslateStatus.SHOW_TRANSLATED;
        v v0 = this.getCurrentSemanticsNodes$ui_release();
        Object[] arr_object = v0.values;
        long[] arr_v = v0.metadata;
        int v1 = arr_v.length - 2;
        if(v1 >= 0) {
            int v2 = 0;
            while(true) {
                long v3 = arr_v[v2];
                if((~v3 << 7 & v3 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                    for(int v5 = 0; v5 < v4; ++v5) {
                        if((0xFFL & v3) < 0x80L) {
                            o o0 = ((o1)arr_object[(v2 << 3) + v5]).getSemanticsNode().getUnmergedConfig$ui_release();
                            if(A.areEqual(SemanticsConfigurationKt.getOrNull(o0, u.INSTANCE.getIsShowingTextSubstitution()), Boolean.FALSE)) {
                                androidx.compose.ui.semantics.a a0 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(o0, androidx.compose.ui.semantics.n.INSTANCE.getShowTextSubstitution());
                                if(a0 != null) {
                                    l l0 = (l)a0.getAction();
                                    if(l0 != null) {
                                        Boolean boolean0 = (Boolean)l0.invoke(Boolean.TRUE);
                                    }
                                }
                            }
                        }
                        v3 >>= 8;
                    }
                    if(v4 == 8) {
                        goto label_24;
                    }
                    break;
                }
            label_24:
                if(v2 == v1) {
                    break;
                }
                ++v2;
            }
        }
    }

    @Override  // androidx.lifecycle.i
    public void onStart(F f0) {
        this.d = (e)this.c.invoke();
        this.e(this.b.getSemanticsOwner().getUnmergedRootSemanticsNode());
        this.a();
    }

    @Override  // androidx.lifecycle.i
    public void onStop(F f0) {
        this.f(this.b.getSemanticsOwner().getUnmergedRootSemanticsNode());
        this.a();
        this.d = null;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view0) {
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view0) {
        this.l.removeCallbacks(this.r);
        this.d = null;
    }

    public final void onVirtualViewTranslationResponses$ui_release(AndroidContentCaptureManager androidContentCaptureManager0, LongSparseArray longSparseArray0) {
        b.INSTANCE.onVirtualViewTranslationResponses(androidContentCaptureManager0, longSparseArray0);
    }

    public final void setContentCaptureSession$ui_release(e e0) {
        this.d = e0;
    }

    public final void setCurrentSemanticsNodes$ui_release(v v0) {
        this.m = v0;
    }

    public final void setOnContentCaptureSession(a a0) {
        this.c = a0;
    }
}

