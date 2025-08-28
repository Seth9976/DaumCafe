package androidx.compose.ui.platform;

import G0.u;
import G0.x;
import O.j;
import O.r;
import U7.l;
import U7.p;
import U7.q;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.A0;
import androidx.collection.O;
import androidx.collection.Q;
import androidx.collection.S;
import androidx.collection.Y;
import androidx.collection.h;
import androidx.collection.r0;
import androidx.collection.t;
import androidx.collection.v;
import androidx.collection.w;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.X0;
import androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.e;
import androidx.compose.ui.semantics.g;
import androidx.compose.ui.semantics.m;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.core.view.b;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.m0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;

public final class AndroidComposeViewAccessibilityDelegateCompat extends b {
    public static final int $stable = 0;
    public J A;
    public static final int AccessibilityCursorPositionUndefined = -1;
    public static final int AccessibilitySliderStepsCount = 20;
    public v B;
    public final S C;
    public static final String ClassName = "android.view.View";
    public static final G Companion = null;
    public O D;
    public O E;
    public static final String ExtraDataIdKey = "androidx.compose.ui.semantics.id";
    public static final String ExtraDataTestTagKey = "androidx.compose.ui.semantics.testTag";
    public final String F;
    public final String G;
    public final androidx.compose.ui.text.platform.v H;
    public final Q I;
    public static final int InvalidId = 0x80000000;
    public n1 J;
    public boolean K;
    public final z L;
    public static final String LogTag = "AccessibilityDelegate";
    public final ArrayList M;
    public final l N;
    public static final t O = null;
    public static final int ParcelSafeTextLength = 100000;
    public static final String TextClassName = "android.widget.TextView";
    public static final String TextFieldClassName = "android.widget.EditText";
    public static final long TextTraversedEventTimeoutMillis = 1000L;
    public final AndroidComposeView d;
    public int e;
    public l f;
    public final AccessibilityManager g;
    public boolean h;
    public long i;
    public final B j;
    public final C k;
    public List l;
    public final Handler m;
    public final H n;
    public int o;
    public u p;
    public boolean q;
    public final Q r;
    public final Q s;
    public final A0 t;
    public final A0 u;
    public int v;
    public Integer w;
    public final h x;
    public final k y;
    public boolean z;

    static {
        AndroidComposeViewAccessibilityDelegateCompat.Companion = new G(null);
        AndroidComposeViewAccessibilityDelegateCompat.$stable = 8;
        AndroidComposeViewAccessibilityDelegateCompat.O = androidx.collection.u.intListOf(new int[]{androidx.compose.ui.B.accessibility_custom_action_0, androidx.compose.ui.B.accessibility_custom_action_1, androidx.compose.ui.B.accessibility_custom_action_2, androidx.compose.ui.B.accessibility_custom_action_3, androidx.compose.ui.B.accessibility_custom_action_4, androidx.compose.ui.B.accessibility_custom_action_5, androidx.compose.ui.B.accessibility_custom_action_6, androidx.compose.ui.B.accessibility_custom_action_7, androidx.compose.ui.B.accessibility_custom_action_8, androidx.compose.ui.B.accessibility_custom_action_9, androidx.compose.ui.B.accessibility_custom_action_10, androidx.compose.ui.B.accessibility_custom_action_11, androidx.compose.ui.B.accessibility_custom_action_12, androidx.compose.ui.B.accessibility_custom_action_13, androidx.compose.ui.B.accessibility_custom_action_14, androidx.compose.ui.B.accessibility_custom_action_15, androidx.compose.ui.B.accessibility_custom_action_16, androidx.compose.ui.B.accessibility_custom_action_17, androidx.compose.ui.B.accessibility_custom_action_18, androidx.compose.ui.B.accessibility_custom_action_19, androidx.compose.ui.B.accessibility_custom_action_20, androidx.compose.ui.B.accessibility_custom_action_21, androidx.compose.ui.B.accessibility_custom_action_22, androidx.compose.ui.B.accessibility_custom_action_23, androidx.compose.ui.B.accessibility_custom_action_24, androidx.compose.ui.B.accessibility_custom_action_25, androidx.compose.ui.B.accessibility_custom_action_26, androidx.compose.ui.B.accessibility_custom_action_27, androidx.compose.ui.B.accessibility_custom_action_28, androidx.compose.ui.B.accessibility_custom_action_29, androidx.compose.ui.B.accessibility_custom_action_30, androidx.compose.ui.B.accessibility_custom_action_31});
    }

    public AndroidComposeViewAccessibilityDelegateCompat(AndroidComposeView androidComposeView0) {
        super();
        this.d = androidComposeView0;
        this.e = 0x80000000;
        this.f = new l() {
            {
                AndroidComposeViewAccessibilityDelegateCompat.this = androidComposeViewAccessibilityDelegateCompat0;
                super(1);
            }

            public final Boolean invoke(AccessibilityEvent accessibilityEvent0) {
                return Boolean.valueOf(AndroidComposeViewAccessibilityDelegateCompat.this.getView().getParent().requestSendAccessibilityEvent(AndroidComposeViewAccessibilityDelegateCompat.this.getView(), accessibilityEvent0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((AccessibilityEvent)object0));
            }
        };
        Object object0 = androidComposeView0.getContext().getSystemService("accessibility");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.g = (AccessibilityManager)object0;
        this.i = 100L;
        this.j = new B(this);
        this.k = new C(this);
        this.l = ((AccessibilityManager)object0).getEnabledAccessibilityServiceList(-1);
        this.m = new Handler(Looper.getMainLooper());
        this.n = new H(this);
        this.o = 0x80000000;
        this.r = new Q(0, 1, null);
        this.s = new Q(0, 1, null);
        this.t = new A0(0, 1, null);
        this.u = new A0(0, 1, null);
        this.v = -1;
        this.x = new h(0, 1, null);
        this.y = n.Channel$default(1, null, null, 6, null);
        this.z = true;
        this.B = w.intObjectMapOf();
        this.C = new S(0, 1, null);
        this.D = new O(0, 1, null);
        this.E = new O(0, 1, null);
        this.F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.G = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.H = new androidx.compose.ui.text.platform.v();
        this.I = w.mutableIntObjectMapOf();
        this.J = new n1(androidComposeView0.getSemanticsOwner().getUnmergedRootSemanticsNode(), w.intObjectMapOf());
        androidComposeView0.addOnAttachStateChangeListener(new D(this));
        this.L = new z(this, 2);
        this.M = new ArrayList();
        this.N = new l() {
            {
                AndroidComposeViewAccessibilityDelegateCompat.this = androidComposeViewAccessibilityDelegateCompat0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((m1)object0));
                return L.INSTANCE;
            }

            public final void invoke(m1 m10) {
                AndroidComposeViewAccessibilityDelegateCompat.access$scheduleScrollEventIfNeeded(AndroidComposeViewAccessibilityDelegateCompat.this, m10);
            }
        };
    }

    public final void A(v v0) {
        int v35;
        ArrayList arrayList4;
        int[] arr_v7;
        long[] arr_v6;
        int v34;
        int v33;
        int v32;
        int v31;
        ArrayList arrayList3;
        int[] arr_v5;
        long[] arr_v4;
        int v30;
        int v13;
        ArrayList arrayList2;
        int[] arr_v3;
        long[] arr_v2;
        int v12;
        int v11;
        int v10;
        int v23;
        int v22;
        AccessibilityEvent accessibilityEvent1;
        int v21;
        int v19;
        boolean z2;
        int v9;
        int v8;
        SemanticsNode semanticsNode1;
        ArrayList arrayList0 = this.M;
        ArrayList arrayList1 = new ArrayList(arrayList0);
        arrayList0.clear();
        int[] arr_v = v0.keys;
        long[] arr_v1 = v0.metadata;
        int v1 = arr_v1.length - 2;
        if(v1 >= 0) {
            int v2 = 0;
            while(true) {
                long v3 = arr_v1[v2];
                if((~v3 << 7 & v3 & 0x8080808080808080L) == 0x8080808080808080L) {
                    v35 = v2;
                    v34 = v1;
                    arr_v6 = arr_v1;
                    arr_v7 = arr_v;
                    arrayList4 = arrayList0;
                }
                else {
                    int v4 = 8 - (~(v2 - v1) >>> 0x1F);
                    long v5 = v3;
                    int v6 = 0;
                    while(v6 < v4) {
                        if((v5 & 0xFFL) < 0x80L) {
                            int v7 = arr_v[(v2 << 3) + v6];
                            n1 n10 = (n1)this.I.get(v7);
                            if(n10 == null) {
                                goto label_282;
                            }
                            else {
                                o1 o10 = (o1)v0.get(v7);
                                SemanticsNode semanticsNode0 = o10 == null ? null : o10.getSemanticsNode();
                                if(semanticsNode0 == null) {
                                    throw a.y("no value for specified key");
                                }
                                boolean z = false;
                                for(Object object0: semanticsNode0.getUnmergedConfig$ui_release()) {
                                    Map.Entry map$Entry0 = (Map.Entry)object0;
                                    Object object1 = map$Entry0.getKey();
                                    androidx.compose.ui.semantics.u u0 = androidx.compose.ui.semantics.u.INSTANCE;
                                    boolean z1 = true;
                                    if(A.areEqual(object1, u0.getHorizontalScrollAxisRange()) || A.areEqual(map$Entry0.getKey(), u0.getVerticalScrollAxisRange())) {
                                        m1 m10 = p1.findById(arrayList1, v7);
                                        if(m10 == null) {
                                            semanticsNode1 = semanticsNode0;
                                            v8 = v7;
                                            v9 = v6;
                                            m10 = new m1(v7, arrayList0, null, null, null, null);
                                            z2 = true;
                                        }
                                        else {
                                            semanticsNode1 = semanticsNode0;
                                            v8 = v7;
                                            v9 = v6;
                                            z2 = false;
                                        }
                                        arrayList0.add(m10);
                                    }
                                    else {
                                        semanticsNode1 = semanticsNode0;
                                        v8 = v7;
                                        v9 = v6;
                                        z2 = false;
                                    }
                                    if(z2 || !A.areEqual(map$Entry0.getValue(), SemanticsConfigurationKt.getOrNull(n10.getUnmergedConfig(), ((SemanticsPropertyKey)map$Entry0.getKey())))) {
                                        SemanticsPropertyKey semanticsPropertyKey0 = (SemanticsPropertyKey)map$Entry0.getKey();
                                        if(A.areEqual(semanticsPropertyKey0, u0.getPaneTitle())) {
                                            Object object2 = map$Entry0.getValue();
                                            A.checkNotNull(object2, "null cannot be cast to non-null type kotlin.String");
                                            String s = (String)object2;
                                            if(n10.getUnmergedConfig().contains(u0.getPaneTitle())) {
                                                v13 = v8;
                                                this.y(v13, 8, s);
                                            }
                                            else {
                                                v13 = v8;
                                            }
                                            goto label_104;
                                        }
                                        else {
                                            v13 = v8;
                                            String s1 = "";
                                            if((A.areEqual(semanticsPropertyKey0, u0.getStateDescription()) ? true : A.areEqual(semanticsPropertyKey0, u0.getToggleableState()))) {
                                                AndroidComposeViewAccessibilityDelegateCompat.x(this, this.t(v13), 0x800, 0x40, 8);
                                                AndroidComposeViewAccessibilityDelegateCompat.x(this, this.t(v13), 0x800, 0, 8);
                                                goto label_104;
                                            }
                                            else if(A.areEqual(semanticsPropertyKey0, u0.getProgressBarRangeInfo())) {
                                                AndroidComposeViewAccessibilityDelegateCompat.x(this, this.t(v13), 0x800, 0x40, 8);
                                                AndroidComposeViewAccessibilityDelegateCompat.x(this, this.t(v13), 0x800, 0, 8);
                                                goto label_104;
                                            }
                                            else if(A.areEqual(semanticsPropertyKey0, u0.getSelected())) {
                                                androidx.compose.ui.semantics.l l0 = (androidx.compose.ui.semantics.l)SemanticsConfigurationKt.getOrNull(semanticsNode1.getUnmergedConfig$ui_release(), u0.getRole());
                                                if(!(l0 == null ? false : androidx.compose.ui.semantics.l.equals-impl0(l0.unbox-impl(), androidx.compose.ui.semantics.l.Companion.getTab-o7Vup1c()))) {
                                                    AndroidComposeViewAccessibilityDelegateCompat.x(this, this.t(v13), 0x800, 0x40, 8);
                                                    AndroidComposeViewAccessibilityDelegateCompat.x(this, this.t(v13), 0x800, 0, 8);
                                                }
                                                else if(A.areEqual(SemanticsConfigurationKt.getOrNull(semanticsNode1.getUnmergedConfig$ui_release(), u0.getSelected()), Boolean.TRUE)) {
                                                    AccessibilityEvent accessibilityEvent0 = this.d(this.t(v13), 4);
                                                    SemanticsNode semanticsNode2 = semanticsNode1.copyWithMergingEnabled$ui_release();
                                                    List list0 = (List)SemanticsConfigurationKt.getOrNull(semanticsNode2.getConfig(), u0.getContentDescription());
                                                    String s2 = list0 == null ? null : i0.a.fastJoinToString$default(list0, ",", null, null, 0, null, null, 62, null);
                                                    List list1 = (List)SemanticsConfigurationKt.getOrNull(semanticsNode2.getConfig(), u0.getText());
                                                    String s3 = list1 == null ? null : i0.a.fastJoinToString$default(list1, ",", null, null, 0, null, null, 62, null);
                                                    if(s2 != null) {
                                                        accessibilityEvent0.setContentDescription(s2);
                                                    }
                                                    if(s3 != null) {
                                                        accessibilityEvent0.getText().add(s3);
                                                    }
                                                    this.v(accessibilityEvent0);
                                                }
                                                else {
                                                    AndroidComposeViewAccessibilityDelegateCompat.x(this, this.t(v13), 0x800, 0, 8);
                                                }
                                                goto label_104;
                                            }
                                            else if(A.areEqual(semanticsPropertyKey0, u0.getContentDescription())) {
                                                int v14 = this.t(v13);
                                                Object object3 = map$Entry0.getValue();
                                                A.checkNotNull(object3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                this.w(v14, 0x800, 4, ((List)object3));
                                            label_104:
                                                v10 = v4;
                                                v11 = v2;
                                                v12 = v1;
                                                arr_v2 = arr_v1;
                                                arr_v3 = arr_v;
                                                arrayList2 = arrayList0;
                                            }
                                            else if(!A.areEqual(semanticsPropertyKey0, u0.getEditableText())) {
                                                v10 = v4;
                                                v11 = v2;
                                                v12 = v1;
                                                arr_v2 = arr_v1;
                                                arr_v3 = arr_v;
                                                arrayList2 = arrayList0;
                                                if(A.areEqual(semanticsPropertyKey0, u0.getTextSelectionRange())) {
                                                    i i2 = AndroidComposeViewAccessibilityDelegateCompat.n(semanticsNode1.getUnmergedConfig$ui_release());
                                                    if(i2 != null) {
                                                        String s4 = i2.getText();
                                                        if(s4 != null) {
                                                            s1 = s4;
                                                        }
                                                    }
                                                    long v25 = ((h0)semanticsNode1.getUnmergedConfig$ui_release().get(u0.getTextSelectionRange())).unbox-impl();
                                                    this.v(this.e(this.t(v13), h0.getStart-impl(v25), h0.getEnd-impl(v25), s1.length(), AndroidComposeViewAccessibilityDelegateCompat.F(s1)));
                                                    this.z(semanticsNode1.getId());
                                                }
                                                else if((A.areEqual(semanticsPropertyKey0, u0.getHorizontalScrollAxisRange()) ? true : A.areEqual(semanticsPropertyKey0, u0.getVerticalScrollAxisRange()))) {
                                                    this.p(semanticsNode1.getLayoutNode$ui_release());
                                                    m1 m11 = p1.findById(arrayList2, v13);
                                                    A.checkNotNull(m11);
                                                    m11.setHorizontalScrollAxisRange(((m)SemanticsConfigurationKt.getOrNull(semanticsNode1.getUnmergedConfig$ui_release(), u0.getHorizontalScrollAxisRange())));
                                                    m11.setVerticalScrollAxisRange(((m)SemanticsConfigurationKt.getOrNull(semanticsNode1.getUnmergedConfig$ui_release(), u0.getVerticalScrollAxisRange())));
                                                    if(m11.isValidOwnerScope()) {
                                                        AndroidComposeViewAccessibilityDelegateCompat.scheduleScrollEventIfNeeded.1 androidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$10 = new AndroidComposeViewAccessibilityDelegateCompat.scheduleScrollEventIfNeeded.1(m11, this);
                                                        this.d.getSnapshotObserver().observeReads$ui_release(m11, this.N, androidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$10);
                                                    }
                                                }
                                                else if(A.areEqual(semanticsPropertyKey0, u0.getFocused())) {
                                                    Object object4 = map$Entry0.getValue();
                                                    A.checkNotNull(object4, "null cannot be cast to non-null type kotlin.Boolean");
                                                    if(((Boolean)object4).booleanValue()) {
                                                        this.v(this.d(this.t(semanticsNode1.getId()), 8));
                                                    }
                                                    AndroidComposeViewAccessibilityDelegateCompat.x(this, this.t(semanticsNode1.getId()), 0x800, 0, 8);
                                                }
                                                else {
                                                    androidx.compose.ui.semantics.n n0 = androidx.compose.ui.semantics.n.INSTANCE;
                                                    if(A.areEqual(semanticsPropertyKey0, n0.getCustomActions())) {
                                                        List list2 = (List)semanticsNode1.getUnmergedConfig$ui_release().get(n0.getCustomActions());
                                                        List list3 = (List)SemanticsConfigurationKt.getOrNull(n10.getUnmergedConfig(), n0.getCustomActions());
                                                        if(list3 != null) {
                                                            LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                                                            int v26 = list2.size();
                                                            for(int v27 = 0; v27 < v26; ++v27) {
                                                                linkedHashSet0.add(((e)list2.get(v27)).getLabel());
                                                            }
                                                            LinkedHashSet linkedHashSet1 = new LinkedHashSet();
                                                            int v28 = list3.size();
                                                            for(int v29 = 0; v29 < v28; ++v29) {
                                                                linkedHashSet1.add(((e)list3.get(v29)).getLabel());
                                                            }
                                                            z = !linkedHashSet0.containsAll(linkedHashSet1) || !linkedHashSet1.containsAll(linkedHashSet0);
                                                        }
                                                        else if(!list2.isEmpty()) {
                                                            arrayList0 = arrayList2;
                                                            v7 = v13;
                                                            v1 = v12;
                                                            v4 = v10;
                                                            v2 = v11;
                                                            z = true;
                                                            goto label_264;
                                                        }
                                                    }
                                                    else {
                                                        if(map$Entry0.getValue() instanceof androidx.compose.ui.semantics.a) {
                                                            Object object5 = map$Entry0.getValue();
                                                            A.checkNotNull(object5, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                            if(P.access$accessibilityEquals(((androidx.compose.ui.semantics.a)object5), SemanticsConfigurationKt.getOrNull(n10.getUnmergedConfig(), ((SemanticsPropertyKey)map$Entry0.getKey())))) {
                                                                z = false;
                                                                goto label_259;
                                                            }
                                                        }
                                                        z = true;
                                                    }
                                                }
                                            }
                                            else if(semanticsNode1.getUnmergedConfig$ui_release().contains(androidx.compose.ui.semantics.n.INSTANCE.getSetText())) {
                                                i i0 = AndroidComposeViewAccessibilityDelegateCompat.n(n10.getUnmergedConfig());
                                                if(i0 == null) {
                                                    i0 = "";
                                                }
                                                i i1 = AndroidComposeViewAccessibilityDelegateCompat.n(semanticsNode1.getUnmergedConfig$ui_release());
                                                if(i1 != null) {
                                                    s1 = i1;
                                                }
                                                CharSequence charSequence0 = AndroidComposeViewAccessibilityDelegateCompat.F(s1);
                                                int v15 = i0.length();
                                                int v16 = s1.length();
                                                int v17 = Z7.B.coerceAtMost(v15, v16);
                                                int v18 = 0;
                                                while(true) {
                                                    if(v18 < v17) {
                                                        v19 = v2;
                                                        if(i0.charAt(v18) == s1.charAt(v18)) {
                                                            ++v18;
                                                            v2 = v19;
                                                            continue;
                                                        }
                                                        else {
                                                            break;
                                                        }
                                                    }
                                                    v19 = v2;
                                                    break;
                                                }
                                                int v20 = 0;
                                                while(true) {
                                                    if(v20 < v17 - v18) {
                                                        v21 = v1;
                                                        if(i0.charAt(v15 - 1 - v20) == s1.charAt(v16 - 1 - v20)) {
                                                            ++v20;
                                                            v1 = v21;
                                                            continue;
                                                        }
                                                        else {
                                                            break;
                                                        }
                                                    }
                                                    v21 = v1;
                                                    break;
                                                }
                                                androidx.compose.ui.semantics.u u1 = androidx.compose.ui.semantics.u.INSTANCE;
                                                boolean z3 = n10.getUnmergedConfig().contains(u1.getPassword());
                                                boolean z4 = semanticsNode1.getUnmergedConfig$ui_release().contains(u1.getPassword());
                                                boolean z5 = n10.getUnmergedConfig().contains(u1.getEditableText());
                                                boolean z6 = z5 && !z3 && z4;
                                                if(!z5 || !z3 || z4) {
                                                    z1 = false;
                                                }
                                                if(z6 || z1) {
                                                    v10 = v4;
                                                    v22 = v19;
                                                    v23 = v21;
                                                    arr_v2 = arr_v1;
                                                    arr_v3 = arr_v;
                                                    arrayList2 = arrayList0;
                                                    accessibilityEvent1 = this.e(this.t(v13), 0, 0, v16, charSequence0);
                                                }
                                                else {
                                                    accessibilityEvent1 = this.d(this.t(v13), 16);
                                                    accessibilityEvent1.setFromIndex(v18);
                                                    accessibilityEvent1.setRemovedCount(v15 - v20 - v18);
                                                    accessibilityEvent1.setAddedCount(v16 - v20 - v18);
                                                    accessibilityEvent1.setBeforeText(i0);
                                                    accessibilityEvent1.getText().add(charSequence0);
                                                    arrayList2 = arrayList0;
                                                    v10 = v4;
                                                    v22 = v19;
                                                    v23 = v21;
                                                    arr_v2 = arr_v1;
                                                    arr_v3 = arr_v;
                                                }
                                                accessibilityEvent1.setClassName("android.widget.EditText");
                                                this.v(accessibilityEvent1);
                                                if(z6 || z1) {
                                                    long v24 = ((h0)semanticsNode1.getUnmergedConfig$ui_release().get(u1.getTextSelectionRange())).unbox-impl();
                                                    accessibilityEvent1.setFromIndex(h0.getStart-impl(v24));
                                                    accessibilityEvent1.setToIndex(h0.getEnd-impl(v24));
                                                    this.v(accessibilityEvent1);
                                                }
                                                v11 = v22;
                                                v12 = v23;
                                            }
                                            else {
                                                v10 = v4;
                                                v12 = v1;
                                                arr_v2 = arr_v1;
                                                arr_v3 = arr_v;
                                                arrayList2 = arrayList0;
                                                AndroidComposeViewAccessibilityDelegateCompat.x(this, this.t(v13), 0x800, 2, 8);
                                                v11 = v2;
                                            }
                                        }
                                    }
                                    else {
                                        v10 = v4;
                                        v11 = v2;
                                        v12 = v1;
                                        arr_v2 = arr_v1;
                                        arr_v3 = arr_v;
                                        arrayList2 = arrayList0;
                                        v13 = v8;
                                    }
                                label_259:
                                    arrayList0 = arrayList2;
                                    v7 = v13;
                                    v1 = v12;
                                    v4 = v10;
                                    v2 = v11;
                                label_264:
                                    arr_v1 = arr_v2;
                                    arr_v = arr_v3;
                                    v6 = v9;
                                    semanticsNode0 = semanticsNode1;
                                }
                                v30 = v2;
                                arr_v4 = arr_v1;
                                arr_v5 = arr_v;
                                arrayList3 = arrayList0;
                                v31 = v6;
                                v32 = v4;
                                v33 = v1;
                                if(!z) {
                                    z = P.access$propertiesDeleted(semanticsNode0, n10.getUnmergedConfig());
                                }
                                if(z) {
                                    AndroidComposeViewAccessibilityDelegateCompat.x(this, this.t(v7), 0x800, 0, 8);
                                }
                            }
                        }
                        else {
                        label_282:
                            v33 = v1;
                            arr_v4 = arr_v1;
                            arr_v5 = arr_v;
                            arrayList3 = arrayList0;
                            v31 = v6;
                            v32 = v4;
                            v30 = v2;
                        }
                        v5 >>= 8;
                        arrayList0 = arrayList3;
                        v2 = v30;
                        arr_v1 = arr_v4;
                        arr_v = arr_v5;
                        v1 = v33;
                        v6 = v31 + 1;
                        v4 = v32;
                    }
                    v34 = v1;
                    arr_v6 = arr_v1;
                    arr_v7 = arr_v;
                    arrayList4 = arrayList0;
                    v35 = v2;
                    if(v4 != 8) {
                        break;
                    }
                }
                if(v35 == v34) {
                    break;
                }
                v2 = v35 + 1;
                arrayList0 = arrayList4;
                v1 = v34;
                arr_v1 = arr_v6;
                arr_v = arr_v7;
            }
        }
    }

    public final void B(LayoutNode layoutNode0, S s0) {
        if(!layoutNode0.isAttached()) {
            return;
        }
        if(this.d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode0)) {
            return;
        }
        if(!layoutNode0.getNodes$ui_release().has-H91voCI$ui_release(8)) {
            layoutNode0 = P.access$findClosestParentNode(layoutNode0, AndroidComposeViewAccessibilityDelegateCompat.sendSubtreeChangeAccessibilityEvents.semanticsNode.1.INSTANCE);
        }
        if(layoutNode0 != null) {
            o o0 = layoutNode0.getCollapsedSemantics$ui_release();
            if(o0 != null) {
                if(!o0.isMergingSemanticsOfDescendants()) {
                    LayoutNode layoutNode1 = P.access$findClosestParentNode(layoutNode0, AndroidComposeViewAccessibilityDelegateCompat.sendSubtreeChangeAccessibilityEvents.1.INSTANCE);
                    if(layoutNode1 != null) {
                        layoutNode0 = layoutNode1;
                    }
                }
                int v = layoutNode0.getSemanticsId();
                if(!s0.add(v)) {
                    return;
                }
                AndroidComposeViewAccessibilityDelegateCompat.x(this, this.t(v), 0x800, 1, 8);
            }
        }
    }

    public final void C(LayoutNode layoutNode0) {
        if(!layoutNode0.isAttached()) {
            return;
        }
        if(this.d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode0)) {
            return;
        }
        int v = layoutNode0.getSemanticsId();
        m m0 = (m)this.r.get(v);
        m m1 = (m)this.s.get(v);
        if(m0 == null && m1 == null) {
            return;
        }
        AccessibilityEvent accessibilityEvent0 = this.d(v, 0x1000);
        if(m0 != null) {
            accessibilityEvent0.setScrollX(((int)((Number)m0.getValue().invoke()).floatValue()));
            accessibilityEvent0.setMaxScrollX(((int)((Number)m0.getMaxValue().invoke()).floatValue()));
        }
        if(m1 != null) {
            accessibilityEvent0.setScrollY(((int)((Number)m1.getValue().invoke()).floatValue()));
            accessibilityEvent0.setMaxScrollY(((int)((Number)m1.getMaxValue().invoke()).floatValue()));
        }
        this.v(accessibilityEvent0);
    }

    public final boolean D(SemanticsNode semanticsNode0, int v, int v1, boolean z) {
        androidx.compose.ui.semantics.n n0 = androidx.compose.ui.semantics.n.INSTANCE;
        boolean z1 = false;
        if(semanticsNode0.getUnmergedConfig$ui_release().contains(n0.getSetSelection()) && P.access$enabled(semanticsNode0)) {
            q q0 = (q)((androidx.compose.ui.semantics.a)semanticsNode0.getUnmergedConfig$ui_release().get(n0.getSetSelection())).getAction();
            return q0 == null ? false : ((Boolean)q0.invoke(v, v1, Boolean.valueOf(z))).booleanValue();
        }
        if(v == v1 && v1 == this.v) {
            return false;
        }
        String s = AndroidComposeViewAccessibilityDelegateCompat.m(semanticsNode0);
        if(s == null) {
            return false;
        }
        if(v < 0 || v != v1 || v1 > s.length()) {
            v = -1;
        }
        this.v = v;
        if(s.length() > 0) {
            z1 = true;
        }
        int v2 = this.t(semanticsNode0.getId());
        Integer integer0 = null;
        Integer integer1 = z1 ? this.v : null;
        Integer integer2 = z1 ? this.v : null;
        if(z1) {
            integer0 = s.length();
        }
        this.v(this.e(v2, integer1, integer2, integer0, s));
        this.z(semanticsNode0.getId());
        return true;
    }

    public final ArrayList E(List list0, boolean z) {
        Q q0 = w.mutableIntObjectMapOf();
        ArrayList arrayList0 = new ArrayList();
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            this.f(((SemanticsNode)list0.get(v1)), arrayList0, q0);
        }
        ArrayList arrayList1 = new ArrayList();
        int v2 = kotlin.collections.h0.getLastIndex(arrayList0);
        if(v2 >= 0) {
            int v3 = 0;
            while(true) {
                SemanticsNode semanticsNode0 = (SemanticsNode)arrayList0.get(v3);
                if(v3 != 0) {
                    float f = semanticsNode0.getBoundsInWindow().getTop();
                    float f1 = semanticsNode0.getBoundsInWindow().getBottom();
                    boolean z1 = Float.compare(f, f1) >= 0;
                    int v4 = kotlin.collections.h0.getLastIndex(arrayList1);
                    if(v4 >= 0) {
                        int v5 = 0;
                        while(true) {
                            O.l l0 = (O.l)((Pair)arrayList1.get(v5)).getFirst();
                            if(!z1 && l0.getTop() < l0.getBottom() && Math.max(f, l0.getTop()) < Math.min(f1, l0.getBottom())) {
                                arrayList1.set(v5, new Pair(l0.intersect(0.0f, f, Infinityf, f1), ((Pair)arrayList1.get(v5)).getSecond()));
                                ((List)((Pair)arrayList1.get(v5)).getSecond()).add(semanticsNode0);
                                goto label_29;
                            }
                            if(v5 == v4) {
                                break;
                            }
                            ++v5;
                        }
                    }
                }
                arrayList1.add(new Pair(semanticsNode0.getBoundsInWindow(), kotlin.collections.h0.mutableListOf(new SemanticsNode[]{semanticsNode0})));
            label_29:
                if(v3 == v2) {
                    break;
                }
                ++v3;
            }
        }
        m0.sortWith(arrayList1, androidx.compose.ui.platform.L.INSTANCE);
        ArrayList arrayList2 = new ArrayList();
        int v6 = arrayList1.size();
        for(int v7 = 0; v7 < v6; ++v7) {
            Pair pair0 = (Pair)arrayList1.get(v7);
            List list1 = (List)pair0.getSecond();
            K k0 = z ? K.INSTANCE : I.INSTANCE;
            m0.sortWith(list1, new androidx.compose.ui.platform.O(new N(k0, LayoutNode.Companion.getZComparator$ui_release())));
            arrayList2.addAll(((Collection)pair0.getSecond()));
        }
        m0.sortWith(arrayList2, new androidx.compose.ui.platform.A(AndroidComposeViewAccessibilityDelegateCompat.sortByGeometryGroupings.2.INSTANCE));
        int v8 = 0;
        while(v8 <= kotlin.collections.h0.getLastIndex(arrayList2)) {
            List list2 = (List)q0.get(((SemanticsNode)arrayList2.get(v8)).getId());
            if(list2 == null) {
                ++v8;
            }
            else {
                if(this.o(((SemanticsNode)arrayList2.get(v8)))) {
                    ++v8;
                }
                else {
                    arrayList2.remove(v8);
                }
                arrayList2.addAll(v8, list2);
                v8 += list2.size();
            }
        }
        return arrayList2;
    }

    public static CharSequence F(CharSequence charSequence0) {
        int v = 100000;
        if(charSequence0 != null && charSequence0.length() != 0 && charSequence0.length() > 100000) {
            if(Character.isHighSurrogate(charSequence0.charAt(0x1869F)) && Character.isLowSurrogate(charSequence0.charAt(100000))) {
                v = 0x1869F;
            }
            charSequence0 = charSequence0.subSequence(0, v);
            A.checkNotNull(charSequence0, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        }
        return charSequence0;
    }

    public final void G() {
        String s2;
        S s0 = new S(0, 1, null);
        S s1 = this.C;
        int[] arr_v = s1.elements;
        long[] arr_v1 = s1.metadata;
        int v = arr_v1.length - 2;
        Q q0 = this.I;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v1[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) == 0x8080808080808080L) {
                    goto label_31;
                }
                int v3 = 8 - (~(v1 - v) >>> 0x1F);
                for(int v4 = 0; v4 < v3; ++v4) {
                    if((v2 & 0xFFL) < 0x80L) {
                        int v5 = arr_v[(v1 << 3) + v4];
                        o1 o10 = (o1)this.i().get(v5);
                        SemanticsNode semanticsNode0 = o10 == null ? null : o10.getSemanticsNode();
                        if(semanticsNode0 == null || !semanticsNode0.getUnmergedConfig$ui_release().contains(androidx.compose.ui.semantics.u.INSTANCE.getPaneTitle())) {
                            s0.add(v5);
                            n1 n10 = (n1)q0.get(v5);
                            if(n10 == null) {
                                s2 = null;
                            }
                            else {
                                o o0 = n10.getUnmergedConfig();
                                if(o0 != null) {
                                    s2 = (String)SemanticsConfigurationKt.getOrNull(o0, androidx.compose.ui.semantics.u.INSTANCE.getPaneTitle());
                                }
                            }
                            this.y(v5, 0x20, s2);
                        }
                    }
                    v2 >>= 8;
                }
                if(v3 == 8) {
                label_31:
                    if(v1 != v) {
                        ++v1;
                        continue;
                    }
                }
                goto label_34;
            }
        }
        else {
        label_34:
            s1.removeAll(s0);
            q0.clear();
            v v6 = this.i();
            int[] arr_v2 = v6.keys;
            Object[] arr_object = v6.values;
            long[] arr_v3 = v6.metadata;
            int v7 = arr_v3.length - 2;
            if(v7 >= 0) {
                int v8 = 0;
                while(true) {
                    long v9 = arr_v3[v8];
                    if((~v9 << 7 & v9 & 0x8080808080808080L) != 0x8080808080808080L) {
                        int v10 = 8 - (~(v8 - v7) >>> 0x1F);
                        for(int v11 = 0; v11 < v10; ++v11) {
                            if((v9 & 0xFFL) < 0x80L) {
                                int v12 = (v8 << 3) + v11;
                                int v13 = arr_v2[v12];
                                o1 o11 = (o1)arr_object[v12];
                                androidx.compose.ui.semantics.u u0 = androidx.compose.ui.semantics.u.INSTANCE;
                                if(o11.getSemanticsNode().getUnmergedConfig$ui_release().contains(u0.getPaneTitle()) && s1.add(v13)) {
                                    this.y(v13, 16, ((String)o11.getSemanticsNode().getUnmergedConfig$ui_release().get(u0.getPaneTitle())));
                                }
                                q0.set(v13, new n1(o11.getSemanticsNode(), this.i()));
                            }
                            v9 >>= 8;
                        }
                        if(v10 == 8) {
                            goto label_60;
                        }
                        break;
                    }
                label_60:
                    if(v8 == v7) {
                        break;
                    }
                    ++v8;
                }
            }
        }
        this.J = new n1(this.d.getSemanticsOwner().getUnmergedRootSemanticsNode(), this.i());
    }

    public final void a(int v, u u0, String s, Bundle bundle0) {
        o1 o10 = (o1)this.i().get(v);
        if(o10 != null) {
            SemanticsNode semanticsNode0 = o10.getSemanticsNode();
            if(semanticsNode0 != null) {
                String s1 = AndroidComposeViewAccessibilityDelegateCompat.m(semanticsNode0);
                if(A.areEqual(s, this.F)) {
                    int v1 = this.D.getOrDefault(v, -1);
                    if(v1 != -1) {
                        u0.getExtras().putInt(s, v1);
                    }
                }
                else if(A.areEqual(s, this.G)) {
                    int v2 = this.E.getOrDefault(v, -1);
                    if(v2 != -1) {
                        u0.getExtras().putInt(s, v2);
                    }
                }
                else {
                    if(semanticsNode0.getUnmergedConfig$ui_release().contains(androidx.compose.ui.semantics.n.INSTANCE.getGetTextLayoutResult()) && bundle0 != null && A.areEqual(s, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
                        int v3 = bundle0.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
                        int v4 = bundle0.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
                        if(v4 > 0 && v3 >= 0 && v3 < (s1 == null ? 0x7FFFFFFF : s1.length())) {
                            a0 a00 = p1.getTextLayoutResult(semanticsNode0.getUnmergedConfig$ui_release());
                            if(a00 == null) {
                                return;
                            }
                            ArrayList arrayList0 = new ArrayList();
                            for(int v5 = 0; v5 < v4; ++v5) {
                                int v6 = v3 + v5;
                                RectF rectF0 = null;
                                if(v6 >= a00.getLayoutInput().getText().length()) {
                                    arrayList0.add(null);
                                }
                                else {
                                    O.l l0 = a00.getBoundingBox(v6).translate-k-4lQ0M(semanticsNode0.getPositionInRoot-F1C5BW0());
                                    O.l l1 = semanticsNode0.getBoundsInRoot();
                                    O.l l2 = l0.overlaps(l1) ? l0.intersect(l1) : null;
                                    if(l2 != null) {
                                        long v7 = this.d.localToScreen-MK-Hz9U(j.Offset(l2.getLeft(), l2.getTop()));
                                        long v8 = this.d.localToScreen-MK-Hz9U(j.Offset(l2.getRight(), l2.getBottom()));
                                        rectF0 = new RectF(O.i.getX-impl(v7), O.i.getY-impl(v7), O.i.getX-impl(v8), O.i.getY-impl(v8));
                                    }
                                    arrayList0.add(rectF0);
                                }
                            }
                            u0.getExtras().putParcelableArray(s, ((Parcelable[])arrayList0.toArray(new RectF[0])));
                            return;
                        }
                        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
                        return;
                    }
                    androidx.compose.ui.semantics.u u1 = androidx.compose.ui.semantics.u.INSTANCE;
                    if(semanticsNode0.getUnmergedConfig$ui_release().contains(u1.getTestTag()) && bundle0 != null && A.areEqual(s, "androidx.compose.ui.semantics.testTag")) {
                        String s2 = (String)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u1.getTestTag());
                        if(s2 != null) {
                            u0.getExtras().putCharSequence(s, s2);
                        }
                    }
                    else if(A.areEqual(s, "androidx.compose.ui.semantics.id")) {
                        u0.getExtras().putInt(s, semanticsNode0.getId());
                    }
                }
            }
        }
    }

    public static final Rect access$boundsInScreen(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0, o1 o10) {
        return androidComposeViewAccessibilityDelegateCompat0.b(o10);
    }

    public static final u access$createNodeInfo(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0, int v) {
        int v13;
        SpannableString spannableString0;
        Lifecycle.State lifecycle$State0;
        AndroidComposeView androidComposeView0 = androidComposeViewAccessibilityDelegateCompat0.d;
        androidx.compose.ui.platform.w w0 = androidComposeView0.getViewTreeOwners();
        if(w0 == null) {
            lifecycle$State0 = null;
        }
        else {
            F f0 = w0.getLifecycleOwner();
            if(f0 == null) {
                lifecycle$State0 = null;
            }
            else {
                y y0 = f0.getLifecycle();
                lifecycle$State0 = y0 == null ? null : y0.getCurrentState();
            }
        }
        if(lifecycle$State0 != Lifecycle.State.DESTROYED) {
            u u0 = u.obtain();
            o1 o10 = (o1)androidComposeViewAccessibilityDelegateCompat0.i().get(v);
            if(o10 != null) {
                SemanticsNode semanticsNode0 = o10.getSemanticsNode();
                if(v == -1) {
                    ViewParent viewParent0 = androidComposeView0.getParentForAccessibility();
                    u0.setParent((viewParent0 instanceof View ? ((View)viewParent0) : null));
                    goto label_28;
                }
                SemanticsNode semanticsNode1 = semanticsNode0.getParent();
                Integer integer0 = semanticsNode1 == null ? null : semanticsNode1.getId();
                if(integer0 != null) {
                    int v1 = integer0.intValue();
                    if(v1 == androidComposeView0.getSemanticsOwner().getUnmergedRootSemanticsNode().getId()) {
                        v1 = -1;
                    }
                    u0.setParent(androidComposeView0, v1);
                label_28:
                    u0.setSource(androidComposeView0, v);
                    u0.setBoundsInScreen(androidComposeViewAccessibilityDelegateCompat0.b(o10));
                    u0.setClassName("android.view.View");
                    androidx.compose.ui.semantics.u u1 = androidx.compose.ui.semantics.u.INSTANCE;
                    if(semanticsNode0.getUnmergedConfig$ui_release().contains(u1.getEditableText())) {
                        u0.setClassName("android.widget.EditText");
                    }
                    if(semanticsNode0.getUnmergedConfig$ui_release().contains(u1.getText())) {
                        u0.setClassName("android.widget.TextView");
                    }
                    androidx.compose.ui.semantics.l l0 = (androidx.compose.ui.semantics.l)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u1.getRole());
                    if(l0 != null) {
                        l0.unbox-impl();
                        if(semanticsNode0.isFake$ui_release() || semanticsNode0.getReplacedChildren$ui_release().isEmpty()) {
                            androidx.compose.ui.semantics.k k0 = androidx.compose.ui.semantics.l.Companion;
                            if(androidx.compose.ui.semantics.l.equals-impl0(l0.unbox-impl(), k0.getTab-o7Vup1c())) {
                                u0.setRoleDescription(androidComposeView0.getContext().getResources().getString(androidx.compose.ui.C.tab));
                            }
                            else if(androidx.compose.ui.semantics.l.equals-impl0(l0.unbox-impl(), k0.getSwitch-o7Vup1c())) {
                                u0.setRoleDescription(androidComposeView0.getContext().getResources().getString(androidx.compose.ui.C.switch_role));
                            }
                            else {
                                String s = p1.toLegacyClassName-V4PA4sw(l0.unbox-impl());
                                if(!androidx.compose.ui.semantics.l.equals-impl0(l0.unbox-impl(), k0.getImage-o7Vup1c()) || semanticsNode0.isUnmergedLeafNode$ui_release() || semanticsNode0.getUnmergedConfig$ui_release().isMergingSemanticsOfDescendants()) {
                                    u0.setClassName(s);
                                }
                            }
                        }
                    }
                    u0.setPackageName(androidComposeView0.getContext().getPackageName());
                    u0.setImportantForAccessibility(p1.isImportantForAccessibility(semanticsNode0));
                    List list0 = semanticsNode0.getReplacedChildren$ui_release();
                    int v2 = list0.size();
                    for(int v3 = 0; v3 < v2; ++v3) {
                        SemanticsNode semanticsNode2 = (SemanticsNode)list0.get(v3);
                        if(androidComposeViewAccessibilityDelegateCompat0.i().contains(semanticsNode2.getId())) {
                            AndroidViewHolder androidViewHolder0 = (AndroidViewHolder)androidComposeView0.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(semanticsNode2.getLayoutNode$ui_release());
                            if(semanticsNode2.getId() != -1) {
                                if(androidViewHolder0 == null) {
                                    u0.addChild(androidComposeView0, semanticsNode2.getId());
                                }
                                else {
                                    u0.addChild(androidViewHolder0);
                                }
                            }
                        }
                    }
                    if(v == androidComposeViewAccessibilityDelegateCompat0.o) {
                        u0.setAccessibilityFocused(true);
                        u0.addAction(G0.m.ACTION_CLEAR_ACCESSIBILITY_FOCUS);
                    }
                    else {
                        u0.setAccessibilityFocused(false);
                        u0.addAction(G0.m.ACTION_ACCESSIBILITY_FOCUS);
                    }
                    i i0 = AndroidComposeViewAccessibilityDelegateCompat.l(semanticsNode0);
                    if(i0 == null) {
                        spannableString0 = null;
                    }
                    else {
                        s s1 = androidComposeView0.getFontFamilyResolver();
                        spannableString0 = (SpannableString)AndroidComposeViewAccessibilityDelegateCompat.F(androidx.compose.ui.text.platform.a.toAccessibilitySpannableString(i0, androidComposeView0.getDensity(), s1, androidComposeViewAccessibilityDelegateCompat0.H));
                    }
                    u0.setText(spannableString0);
                    androidx.compose.ui.semantics.u u2 = androidx.compose.ui.semantics.u.INSTANCE;
                    if(semanticsNode0.getUnmergedConfig$ui_release().contains(u2.getError())) {
                        u0.setContentInvalid(true);
                        u0.setError(((CharSequence)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u2.getError())));
                    }
                    u0.setStateDescription(androidComposeViewAccessibilityDelegateCompat0.k(semanticsNode0));
                    u0.setCheckable(AndroidComposeViewAccessibilityDelegateCompat.j(semanticsNode0));
                    ToggleableState toggleableState0 = (ToggleableState)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u2.getToggleableState());
                    if(toggleableState0 != null) {
                        if(toggleableState0 == ToggleableState.On) {
                            u0.setChecked(true);
                        }
                        else if(toggleableState0 == ToggleableState.Off) {
                            u0.setChecked(false);
                        }
                    }
                    Boolean boolean0 = (Boolean)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u2.getSelected());
                    if(boolean0 != null) {
                        boolean z = boolean0.booleanValue();
                        if((l0 == null ? false : androidx.compose.ui.semantics.l.equals-impl0(l0.unbox-impl(), androidx.compose.ui.semantics.l.Companion.getTab-o7Vup1c()))) {
                            u0.setSelected(z);
                        }
                        else {
                            u0.setChecked(z);
                        }
                    }
                    if(!semanticsNode0.getUnmergedConfig$ui_release().isMergingSemanticsOfDescendants() || semanticsNode0.getReplacedChildren$ui_release().isEmpty()) {
                        List list1 = (List)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u2.getContentDescription());
                        u0.setContentDescription((list1 == null ? null : ((String)s0.firstOrNull(list1))));
                    }
                    String s2 = (String)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u2.getTestTag());
                    if(s2 != null) {
                        for(SemanticsNode semanticsNode3 = semanticsNode0; true; semanticsNode3 = semanticsNode3.getParent()) {
                            boolean z1 = false;
                            if(semanticsNode3 == null) {
                                break;
                            }
                            androidx.compose.ui.semantics.v v4 = androidx.compose.ui.semantics.v.INSTANCE;
                            if(semanticsNode3.getUnmergedConfig$ui_release().contains(v4.getTestTagsAsResourceId())) {
                                z1 = ((Boolean)semanticsNode3.getUnmergedConfig$ui_release().get(v4.getTestTagsAsResourceId())).booleanValue();
                                break;
                            }
                        }
                        if(z1) {
                            u0.setViewIdResourceName(s2);
                        }
                    }
                    androidx.compose.ui.semantics.u u3 = androidx.compose.ui.semantics.u.INSTANCE;
                    if(((L)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u3.getHeading())) != null) {
                        u0.setHeading(true);
                    }
                    u0.setPassword(semanticsNode0.getUnmergedConfig$ui_release().contains(u3.getPassword()));
                    u0.setEditable(semanticsNode0.getUnmergedConfig$ui_release().contains(u3.getIsEditable()));
                    Integer integer1 = (Integer)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u3.getMaxTextLength());
                    u0.setMaxTextLength((integer1 == null ? -1 : ((int)integer1)));
                    u0.setEnabled(P.access$enabled(semanticsNode0));
                    u0.setFocusable(semanticsNode0.getUnmergedConfig$ui_release().contains(u3.getFocused()));
                    int v5 = 2;
                    if(u0.isFocusable()) {
                        u0.setFocused(((Boolean)semanticsNode0.getUnmergedConfig$ui_release().get(u3.getFocused())).booleanValue());
                        if(u0.isFocused()) {
                            u0.addAction(2);
                        }
                        else {
                            u0.addAction(1);
                        }
                    }
                    u0.setVisibleToUser(p1.isVisible(semanticsNode0));
                    androidx.compose.ui.semantics.h h0 = (androidx.compose.ui.semantics.h)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u3.getLiveRegion());
                    if(h0 != null) {
                        int v6 = h0.unbox-impl();
                        g g0 = androidx.compose.ui.semantics.h.Companion;
                        if(androidx.compose.ui.semantics.h.equals-impl0(v6, g0.getPolite-0phEisY())) {
                            v5 = 1;
                        }
                        else if(!androidx.compose.ui.semantics.h.equals-impl0(v6, g0.getAssertive-0phEisY())) {
                            v5 = 1;
                        }
                        u0.setLiveRegion(v5);
                    }
                    u0.setClickable(false);
                    androidx.compose.ui.semantics.n n0 = androidx.compose.ui.semantics.n.INSTANCE;
                    androidx.compose.ui.semantics.a a0 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getOnClick());
                    if(a0 != null) {
                        boolean z2 = A.areEqual(SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u3.getSelected()), Boolean.TRUE);
                        u0.setClickable(!(l0 == null ? false : androidx.compose.ui.semantics.l.equals-impl0(l0.unbox-impl(), androidx.compose.ui.semantics.l.Companion.getTab-o7Vup1c())) && !(l0 == null ? false : androidx.compose.ui.semantics.l.equals-impl0(l0.unbox-impl(), androidx.compose.ui.semantics.l.Companion.getRadioButton-o7Vup1c())) || !z2);
                        if(P.access$enabled(semanticsNode0) && u0.isClickable()) {
                            u0.addAction(new G0.m(16, a0.getLabel()));
                        }
                    }
                    u0.setLongClickable(false);
                    androidx.compose.ui.semantics.a a1 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getOnLongClick());
                    if(a1 != null) {
                        u0.setLongClickable(true);
                        if(P.access$enabled(semanticsNode0)) {
                            u0.addAction(new G0.m(0x20, a1.getLabel()));
                        }
                    }
                    androidx.compose.ui.semantics.a a2 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getCopyText());
                    if(a2 != null) {
                        u0.addAction(new G0.m(0x4000, a2.getLabel()));
                    }
                    if(P.access$enabled(semanticsNode0)) {
                        androidx.compose.ui.semantics.a a3 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getSetText());
                        if(a3 != null) {
                            u0.addAction(new G0.m(0x200000, a3.getLabel()));
                        }
                        androidx.compose.ui.semantics.a a4 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getOnImeAction());
                        if(a4 != null) {
                            u0.addAction(new G0.m(0x1020054, a4.getLabel()));
                        }
                        androidx.compose.ui.semantics.a a5 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getCutText());
                        if(a5 != null) {
                            u0.addAction(new G0.m(0x10000, a5.getLabel()));
                        }
                        androidx.compose.ui.semantics.a a6 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getPasteText());
                        if(a6 != null && u0.isFocused() && androidComposeView0.getClipboardManager().hasText()) {
                            u0.addAction(new G0.m(0x8000, a6.getLabel()));
                        }
                    }
                    String s3 = AndroidComposeViewAccessibilityDelegateCompat.m(semanticsNode0);
                    if(s3 != null && s3.length() != 0) {
                        u0.setTextSelection(androidComposeViewAccessibilityDelegateCompat0.h(semanticsNode0), androidComposeViewAccessibilityDelegateCompat0.g(semanticsNode0));
                        androidx.compose.ui.semantics.a a7 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getSetSelection());
                        u0.addAction(new G0.m(0x20000, (a7 == null ? null : a7.getLabel())));
                        u0.addAction(0x100);
                        u0.addAction(0x200);
                        u0.setMovementGranularities(11);
                        Collection collection0 = (List)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u3.getContentDescription());
                        if((collection0 == null || collection0.isEmpty()) && semanticsNode0.getUnmergedConfig$ui_release().contains(n0.getGetTextLayoutResult()) && !P.access$excludeLineAndPageGranularities(semanticsNode0)) {
                            u0.setMovementGranularities(u0.getMovementGranularities() | 20);
                        }
                    }
                    int v7 = Build.VERSION.SDK_INT;
                    ArrayList arrayList0 = new ArrayList();
                    arrayList0.add("androidx.compose.ui.semantics.id");
                    CharSequence charSequence0 = u0.getText();
                    if(charSequence0 != null && charSequence0.length() != 0 && semanticsNode0.getUnmergedConfig$ui_release().contains(n0.getGetTextLayoutResult())) {
                        arrayList0.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if(semanticsNode0.getUnmergedConfig$ui_release().contains(u3.getTestTag())) {
                        arrayList0.add("androidx.compose.ui.semantics.testTag");
                    }
                    u0.setAvailableExtraData(arrayList0);
                    androidx.compose.ui.semantics.j j0 = (androidx.compose.ui.semantics.j)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u3.getProgressBarRangeInfo());
                    if(j0 != null) {
                        if(semanticsNode0.getUnmergedConfig$ui_release().contains(n0.getSetProgress())) {
                            u0.setClassName("android.widget.SeekBar");
                        }
                        else {
                            u0.setClassName("android.widget.ProgressBar");
                        }
                        if(j0 != androidx.compose.ui.semantics.j.Companion.getIndeterminate()) {
                            u0.setRangeInfo(G0.s.obtain(1, ((Number)j0.getRange().getStart()).floatValue(), ((Number)j0.getRange().getEndInclusive()).floatValue(), j0.getCurrent()));
                        }
                        if(semanticsNode0.getUnmergedConfig$ui_release().contains(n0.getSetProgress()) && P.access$enabled(semanticsNode0)) {
                            if(j0.getCurrent() < Z7.B.coerceAtLeast(((Number)j0.getRange().getEndInclusive()).floatValue(), ((Number)j0.getRange().getStart()).floatValue())) {
                                u0.addAction(G0.m.ACTION_SCROLL_FORWARD);
                            }
                            if(j0.getCurrent() > Z7.B.coerceAtMost(((Number)j0.getRange().getStart()).floatValue(), ((Number)j0.getRange().getEndInclusive()).floatValue())) {
                                u0.addAction(G0.m.ACTION_SCROLL_BACKWARD);
                            }
                        }
                    }
                    E.addSetProgressAction(u0, semanticsNode0);
                    CollectionInfo_androidKt.setCollectionInfo(semanticsNode0, u0);
                    CollectionInfo_androidKt.setCollectionItemInfo(semanticsNode0, u0);
                    m m0 = (m)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u3.getHorizontalScrollAxisRange());
                    androidx.compose.ui.semantics.a a8 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getScrollBy());
                    if(m0 != null && a8 != null) {
                        if(!CollectionInfo_androidKt.hasCollectionInfo(semanticsNode0)) {
                            u0.setClassName("android.widget.HorizontalScrollView");
                        }
                        if(((Number)m0.getMaxValue().invoke()).floatValue() > 0.0f) {
                            u0.setScrollable(true);
                        }
                        if(P.access$enabled(semanticsNode0)) {
                            if(AndroidComposeViewAccessibilityDelegateCompat.s(m0)) {
                                u0.addAction(G0.m.ACTION_SCROLL_FORWARD);
                                u0.addAction((P.access$isRtl(semanticsNode0) ? G0.m.ACTION_SCROLL_LEFT : G0.m.ACTION_SCROLL_RIGHT));
                            }
                            if(AndroidComposeViewAccessibilityDelegateCompat.r(m0)) {
                                u0.addAction(G0.m.ACTION_SCROLL_BACKWARD);
                                u0.addAction((P.access$isRtl(semanticsNode0) ? G0.m.ACTION_SCROLL_RIGHT : G0.m.ACTION_SCROLL_LEFT));
                            }
                        }
                    }
                    m m1 = (m)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u3.getVerticalScrollAxisRange());
                    if(m1 != null && a8 != null) {
                        if(!CollectionInfo_androidKt.hasCollectionInfo(semanticsNode0)) {
                            u0.setClassName("android.widget.ScrollView");
                        }
                        if(((Number)m1.getMaxValue().invoke()).floatValue() > 0.0f) {
                            u0.setScrollable(true);
                        }
                        if(P.access$enabled(semanticsNode0)) {
                            if(AndroidComposeViewAccessibilityDelegateCompat.s(m1)) {
                                u0.addAction(G0.m.ACTION_SCROLL_FORWARD);
                                u0.addAction(G0.m.ACTION_SCROLL_DOWN);
                            }
                            if(AndroidComposeViewAccessibilityDelegateCompat.r(m1)) {
                                u0.addAction(G0.m.ACTION_SCROLL_BACKWARD);
                                u0.addAction(G0.m.ACTION_SCROLL_UP);
                            }
                        }
                    }
                    if(v7 >= 29) {
                        androidx.compose.ui.platform.F.addPageActions(u0, semanticsNode0);
                    }
                    u0.setPaneTitle(((CharSequence)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u3.getPaneTitle())));
                    if(P.access$enabled(semanticsNode0)) {
                        androidx.compose.ui.semantics.a a9 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getExpand());
                        if(a9 != null) {
                            u0.addAction(new G0.m(0x40000, a9.getLabel()));
                        }
                        androidx.compose.ui.semantics.a a10 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getCollapse());
                        if(a10 != null) {
                            u0.addAction(new G0.m(0x80000, a10.getLabel()));
                        }
                        androidx.compose.ui.semantics.a a11 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getDismiss());
                        if(a11 != null) {
                            u0.addAction(new G0.m(0x100000, a11.getLabel()));
                        }
                        if(semanticsNode0.getUnmergedConfig$ui_release().contains(n0.getCustomActions())) {
                            List list2 = (List)semanticsNode0.getUnmergedConfig$ui_release().get(n0.getCustomActions());
                            t t0 = AndroidComposeViewAccessibilityDelegateCompat.O;
                            if(list2.size() >= t0.getSize()) {
                                throw new IllegalStateException("Can\'t have more than " + t0.getSize() + " custom actions for one widget");
                            }
                            A0 a00 = new A0(0, 1, null);
                            Y y1 = r0.mutableObjectIntMapOf();
                            A0 a01 = androidComposeViewAccessibilityDelegateCompat0.u;
                            if(a01.containsKey(v)) {
                                Y y2 = (Y)a01.get(v);
                                androidx.collection.P p0 = new androidx.collection.P(0, 1, null);
                                int[] arr_v = t0.content;
                                int v8 = t0._size;
                                for(int v9 = 0; v9 < v8; ++v9) {
                                    p0.add(arr_v[v9]);
                                }
                                ArrayList arrayList1 = new ArrayList();
                                int v10 = list2.size();
                                int v11 = 0;
                                while(v11 < v10) {
                                    e e0 = (e)list2.get(v11);
                                    A.checkNotNull(y2);
                                    if(y2.contains(e0.getLabel())) {
                                        int v12 = y2.get(e0.getLabel());
                                        v13 = v10;
                                        a00.put(v12, e0.getLabel());
                                        y1.set(e0.getLabel(), v12);
                                        p0.remove(v12);
                                        u0.addAction(new G0.m(v12, e0.getLabel()));
                                    }
                                    else {
                                        v13 = v10;
                                        arrayList1.add(e0);
                                    }
                                    ++v11;
                                    v10 = v13;
                                }
                                int v14 = arrayList1.size();
                                for(int v15 = 0; v15 < v14; ++v15) {
                                    e e1 = (e)arrayList1.get(v15);
                                    int v16 = p0.get(v15);
                                    a00.put(v16, e1.getLabel());
                                    y1.set(e1.getLabel(), v16);
                                    u0.addAction(new G0.m(v16, e1.getLabel()));
                                }
                            }
                            else {
                                int v17 = list2.size();
                                for(int v18 = 0; v18 < v17; ++v18) {
                                    e e2 = (e)list2.get(v18);
                                    int v19 = t0.get(v18);
                                    a00.put(v19, e2.getLabel());
                                    y1.set(e2.getLabel(), v19);
                                    u0.addAction(new G0.m(v19, e2.getLabel()));
                                }
                            }
                            androidComposeViewAccessibilityDelegateCompat0.t.put(v, a00);
                            a01.put(v, y1);
                        }
                    }
                    u0.setScreenReaderFocusable(androidComposeViewAccessibilityDelegateCompat0.o(semanticsNode0));
                    int v20 = androidComposeViewAccessibilityDelegateCompat0.D.getOrDefault(v, -1);
                    if(v20 != -1) {
                        View view0 = p1.semanticsIdToView(androidComposeView0.getAndroidViewsHandler$ui_release(), v20);
                        if(view0 == null) {
                            u0.setTraversalBefore(androidComposeView0, v20);
                        }
                        else {
                            u0.setTraversalBefore(view0);
                        }
                        androidComposeViewAccessibilityDelegateCompat0.a(v, u0, androidComposeViewAccessibilityDelegateCompat0.F, null);
                    }
                    int v21 = androidComposeViewAccessibilityDelegateCompat0.E.getOrDefault(v, -1);
                    if(v21 != -1) {
                        View view1 = p1.semanticsIdToView(androidComposeView0.getAndroidViewsHandler$ui_release(), v21);
                        if(view1 != null) {
                            u0.setTraversalAfter(view1);
                            androidComposeViewAccessibilityDelegateCompat0.a(v, u0, androidComposeViewAccessibilityDelegateCompat0.G, null);
                        }
                    }
                    return u0;
                }
                W.a.throwIllegalStateExceptionForNullCheck(("semanticsNode " + v + " has null parent"));
                throw new KotlinNothingValueException();
            }
        }
        return null;
    }

    public static final v access$getCurrentSemanticsNodes(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0) {
        return androidComposeViewAccessibilityDelegateCompat0.i();
    }

    public static final u access$getCurrentlyFocusedANI$p(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0) {
        return androidComposeViewAccessibilityDelegateCompat0.p;
    }

    public static final Q access$getPendingHorizontalScrollEvents$p(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0) {
        return androidComposeViewAccessibilityDelegateCompat0.r;
    }

    public static final Q access$getPendingVerticalScrollEvents$p(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0) {
        return androidComposeViewAccessibilityDelegateCompat0.s;
    }

    public static final void access$notifySubtreeAccessibilityStateChangedIfNeeded(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0, LayoutNode layoutNode0) {
        androidComposeViewAccessibilityDelegateCompat0.p(layoutNode0);
    }

    public static final boolean access$performActionHelper(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0, int v, int v1, Bundle bundle0) {
        int v13;
        int v12;
        d d0;
        androidx.compose.ui.semantics.a a29;
        int v6;
        float f3;
        Boolean boolean0;
        o1 o10 = (o1)androidComposeViewAccessibilityDelegateCompat0.i().get(v);
        if(o10 != null) {
            SemanticsNode semanticsNode0 = o10.getSemanticsNode();
            if(semanticsNode0 != null) {
                int v2 = -1;
                String s = null;
                AndroidComposeView androidComposeView0 = androidComposeViewAccessibilityDelegateCompat0.d;
                switch(v1) {
                    case 0x40: {
                        if(androidComposeViewAccessibilityDelegateCompat0.h || androidComposeViewAccessibilityDelegateCompat0.g.isEnabled() && androidComposeViewAccessibilityDelegateCompat0.g.isTouchExplorationEnabled()) {
                            int v14 = androidComposeViewAccessibilityDelegateCompat0.o;
                            if(v14 != v) {
                                if(v14 != 0x80000000) {
                                    AndroidComposeViewAccessibilityDelegateCompat.x(androidComposeViewAccessibilityDelegateCompat0, v14, 0x10000, null, 12);
                                }
                                androidComposeViewAccessibilityDelegateCompat0.o = v;
                                androidComposeView0.invalidate();
                                AndroidComposeViewAccessibilityDelegateCompat.x(androidComposeViewAccessibilityDelegateCompat0, v, 0x8000, null, 12);
                                return true;
                            }
                        }
                        break;
                    }
                    case 0x80: {
                        if(androidComposeViewAccessibilityDelegateCompat0.o == v) {
                            androidComposeViewAccessibilityDelegateCompat0.o = 0x80000000;
                            androidComposeViewAccessibilityDelegateCompat0.p = null;
                            androidComposeView0.invalidate();
                            AndroidComposeViewAccessibilityDelegateCompat.x(androidComposeViewAccessibilityDelegateCompat0, v, 0x10000, null, 12);
                            return true;
                        }
                        break;
                    }
                    default: {
                        if(v1 != 0x100 && v1 != 0x200) {
                            switch(v1) {
                                case 0x4000: {
                                    androidx.compose.ui.semantics.a a35 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getCopyText());
                                    if(a35 == null) {
                                        return false;
                                    }
                                    U7.a a36 = (U7.a)a35.getAction();
                                    return a36 == null ? false : ((Boolean)a36.invoke()).booleanValue();
                                }
                                case 0x20000: {
                                    int v3 = bundle0 == null ? -1 : bundle0.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1);
                                    if(bundle0 != null) {
                                        v2 = bundle0.getInt("ACTION_ARGUMENT_SELECTION_END_INT", -1);
                                    }
                                    boolean z = androidComposeViewAccessibilityDelegateCompat0.D(semanticsNode0, v3, v2, false);
                                    if(z) {
                                        AndroidComposeViewAccessibilityDelegateCompat.x(androidComposeViewAccessibilityDelegateCompat0, androidComposeViewAccessibilityDelegateCompat0.t(semanticsNode0.getId()), 0, null, 12);
                                    }
                                    return z;
                                label_18:
                                    if(!P.access$enabled(semanticsNode0)) {
                                        return false;
                                    }
                                    switch(v1) {
                                        case 1: {
                                            androidx.compose.ui.semantics.a a33 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getRequestFocus());
                                            if(a33 == null) {
                                                return false;
                                            }
                                            U7.a a34 = (U7.a)a33.getAction();
                                            return a34 == null ? false : ((Boolean)a34.invoke()).booleanValue();
                                        }
                                        case 2: {
                                            if(!A.areEqual(SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.u.INSTANCE.getFocused()), Boolean.TRUE)) {
                                                return false;
                                            }
                                            ((FocusOwnerImpl)androidComposeView0.getFocusOwner()).clearFocus-I7lrPNg(false, true, true, androidx.compose.ui.focus.e.Companion.getExit-dhqQ-8s());
                                            return true;
                                        }
                                        default: {
                                            float f = 0.0f;
                                            switch(v1) {
                                                case 16: {
                                                    androidx.compose.ui.semantics.a a0 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getOnClick());
                                                    if(a0 == null) {
                                                        boolean0 = null;
                                                    }
                                                    else {
                                                        U7.a a1 = (U7.a)a0.getAction();
                                                        boolean0 = a1 == null ? null : ((Boolean)a1.invoke());
                                                    }
                                                    AndroidComposeViewAccessibilityDelegateCompat.x(androidComposeViewAccessibilityDelegateCompat0, v, 1, null, 12);
                                                    return boolean0 == null ? false : boolean0.booleanValue();
                                                label_34:
                                                    if(v1 != 0x1020038 && v1 != 0x1020039 && v1 != 0x102003A && v1 != 0x102003B) {
                                                        switch(v1) {
                                                            case 0x1020046: {
                                                                androidx.compose.ui.semantics.a a2 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getPageUp());
                                                                if(a2 == null) {
                                                                    return false;
                                                                }
                                                                U7.a a3 = (U7.a)a2.getAction();
                                                                return a3 == null ? false : ((Boolean)a3.invoke()).booleanValue();
                                                            }
                                                            case 0x1020047: {
                                                                androidx.compose.ui.semantics.a a4 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getPageDown());
                                                                if(a4 == null) {
                                                                    return false;
                                                                }
                                                                U7.a a5 = (U7.a)a4.getAction();
                                                                return a5 == null ? false : ((Boolean)a5.invoke()).booleanValue();
                                                            }
                                                            case 0x1020048: {
                                                                androidx.compose.ui.semantics.a a6 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getPageLeft());
                                                                if(a6 == null) {
                                                                    return false;
                                                                }
                                                                U7.a a7 = (U7.a)a6.getAction();
                                                                return a7 == null ? false : ((Boolean)a7.invoke()).booleanValue();
                                                            }
                                                            case 0x1020049: {
                                                                androidx.compose.ui.semantics.a a8 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getPageRight());
                                                                if(a8 == null) {
                                                                    return false;
                                                                }
                                                                U7.a a9 = (U7.a)a8.getAction();
                                                                return a9 == null ? false : ((Boolean)a9.invoke()).booleanValue();
                                                            }
                                                            default: {
                                                                A0 a00 = (A0)androidComposeViewAccessibilityDelegateCompat0.t.get(v);
                                                                if(a00 == null) {
                                                                    return false;
                                                                }
                                                                CharSequence charSequence0 = (CharSequence)a00.get(v1);
                                                                if(charSequence0 == null) {
                                                                    return false;
                                                                }
                                                                List list0 = (List)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getCustomActions());
                                                                if(list0 == null) {
                                                                    return false;
                                                                }
                                                                int v4 = list0.size();
                                                                for(int v5 = 0; v5 < v4; ++v5) {
                                                                    e e0 = (e)list0.get(v5);
                                                                    if(A.areEqual(e0.getLabel(), charSequence0)) {
                                                                        return ((Boolean)e0.getAction().invoke()).booleanValue();
                                                                    }
                                                                }
                                                                return false;
                                                            }
                                                        }
                                                    }
                                                    goto label_71;
                                                }
                                                case 0x20: {
                                                    androidx.compose.ui.semantics.a a10 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getOnLongClick());
                                                    if(a10 == null) {
                                                        return false;
                                                    }
                                                    U7.a a11 = (U7.a)a10.getAction();
                                                    return a11 == null ? false : ((Boolean)a11.invoke()).booleanValue();
                                                }
                                                case 0x1000: 
                                                case 0x2000: {
                                                label_71:
                                                    if(v1 == 0x1000 || v1 == 0x2000) {
                                                        androidx.compose.ui.semantics.j j0 = (androidx.compose.ui.semantics.j)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.u.INSTANCE.getProgressBarRangeInfo());
                                                        androidx.compose.ui.semantics.a a12 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getSetProgress());
                                                        if(j0 != null && a12 != null) {
                                                            float f1 = Z7.B.coerceAtLeast(((Number)j0.getRange().getEndInclusive()).floatValue(), ((Number)j0.getRange().getStart()).floatValue());
                                                            float f2 = Z7.B.coerceAtMost(((Number)j0.getRange().getStart()).floatValue(), ((Number)j0.getRange().getEndInclusive()).floatValue());
                                                            if(j0.getSteps() > 0) {
                                                                f3 = f1 - f2;
                                                                v6 = j0.getSteps() + 1;
                                                            }
                                                            else {
                                                                f3 = f1 - f2;
                                                                v6 = 20;
                                                            }
                                                            float f4 = f3 / ((float)v6);
                                                            if(v1 == 0x2000) {
                                                                f4 = -f4;
                                                            }
                                                            l l0 = (l)a12.getAction();
                                                            return l0 == null ? false : ((Boolean)l0.invoke(((float)(j0.getCurrent() + f4)))).booleanValue();
                                                        }
                                                    }
                                                    long v7 = androidx.compose.ui.layout.O.boundsInParent(((LayoutNode)semanticsNode0.getLayoutInfo()).getCoordinates()).getSize-NH-jbRc();
                                                    Float float0 = p1.getScrollViewportLength(semanticsNode0.getUnmergedConfig$ui_release());
                                                    androidx.compose.ui.semantics.n n0 = androidx.compose.ui.semantics.n.INSTANCE;
                                                    androidx.compose.ui.semantics.a a13 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getScrollBy());
                                                    if(a13 == null) {
                                                        return false;
                                                    }
                                                    androidx.compose.ui.semantics.u u0 = androidx.compose.ui.semantics.u.INSTANCE;
                                                    m m0 = (m)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u0.getHorizontalScrollAxisRange());
                                                    if(m0 != null && (v1 == 0x1020039 || v1 == 0x102003B || v1 == 0x1000 || v1 == 0x2000)) {
                                                        float f5 = float0 == null ? r.getWidth-impl(v7) : ((float)float0);
                                                        if(v1 == 0x1020039 || v1 == 0x2000) {
                                                            f5 = -f5;
                                                        }
                                                        if(m0.getReverseScrolling()) {
                                                            f5 = -f5;
                                                        }
                                                        if(P.access$isRtl(semanticsNode0) && (v1 == 0x1020039 || v1 == 0x102003B)) {
                                                            f5 = -f5;
                                                        }
                                                        if(AndroidComposeViewAccessibilityDelegateCompat.q(m0, f5)) {
                                                            if(!semanticsNode0.getUnmergedConfig$ui_release().contains(n0.getPageLeft()) && !semanticsNode0.getUnmergedConfig$ui_release().contains(n0.getPageRight())) {
                                                                p p0 = (p)a13.getAction();
                                                                return p0 == null ? false : ((Boolean)p0.invoke(f5, 0.0f)).booleanValue();
                                                            }
                                                            androidx.compose.ui.semantics.a a14 = f5 > 0.0f ? ((androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getPageRight())) : ((androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getPageLeft()));
                                                            if(a14 == null) {
                                                                return false;
                                                            }
                                                            U7.a a15 = (U7.a)a14.getAction();
                                                            return a15 == null ? false : ((Boolean)a15.invoke()).booleanValue();
                                                        }
                                                    }
                                                    m m1 = (m)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u0.getVerticalScrollAxisRange());
                                                    if(m1 == null || v1 != 0x1020038 && v1 != 0x102003A && v1 != 0x1000 && v1 != 0x2000) {
                                                        return false;
                                                    }
                                                    float f6 = float0 == null ? r.getHeight-impl(v7) : ((float)float0);
                                                    if(v1 == 0x1020038 || v1 == 0x2000) {
                                                        f6 = -f6;
                                                    }
                                                    if(m1.getReverseScrolling()) {
                                                        f6 = -f6;
                                                    }
                                                    if(!AndroidComposeViewAccessibilityDelegateCompat.q(m1, f6)) {
                                                        return false;
                                                    }
                                                    if(!semanticsNode0.getUnmergedConfig$ui_release().contains(n0.getPageUp()) && !semanticsNode0.getUnmergedConfig$ui_release().contains(n0.getPageDown())) {
                                                        p p1 = (p)a13.getAction();
                                                        return p1 == null ? false : ((Boolean)p1.invoke(0.0f, f6)).booleanValue();
                                                    }
                                                    androidx.compose.ui.semantics.a a16 = f6 > 0.0f ? ((androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getPageDown())) : ((androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), n0.getPageUp()));
                                                    if(a16 == null) {
                                                        return false;
                                                    }
                                                    U7.a a17 = (U7.a)a16.getAction();
                                                    return a17 == null ? false : ((Boolean)a17.invoke()).booleanValue();
                                                }
                                                case 0x8000: {
                                                    androidx.compose.ui.semantics.a a18 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getPasteText());
                                                    if(a18 == null) {
                                                        return false;
                                                    }
                                                    U7.a a19 = (U7.a)a18.getAction();
                                                    return a19 == null ? false : ((Boolean)a19.invoke()).booleanValue();
                                                }
                                                case 0x10000: {
                                                    androidx.compose.ui.semantics.a a20 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getCutText());
                                                    if(a20 == null) {
                                                        return false;
                                                    }
                                                    U7.a a21 = (U7.a)a20.getAction();
                                                    return a21 == null ? false : ((Boolean)a21.invoke()).booleanValue();
                                                }
                                                case 0x40000: {
                                                    androidx.compose.ui.semantics.a a22 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getExpand());
                                                    if(a22 == null) {
                                                        return false;
                                                    }
                                                    U7.a a23 = (U7.a)a22.getAction();
                                                    return a23 == null ? false : ((Boolean)a23.invoke()).booleanValue();
                                                }
                                                case 0x80000: {
                                                    androidx.compose.ui.semantics.a a24 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getCollapse());
                                                    if(a24 == null) {
                                                        return false;
                                                    }
                                                    U7.a a25 = (U7.a)a24.getAction();
                                                    return a25 == null ? false : ((Boolean)a25.invoke()).booleanValue();
                                                }
                                                case 0x100000: {
                                                    androidx.compose.ui.semantics.a a26 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getDismiss());
                                                    if(a26 == null) {
                                                        return false;
                                                    }
                                                    U7.a a27 = (U7.a)a26.getAction();
                                                    return a27 == null ? false : ((Boolean)a27.invoke()).booleanValue();
                                                }
                                                case 0x200000: {
                                                    if(bundle0 != null) {
                                                        s = bundle0.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                                                    }
                                                    androidx.compose.ui.semantics.a a28 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getSetText());
                                                    if(a28 == null) {
                                                        return false;
                                                    }
                                                    l l1 = (l)a28.getAction();
                                                    if(l1 == null) {
                                                        return false;
                                                    }
                                                    if(s == null) {
                                                        s = "";
                                                    }
                                                    return ((Boolean)l1.invoke(new i(s, null, null, 6, null))).booleanValue();
                                                }
                                                case 0x1020036: {
                                                    SemanticsNode semanticsNode1 = semanticsNode0.getParent();
                                                    if(semanticsNode1 != null) {
                                                        o o0 = semanticsNode1.getUnmergedConfig$ui_release();
                                                        if(o0 != null) {
                                                            a29 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(o0, androidx.compose.ui.semantics.n.INSTANCE.getScrollBy());
                                                            goto label_162;
                                                        }
                                                    }
                                                alab1:
                                                    while(true) {
                                                        while(true) {
                                                            a29 = null;
                                                        label_162:
                                                            if(semanticsNode1 == null || a29 != null) {
                                                                break alab1;
                                                            }
                                                            semanticsNode1 = semanticsNode1.getParent();
                                                            if(semanticsNode1 == null) {
                                                                break;
                                                            }
                                                            o o1 = semanticsNode1.getUnmergedConfig$ui_release();
                                                            if(o1 == null) {
                                                                break;
                                                            }
                                                            a29 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(o1, androidx.compose.ui.semantics.n.INSTANCE.getScrollBy());
                                                            goto label_162;
                                                        }
                                                    }
                                                    if(semanticsNode1 == null) {
                                                        return false;
                                                    }
                                                    O.l l2 = androidx.compose.ui.layout.O.boundsInParent(((LayoutNode)semanticsNode1.getLayoutInfo()).getCoordinates());
                                                    androidx.compose.ui.layout.N n1 = ((LayoutNode)semanticsNode1.getLayoutInfo()).getCoordinates().getParentLayoutCoordinates();
                                                    O.l l3 = l2.translate-k-4lQ0M((n1 == null ? O.i.Companion.getZero-F1C5BW0() : androidx.compose.ui.layout.O.positionInRoot(n1)));
                                                    O.l l4 = O.m.Rect-tz77jQw(semanticsNode0.getPositionInRoot-F1C5BW0(), g0.B.toSize-ozmzZPI(semanticsNode0.getSize-YbymL2g()));
                                                    m m2 = (m)SemanticsConfigurationKt.getOrNull(semanticsNode1.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.u.INSTANCE.getHorizontalScrollAxisRange());
                                                    m m3 = (m)SemanticsConfigurationKt.getOrNull(semanticsNode1.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.u.INSTANCE.getVerticalScrollAxisRange());
                                                    float f7 = l4.getLeft() - l3.getLeft();
                                                    float f8 = l4.getRight() - l3.getRight();
                                                    if(Math.signum(f7) != Math.signum(f8)) {
                                                        f7 = 0.0f;
                                                    }
                                                    else if(Math.abs(f7) >= Math.abs(f8)) {
                                                        f7 = f8;
                                                    }
                                                    if(m2 != null && m2.getReverseScrolling()) {
                                                        f7 = -f7;
                                                    }
                                                    if(P.access$isRtl(semanticsNode0)) {
                                                        f7 = -f7;
                                                    }
                                                    float f9 = l4.getTop() - l3.getTop();
                                                    float f10 = l4.getBottom() - l3.getBottom();
                                                    if(Math.signum(f9) == Math.signum(f10)) {
                                                        f = Math.abs(f9) < Math.abs(f10) ? f9 : f10;
                                                    }
                                                    if(m3 != null && m3.getReverseScrolling()) {
                                                        f = -f;
                                                    }
                                                    if(a29 == null) {
                                                        return false;
                                                    }
                                                    p p2 = (p)a29.getAction();
                                                    return p2 == null ? false : ((Boolean)p2.invoke(f7, f)).booleanValue();
                                                }
                                                case 0x102003D: {
                                                    if(bundle0 == null || !bundle0.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                                                        return false;
                                                    }
                                                    androidx.compose.ui.semantics.a a30 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getSetProgress());
                                                    if(a30 == null) {
                                                        return false;
                                                    }
                                                    l l5 = (l)a30.getAction();
                                                    return l5 == null ? false : ((Boolean)l5.invoke(bundle0.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))).booleanValue();
                                                }
                                                case 0x1020054: {
                                                    androidx.compose.ui.semantics.a a31 = (androidx.compose.ui.semantics.a)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.n.INSTANCE.getOnImeAction());
                                                    if(a31 == null) {
                                                        return false;
                                                    }
                                                    U7.a a32 = (U7.a)a31.getAction();
                                                    return a32 == null ? false : ((Boolean)a32.invoke()).booleanValue();
                                                }
                                                default: {
                                                    goto label_34;
                                                }
                                            }
                                        }
                                    }
                                }
                                default: {
                                    goto label_18;
                                }
                            }
                        }
                        if(bundle0 != null) {
                            int v8 = bundle0.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                            boolean z1 = bundle0.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                            if(androidComposeViewAccessibilityDelegateCompat0.w == null || semanticsNode0.getId() != ((int)androidComposeViewAccessibilityDelegateCompat0.w)) {
                                androidComposeViewAccessibilityDelegateCompat0.v = -1;
                                androidComposeViewAccessibilityDelegateCompat0.w = semanticsNode0.getId();
                            }
                            String s1 = AndroidComposeViewAccessibilityDelegateCompat.m(semanticsNode0);
                            if(s1 != null && s1.length() != 0) {
                                String s2 = AndroidComposeViewAccessibilityDelegateCompat.m(semanticsNode0);
                                if(s2 != null && s2.length() != 0) {
                                    switch(v8) {
                                        case 1: {
                                            Configuration configuration0 = androidComposeView0.getContext().getResources().getConfiguration();
                                            d0 = d.Companion.getInstance(configuration0.locale);
                                            d0.initialize(s2);
                                            goto label_245;
                                        }
                                        case 2: {
                                            Configuration configuration1 = androidComposeView0.getContext().getResources().getConfiguration();
                                            d0 = androidx.compose.ui.platform.m.Companion.getInstance(configuration1.locale);
                                            ((androidx.compose.ui.platform.m)d0).initialize(s2);
                                            goto label_245;
                                        }
                                        case 8: {
                                            d0 = androidx.compose.ui.platform.j.Companion.getInstance();
                                            d0.initialize(s2);
                                            s = d0;
                                            break;
                                        }
                                        case 4: 
                                        case 16: {
                                            if(semanticsNode0.getUnmergedConfig$ui_release().contains(androidx.compose.ui.semantics.n.INSTANCE.getGetTextLayoutResult())) {
                                                a0 a01 = p1.getTextLayoutResult(semanticsNode0.getUnmergedConfig$ui_release());
                                                if(a01 != null) {
                                                    if(v8 == 4) {
                                                        d0 = f.Companion.getInstance();
                                                        ((f)d0).initialize(s2, a01);
                                                    }
                                                    else {
                                                        d0 = androidx.compose.ui.platform.h.Companion.getInstance();
                                                        ((androidx.compose.ui.platform.h)d0).initialize(s2, a01, semanticsNode0);
                                                    }
                                                label_245:
                                                    s = d0;
                                                }
                                            }
                                        }
                                    }
                                }
                                if(s != null) {
                                    int v9 = androidComposeViewAccessibilityDelegateCompat0.g(semanticsNode0);
                                    if(v9 == -1) {
                                        v9 = v1 == 0x100 ? s1.length() : 0;
                                    }
                                    int[] arr_v = v1 == 0x100 ? ((androidx.compose.ui.platform.k)s).preceding(v9) : ((androidx.compose.ui.platform.k)s).following(v9);
                                    if(arr_v != null) {
                                        int v10 = arr_v[0];
                                        int v11 = arr_v[1];
                                        if(!z1 || (semanticsNode0.getUnmergedConfig$ui_release().contains(androidx.compose.ui.semantics.u.INSTANCE.getContentDescription()) || !semanticsNode0.getUnmergedConfig$ui_release().contains(androidx.compose.ui.semantics.u.INSTANCE.getEditableText()))) {
                                            v12 = v1 == 0x100 ? v10 : v11;
                                            v13 = v12;
                                        }
                                        else {
                                            v12 = androidComposeViewAccessibilityDelegateCompat0.h(semanticsNode0);
                                            if(v12 == -1) {
                                                v12 = v1 == 0x100 ? v11 : v10;
                                            }
                                            v13 = v1 == 0x100 ? v10 : v11;
                                        }
                                        androidComposeViewAccessibilityDelegateCompat0.A = new J(semanticsNode0, (v1 == 0x100 ? 0x200 : 0x100), v8, v10, v11, SystemClock.uptimeMillis());
                                        androidComposeViewAccessibilityDelegateCompat0.D(semanticsNode0, v12, v13, true);
                                        return true;
                                    }
                                }
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final void access$scheduleScrollEventIfNeeded(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0, m1 m10) {
        androidComposeViewAccessibilityDelegateCompat0.getClass();
        if(m10.isValidOwnerScope()) {
            AndroidComposeViewAccessibilityDelegateCompat.scheduleScrollEventIfNeeded.1 androidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$10 = new AndroidComposeViewAccessibilityDelegateCompat.scheduleScrollEventIfNeeded.1(m10, androidComposeViewAccessibilityDelegateCompat0);
            androidComposeViewAccessibilityDelegateCompat0.d.getSnapshotObserver().observeReads$ui_release(m10, androidComposeViewAccessibilityDelegateCompat0.N, androidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$10);
        }
    }

    public static final int access$semanticsNodeIdToAccessibilityVirtualNodeId(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0, int v) {
        return androidComposeViewAccessibilityDelegateCompat0.t(v);
    }

    public final Rect b(o1 o10) {
        Rect rect0 = o10.getAdjustedBounds();
        long v = this.d.localToScreen-MK-Hz9U(j.Offset(rect0.left, rect0.top));
        long v1 = this.d.localToScreen-MK-Hz9U(j.Offset(rect0.right, rect0.bottom));
        return new Rect(((int)(((float)Math.floor(O.i.getX-impl(v))))), ((int)(((float)Math.floor(O.i.getY-impl(v))))), ((int)(((float)Math.ceil(O.i.getX-impl(v1))))), ((int)(((float)Math.ceil(O.i.getY-impl(v1))))));
    }

    public final Object boundsUpdatesEventLoop$ui_release(kotlin.coroutines.d d0) {
        S s1;
        kotlinx.coroutines.channels.m m1;
        kotlinx.coroutines.channels.m m0;
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0;
        S s0;
        androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.boundsUpdatesEventLoop.1 androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10;
        if(d0 instanceof androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.boundsUpdatesEventLoop.1) {
            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10 = (androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.boundsUpdatesEventLoop.1)d0;
            int v = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.label;
            if((v & 0x80000000) == 0) {
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        AndroidComposeViewAccessibilityDelegateCompat.this = androidComposeViewAccessibilityDelegateCompat0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AndroidComposeViewAccessibilityDelegateCompat.this.boundsUpdatesEventLoop$ui_release(this);
                    }
                };
            }
            else {
                androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.label = v ^ 0x80000000;
            }
        }
        else {
            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    AndroidComposeViewAccessibilityDelegateCompat.this = androidComposeViewAccessibilityDelegateCompat0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AndroidComposeViewAccessibilityDelegateCompat.this.boundsUpdatesEventLoop$ui_release(this);
                }
            };
        }
        Object object0 = androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                try {
                    s0 = new S(0, 1, null);
                    androidComposeViewAccessibilityDelegateCompat0 = this;
                    m0 = this.y.iterator();
                    androidComposeViewAccessibilityDelegateCompat0 = this;
                    goto label_29;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                m1 = (kotlinx.coroutines.channels.m)androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$2;
                s1 = (S)androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$1;
                androidComposeViewAccessibilityDelegateCompat0 = (AndroidComposeViewAccessibilityDelegateCompat)androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$0;
                try {
                    kotlin.r.throwOnFailure(object0);
                    goto label_39;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 2: {
                m0 = (kotlinx.coroutines.channels.m)androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$2;
                s1 = (S)androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$1;
                androidComposeViewAccessibilityDelegateCompat0 = (AndroidComposeViewAccessibilityDelegateCompat)androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$0;
                try {
                    kotlin.r.throwOnFailure(object0);
                    while(true) {
                        while(true) {
                            s0 = s1;
                        label_29:
                            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$0 = androidComposeViewAccessibilityDelegateCompat0;
                            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$1 = s0;
                            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$2 = m0;
                            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.label = 1;
                            m1 = (kotlinx.coroutines.channels.g)m0;
                            Object object2 = ((kotlinx.coroutines.channels.g)m1).hasNext(androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10);
                            if(object2 == object1) {
                                return object1;
                            }
                            s1 = s0;
                            object0 = object2;
                        label_39:
                            if(!((Boolean)object0).booleanValue()) {
                                goto label_70;
                            }
                            m0 = (kotlinx.coroutines.channels.g)m1;
                            ((kotlinx.coroutines.channels.g)m0).next();
                            boolean z = androidComposeViewAccessibilityDelegateCompat0.isEnabled$ui_release();
                            h h0 = androidComposeViewAccessibilityDelegateCompat0.x;
                            if(!z) {
                                break;
                            }
                            int v1 = h0.size();
                            for(int v2 = 0; v2 < v1; ++v2) {
                                LayoutNode layoutNode0 = (LayoutNode)h0.valueAt(v2);
                                androidComposeViewAccessibilityDelegateCompat0.B(layoutNode0, s1);
                                androidComposeViewAccessibilityDelegateCompat0.C(layoutNode0);
                            }
                            s1.clear();
                            if(!androidComposeViewAccessibilityDelegateCompat0.K) {
                                androidComposeViewAccessibilityDelegateCompat0.K = true;
                                androidComposeViewAccessibilityDelegateCompat0.m.post(androidComposeViewAccessibilityDelegateCompat0.L);
                            }
                            h0.clear();
                            androidComposeViewAccessibilityDelegateCompat0.r.clear();
                            androidComposeViewAccessibilityDelegateCompat0.s.clear();
                            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$0 = androidComposeViewAccessibilityDelegateCompat0;
                            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$1 = s1;
                            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.L$2 = m0;
                            androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10.label = 2;
                            if(DelayKt.delay(androidComposeViewAccessibilityDelegateCompat0.i, androidComposeViewAccessibilityDelegateCompat$boundsUpdatesEventLoop$10) != object1) {
                                break;
                            }
                            return object1;
                        }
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
        androidComposeViewAccessibilityDelegateCompat0.x.clear();
        throw throwable0;
    label_70:
        androidComposeViewAccessibilityDelegateCompat0.x.clear();
        return L.INSTANCE;
    }

    public final void c() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if(this.isEnabled$ui_release()) {
                this.u(this.d.getSemanticsOwner().getUnmergedRootSemanticsNode(), this.J);
            }
        }
        catch(Throwable throwable0) {
            Trace.endSection();
            throw throwable0;
        }
        Trace.endSection();
        Trace.beginSection("sendSemanticsPropertyChangeEvents");
        try {
            this.A(this.i());
        }
        catch(Throwable throwable1) {
            Trace.endSection();
            throw throwable1;
        }
        Trace.endSection();
        Trace.beginSection("updateSemanticsNodesCopyAndPanes");
        try {
            this.G();
        }
        catch(Throwable throwable2) {
            Trace.endSection();
            throw throwable2;
        }
        Trace.endSection();
    }

    public final boolean canScroll-0AR0LA0$ui_release(boolean z, int v, long v1) {
        if(!A.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        this.i();
        O.i.equals-impl0(v1, O.i.Companion.getUnspecified-F1C5BW0());
        return false;
    }

    public final AccessibilityEvent d(int v, int v1) {
        AccessibilityEvent accessibilityEvent0 = AccessibilityEvent.obtain(v1);
        accessibilityEvent0.setEnabled(true);
        accessibilityEvent0.setClassName("android.view.View");
        accessibilityEvent0.setPackageName(this.d.getContext().getPackageName());
        accessibilityEvent0.setSource(this.d, v);
        if(this.isEnabled$ui_release()) {
            o1 o10 = (o1)this.i().get(v);
            if(o10 != null) {
                accessibilityEvent0.setPassword(o10.getSemanticsNode().getUnmergedConfig$ui_release().contains(androidx.compose.ui.semantics.u.INSTANCE.getPassword()));
            }
        }
        return accessibilityEvent0;
    }

    public final boolean dispatchHoverEvent$ui_release(MotionEvent motionEvent0) {
        if(!this.h && (!this.g.isEnabled() || !this.g.isTouchExplorationEnabled())) {
            return false;
        }
        int v = motionEvent0.getAction();
        AndroidComposeView androidComposeView0 = this.d;
        switch(v) {
            case 7: 
            case 9: {
                int v1 = this.hitTestSemanticsAt$ui_release(motionEvent0.getX(), motionEvent0.getY());
                boolean z = androidComposeView0.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent0);
                int v2 = this.e;
                if(v2 != v1) {
                    this.e = v1;
                    AndroidComposeViewAccessibilityDelegateCompat.x(this, v1, 0x80, null, 12);
                    AndroidComposeViewAccessibilityDelegateCompat.x(this, v2, 0x100, null, 12);
                }
                return v1 == 0x80000000 ? z : true;
            }
            case 10: {
                int v3 = this.e;
                if(v3 != 0x80000000) {
                    this.e = 0x80000000;
                    AndroidComposeViewAccessibilityDelegateCompat.x(this, 0x80000000, 0x80, null, 12);
                    AndroidComposeViewAccessibilityDelegateCompat.x(this, v3, 0x100, null, 12);
                    return true;
                }
                return androidComposeView0.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent0);
            }
            default: {
                return false;
            }
        }
    }

    public final AccessibilityEvent e(int v, Integer integer0, Integer integer1, Integer integer2, CharSequence charSequence0) {
        AccessibilityEvent accessibilityEvent0 = this.d(v, 0x2000);
        if(integer0 != null) {
            accessibilityEvent0.setFromIndex(integer0.intValue());
        }
        if(integer1 != null) {
            accessibilityEvent0.setToIndex(integer1.intValue());
        }
        if(integer2 != null) {
            accessibilityEvent0.setItemCount(integer2.intValue());
        }
        if(charSequence0 != null) {
            accessibilityEvent0.getText().add(charSequence0);
        }
        return accessibilityEvent0;
    }

    public final void f(SemanticsNode semanticsNode0, ArrayList arrayList0, Q q0) {
        boolean z = P.access$isRtl(semanticsNode0);
        boolean z1 = ((Boolean)semanticsNode0.getUnmergedConfig$ui_release().getOrElse(androidx.compose.ui.semantics.u.INSTANCE.getIsTraversalGroup(), AndroidComposeViewAccessibilityDelegateCompat.geometryDepthFirstSearch.isTraversalGroup.1.INSTANCE)).booleanValue();
        if((z1 || this.o(semanticsNode0)) && this.i().containsKey(semanticsNode0.getId())) {
            arrayList0.add(semanticsNode0);
        }
        if(z1) {
            q0.set(semanticsNode0.getId(), this.E(s0.toMutableList(semanticsNode0.getChildren()), z));
            return;
        }
        List list0 = semanticsNode0.getChildren();
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            this.f(((SemanticsNode)list0.get(v1)), arrayList0, q0);
        }
    }

    // 去混淆评级： 低(20)
    public final int g(SemanticsNode semanticsNode0) {
        return semanticsNode0.getUnmergedConfig$ui_release().contains(androidx.compose.ui.semantics.u.INSTANCE.getContentDescription()) || !semanticsNode0.getUnmergedConfig$ui_release().contains(androidx.compose.ui.semantics.u.INSTANCE.getTextSelectionRange()) ? this.v : h0.getEnd-impl(((h0)semanticsNode0.getUnmergedConfig$ui_release().get(androidx.compose.ui.semantics.u.INSTANCE.getTextSelectionRange())).unbox-impl());
    }

    public final boolean getAccessibilityForceEnabledForTesting$ui_release() {
        return this.h;
    }

    @Override  // androidx.core.view.b
    public x getAccessibilityNodeProvider(View view0) {
        return this.n;
    }

    public final String getExtraDataTestTraversalAfterVal$ui_release() {
        return this.G;
    }

    public final String getExtraDataTestTraversalBeforeVal$ui_release() {
        return this.F;
    }

    public final int getHoveredVirtualViewId$ui_release() {
        return this.e;
    }

    public static void getHoveredVirtualViewId$ui_release$annotations() {
    }

    public final O getIdToAfterMap$ui_release() {
        return this.E;
    }

    public final O getIdToBeforeMap$ui_release() {
        return this.D;
    }

    public final l getOnSendAccessibilityEvent$ui_release() {
        return this.f;
    }

    public static void getOnSendAccessibilityEvent$ui_release$annotations() {
    }

    public final long getSendRecurringAccessibilityEventsIntervalMillis$ui_release() {
        return this.i;
    }

    public final AndroidComposeView getView() {
        return this.d;
    }

    // 去混淆评级： 低(20)
    public final int h(SemanticsNode semanticsNode0) {
        return semanticsNode0.getUnmergedConfig$ui_release().contains(androidx.compose.ui.semantics.u.INSTANCE.getContentDescription()) || !semanticsNode0.getUnmergedConfig$ui_release().contains(androidx.compose.ui.semantics.u.INSTANCE.getTextSelectionRange()) ? this.v : h0.getStart-impl(((h0)semanticsNode0.getUnmergedConfig$ui_release().get(androidx.compose.ui.semantics.u.INSTANCE.getTextSelectionRange())).unbox-impl());
    }

    public final int hitTestSemanticsAt$ui_release(float f, float f1) {
        AndroidComposeView androidComposeView0 = this.d;
        X0.measureAndLayout$default(androidComposeView0, false, 1, null);
        androidx.compose.ui.node.w w0 = new androidx.compose.ui.node.w();
        LayoutNode.hitTestSemantics-M_7yMNQ$ui_release$default(androidComposeView0.getRoot(), j.Offset(f, f1), w0, false, false, 12, null);
        for(int v = kotlin.collections.h0.getLastIndex(w0); -1 < v; --v) {
            LayoutNode layoutNode0 = androidx.compose.ui.node.k.requireLayoutNode(w0.get(v));
            if(((AndroidViewHolder)androidComposeView0.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(layoutNode0)) != null) {
                return 0x80000000;
            }
            if(layoutNode0.getNodes$ui_release().has-H91voCI$ui_release(8)) {
                int v1 = this.t(layoutNode0.getSemanticsId());
                if(p1.isImportantForAccessibility(androidx.compose.ui.semantics.s.SemanticsNode(layoutNode0, false))) {
                    return v1;
                }
            }
        }
        return 0x80000000;
    }

    public final v i() {
        if(this.z) {
            this.z = false;
            this.B = p1.getAllUncoveredSemanticsNodesToIntObjectMap(this.d.getSemanticsOwner());
            if(this.isEnabled$ui_release()) {
                this.D.clear();
                this.E.clear();
                o1 o10 = (o1)this.i().get(-1);
                SemanticsNode semanticsNode0 = o10 == null ? null : o10.getSemanticsNode();
                A.checkNotNull(semanticsNode0);
                boolean z = P.access$isRtl(semanticsNode0);
                ArrayList arrayList0 = this.E(kotlin.collections.h0.mutableListOf(new SemanticsNode[]{semanticsNode0}), z);
                int v = kotlin.collections.h0.getLastIndex(arrayList0);
                if(1 <= v) {
                    for(int v1 = 1; true; ++v1) {
                        int v2 = ((SemanticsNode)arrayList0.get(v1 - 1)).getId();
                        int v3 = ((SemanticsNode)arrayList0.get(v1)).getId();
                        this.D.set(v2, v3);
                        this.E.set(v3, v2);
                        if(v1 == v) {
                            break;
                        }
                    }
                }
            }
        }
        return this.B;
    }

    // 去混淆评级： 低(30)
    public final boolean isEnabled$ui_release() {
        return this.h || this.g.isEnabled() && !this.l.isEmpty();
    }

    public static boolean j(SemanticsNode semanticsNode0) {
        ToggleableState toggleableState0 = (ToggleableState)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.u.INSTANCE.getToggleableState());
        androidx.compose.ui.semantics.l l0 = (androidx.compose.ui.semantics.l)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.u.INSTANCE.getRole());
        boolean z = false;
        if(((Boolean)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.u.INSTANCE.getSelected())) != null) {
            int v = androidx.compose.ui.semantics.l.Companion.getTab-o7Vup1c();
            if(l0 != null) {
                z = androidx.compose.ui.semantics.l.equals-impl0(l0.unbox-impl(), v);
            }
            return z ? toggleableState0 != null : true;
        }
        return toggleableState0 != null;
    }

    public final String k(SemanticsNode semanticsNode0) {
        androidx.compose.ui.semantics.u u0 = androidx.compose.ui.semantics.u.INSTANCE;
        Object object0 = SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u0.getStateDescription());
        ToggleableState toggleableState0 = (ToggleableState)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u0.getToggleableState());
        androidx.compose.ui.semantics.l l0 = (androidx.compose.ui.semantics.l)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u0.getRole());
        int v = 0;
        AndroidComposeView androidComposeView0 = this.d;
        if(toggleableState0 != null) {
            switch(M.$EnumSwitchMapping$0[toggleableState0.ordinal()]) {
                case 1: {
                    if((l0 == null ? false : androidx.compose.ui.semantics.l.equals-impl0(l0.unbox-impl(), androidx.compose.ui.semantics.l.Companion.getSwitch-o7Vup1c())) && object0 == null) {
                        object0 = androidComposeView0.getContext().getResources().getString(androidx.compose.ui.C.state_on);
                    }
                    break;
                }
                case 2: {
                    if((l0 == null ? false : androidx.compose.ui.semantics.l.equals-impl0(l0.unbox-impl(), androidx.compose.ui.semantics.l.Companion.getSwitch-o7Vup1c())) && object0 == null) {
                        object0 = androidComposeView0.getContext().getResources().getString(androidx.compose.ui.C.state_off);
                    }
                    break;
                }
                case 3: {
                    if(object0 == null) {
                        object0 = androidComposeView0.getContext().getResources().getString(androidx.compose.ui.C.indeterminate);
                    }
                }
            }
        }
        Boolean boolean0 = (Boolean)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u0.getSelected());
        if(boolean0 != null) {
            boolean z = boolean0.booleanValue();
            if(!(l0 == null ? false : androidx.compose.ui.semantics.l.equals-impl0(l0.unbox-impl(), androidx.compose.ui.semantics.l.Companion.getTab-o7Vup1c())) && object0 == null) {
                object0 = z ? androidComposeView0.getContext().getResources().getString(androidx.compose.ui.C.selected) : androidComposeView0.getContext().getResources().getString(androidx.compose.ui.C.not_selected);
            }
        }
        androidx.compose.ui.semantics.j j0 = (androidx.compose.ui.semantics.j)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u0.getProgressBarRangeInfo());
        if(j0 != null) {
            if(j0 == androidx.compose.ui.semantics.j.Companion.getIndeterminate()) {
                if(object0 == null) {
                    object0 = androidComposeView0.getContext().getResources().getString(androidx.compose.ui.C.in_progress);
                }
            }
            else if(object0 == null) {
                Z7.h h0 = j0.getRange();
                float f = ((Number)h0.getEndInclusive()).floatValue() - ((Number)h0.getStart()).floatValue() == 0.0f ? 0.0f : (j0.getCurrent() - ((Number)h0.getStart()).floatValue()) / (((Number)h0.getEndInclusive()).floatValue() - ((Number)h0.getStart()).floatValue());
                if(f < 0.0f) {
                    f = 0.0f;
                }
                if(f > 1.0f) {
                    f = 1.0f;
                }
                if(f != 0.0f) {
                    v = f == 1.0f ? 100 : Z7.B.coerceIn(Math.round(f * 100.0f), 1, 99);
                }
                object0 = androidComposeView0.getContext().getResources().getString(androidx.compose.ui.C.template_percent, new Object[]{v});
            }
        }
        if(semanticsNode0.getUnmergedConfig$ui_release().contains(u0.getEditableText())) {
            o o0 = semanticsNode0.copyWithMergingEnabled$ui_release().getConfig();
            Collection collection0 = (Collection)SemanticsConfigurationKt.getOrNull(o0, u0.getContentDescription());
            if(collection0 == null || collection0.isEmpty()) {
                Collection collection1 = (Collection)SemanticsConfigurationKt.getOrNull(o0, u0.getText());
                if(collection1 == null || collection1.isEmpty()) {
                    CharSequence charSequence0 = (CharSequence)SemanticsConfigurationKt.getOrNull(o0, u0.getEditableText());
                    if(charSequence0 == null || charSequence0.length() == 0) {
                        return androidComposeView0.getContext().getResources().getString(androidx.compose.ui.C.state_empty);
                    }
                }
            }
            return null;
        }
        return (String)object0;
    }

    public static i l(SemanticsNode semanticsNode0) {
        i i0 = AndroidComposeViewAccessibilityDelegateCompat.n(semanticsNode0.getUnmergedConfig$ui_release());
        List list0 = (List)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.u.INSTANCE.getText());
        return i0 == null ? (list0 == null ? null : ((i)s0.firstOrNull(list0))) : i0;
    }

    public static String m(SemanticsNode semanticsNode0) {
        if(semanticsNode0 == null) {
            return null;
        }
        androidx.compose.ui.semantics.u u0 = androidx.compose.ui.semantics.u.INSTANCE;
        if(semanticsNode0.getUnmergedConfig$ui_release().contains(u0.getContentDescription())) {
            return i0.a.fastJoinToString$default(((List)semanticsNode0.getUnmergedConfig$ui_release().get(u0.getContentDescription())), ",", null, null, 0, null, null, 62, null);
        }
        if(semanticsNode0.getUnmergedConfig$ui_release().contains(u0.getEditableText())) {
            i i0 = AndroidComposeViewAccessibilityDelegateCompat.n(semanticsNode0.getUnmergedConfig$ui_release());
            return i0 == null ? null : i0.getText();
        }
        List list0 = (List)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), u0.getText());
        if(list0 != null) {
            i i1 = (i)s0.firstOrNull(list0);
            return i1 == null ? null : i1.getText();
        }
        return null;
    }

    public static i n(o o0) {
        return (i)SemanticsConfigurationKt.getOrNull(o0, androidx.compose.ui.semantics.u.INSTANCE.getEditableText());
    }

    public final boolean o(SemanticsNode semanticsNode0) {
        List list0 = (List)SemanticsConfigurationKt.getOrNull(semanticsNode0.getUnmergedConfig$ui_release(), androidx.compose.ui.semantics.u.INSTANCE.getContentDescription());
        boolean z = (list0 == null ? null : ((String)s0.firstOrNull(list0))) != null || AndroidComposeViewAccessibilityDelegateCompat.l(semanticsNode0) != null || this.k(semanticsNode0) != null || AndroidComposeViewAccessibilityDelegateCompat.j(semanticsNode0);
        return p1.isVisible(semanticsNode0) && (semanticsNode0.getUnmergedConfig$ui_release().isMergingSemanticsOfDescendants() || semanticsNode0.isUnmergedLeafNode$ui_release() && z);
    }

    public final void onLayoutChange$ui_release(LayoutNode layoutNode0) {
        this.z = true;
        if(!this.isEnabled$ui_release()) {
            return;
        }
        this.p(layoutNode0);
    }

    public final void onSemanticsChange$ui_release() {
        this.z = true;
        if(this.isEnabled$ui_release() && !this.K) {
            this.K = true;
            this.m.post(this.L);
        }
    }

    public final void p(LayoutNode layoutNode0) {
        if(this.x.add(layoutNode0)) {
            this.y.trySend-JP2dKIU(L.INSTANCE);
        }
    }

    public static final boolean q(m m0, float f) {
        return f < 0.0f && ((Number)m0.getValue().invoke()).floatValue() > 0.0f || f > 0.0f && ((Number)m0.getValue().invoke()).floatValue() < ((Number)m0.getMaxValue().invoke()).floatValue();
    }

    // 去混淆评级： 低(20)
    public static final boolean r(m m0) {
        return ((Number)m0.getValue().invoke()).floatValue() > 0.0f && !m0.getReverseScrolling() || ((Number)m0.getValue().invoke()).floatValue() < ((Number)m0.getMaxValue().invoke()).floatValue() && m0.getReverseScrolling();
    }

    // 去混淆评级： 低(20)
    public static final boolean s(m m0) {
        return ((Number)m0.getValue().invoke()).floatValue() < ((Number)m0.getMaxValue().invoke()).floatValue() && !m0.getReverseScrolling() || ((Number)m0.getValue().invoke()).floatValue() > 0.0f && m0.getReverseScrolling();
    }

    public final void setAccessibilityForceEnabledForTesting$ui_release(boolean z) {
        this.h = z;
        this.z = true;
    }

    public final void setHoveredVirtualViewId$ui_release(int v) {
        this.e = v;
    }

    public final void setIdToAfterMap$ui_release(O o0) {
        this.E = o0;
    }

    public final void setIdToBeforeMap$ui_release(O o0) {
        this.D = o0;
    }

    public final void setOnSendAccessibilityEvent$ui_release(l l0) {
        this.f = l0;
    }

    public final void setSendRecurringAccessibilityEventsIntervalMillis$ui_release(long v) {
        this.i = v;
    }

    public final int t(int v) {
        return v == this.d.getSemanticsOwner().getUnmergedRootSemanticsNode().getId() ? -1 : v;
    }

    public final void u(SemanticsNode semanticsNode0, n1 n10) {
        int v8;
        List list1;
        S s0 = androidx.collection.y.mutableIntSetOf();
        List list0 = semanticsNode0.getReplacedChildren$ui_release();
        int v = list0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            SemanticsNode semanticsNode1 = (SemanticsNode)list0.get(v2);
            if(this.i().contains(semanticsNode1.getId())) {
                if(!n10.getChildren().contains(semanticsNode1.getId())) {
                    this.p(semanticsNode0.getLayoutNode$ui_release());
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
                    goto label_35;
                }
                int v6 = 8 - (~(v4 - v3) >>> 0x1F);
                for(int v7 = 0; v7 < v6; ++v7) {
                    if((0xFFL & v5) < 0x80L && !s0.contains(arr_v[(v4 << 3) + v7])) {
                        this.p(semanticsNode0.getLayoutNode$ui_release());
                        return;
                    }
                    v5 >>= 8;
                }
                if(v6 == 8) {
                label_35:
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
                goto label_43;
            }
        }
        list1 = semanticsNode0.getReplacedChildren$ui_release();
        v8 = list1.size();
    label_43:
        for(int v1 = 0; v1 < v8; ++v1) {
            SemanticsNode semanticsNode2 = (SemanticsNode)list1.get(v1);
            if(this.i().contains(semanticsNode2.getId())) {
                Object object0 = this.I.get(semanticsNode2.getId());
                A.checkNotNull(object0);
                this.u(semanticsNode2, ((n1)object0));
            }
        }
    }

    public final boolean v(AccessibilityEvent accessibilityEvent0) {
        if(!this.isEnabled$ui_release()) {
            return false;
        }
        switch(accessibilityEvent0.getEventType()) {
            case 0x800: 
            case 0x8000: {
                this.q = true;
            }
        }
        try {
            boolean z = ((Boolean)this.f.invoke(accessibilityEvent0)).booleanValue();
            this.q = false;
            return z;
        }
        catch(Throwable throwable0) {
            this.q = false;
            throw throwable0;
        }
    }

    public final boolean w(int v, int v1, Integer integer0, List list0) {
        boolean z;
        if(v != 0x80000000 && this.isEnabled$ui_release()) {
            AccessibilityEvent accessibilityEvent0 = this.d(v, v1);
            if(integer0 != null) {
                accessibilityEvent0.setContentChangeTypes(((int)integer0));
            }
            if(list0 != null) {
                accessibilityEvent0.setContentDescription(i0.a.fastJoinToString$default(list0, ",", null, null, 0, null, null, 62, null));
            }
            Trace.beginSection("sendEvent");
            try {
                z = this.v(accessibilityEvent0);
            }
            catch(Throwable throwable0) {
                Trace.endSection();
                throw throwable0;
            }
            Trace.endSection();
            return z;
        }
        return false;
    }

    public static void x(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0, int v, int v1, Integer integer0, int v2) {
        if((v2 & 4) != 0) {
            integer0 = null;
        }
        androidComposeViewAccessibilityDelegateCompat0.w(v, v1, integer0, null);
    }

    public final void y(int v, int v1, String s) {
        AccessibilityEvent accessibilityEvent0 = this.d(this.t(v), 0x20);
        accessibilityEvent0.setContentChangeTypes(v1);
        if(s != null) {
            accessibilityEvent0.getText().add(s);
        }
        this.v(accessibilityEvent0);
    }

    public final void z(int v) {
        J j0 = this.A;
        if(j0 != null) {
            if(v != j0.getNode().getId()) {
                return;
            }
            if(SystemClock.uptimeMillis() - j0.getTraverseTime() <= 1000L) {
                AccessibilityEvent accessibilityEvent0 = this.d(this.t(j0.getNode().getId()), 0x20000);
                accessibilityEvent0.setFromIndex(j0.getFromIndex());
                accessibilityEvent0.setToIndex(j0.getToIndex());
                accessibilityEvent0.setAction(j0.getAction());
                accessibilityEvent0.setMovementGranularity(j0.getGranularity());
                accessibilityEvent0.getText().add(AndroidComposeViewAccessibilityDelegateCompat.m(j0.getNode()));
                this.v(accessibilityEvent0);
            }
        }
        this.A = null;
    }
}

