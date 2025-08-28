package androidx.compose.material3;

import B.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.E;
import androidx.compose.material3.internal.P;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlinx.coroutines.V;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class BottomSheetScaffoldKt.StandardBottomSheet.2 extends Lambda implements p {
    final q $content;
    final p $dragHandle;
    final V $scope;
    final boolean $sheetSwipeEnabled;
    final SheetState $state;

    public BottomSheetScaffoldKt.StandardBottomSheet.2(p p0, SheetState sheetState0, boolean z, V v0, q q0) {
        this.$dragHandle = p0;
        this.$state = sheetState0;
        this.$sheetSwipeEnabled = z;
        this.$scope = v0;
        this.$content = q0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        f f2;
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        t t0 = w.Companion;
        w w0 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
        p p0 = this.$dragHandle;
        SheetState sheetState0 = this.$state;
        boolean z = this.$sheetSwipeEnabled;
        V v1 = this.$scope;
        q q0 = this.$content;
        d d0 = g.Companion;
        n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), d0.getStart(), o0, 0);
        int v2 = k.getCurrentCompositeKeyHash(o0, 0);
        s s0 = (s)o0;
        androidx.compose.runtime.F f0 = s0.getCurrentCompositionLocalMap();
        w w1 = n.materializeModifier(s0, w0);
        f f1 = androidx.compose.ui.node.g.Companion;
        a a0 = f1.getConstructor();
        if(s0.getApplier() == null) {
            k.invalidApplier();
        }
        s0.startReusableNode();
        if(s0.getInserting()) {
            s0.createNode(a0);
        }
        else {
            s0.useNode();
        }
        p p1 = z.e(f1, s0, n00, s0, f0);
        if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v2)) {
            z.w(v2, s0, v2, p1);
        }
        Updater.set-impl(s0, w1, f1.getSetModifier());
        H h0 = H.INSTANCE;
        s0.startReplaceGroup(-1168080147);
        if(p0 != null) {
            String s1 = P.getString-2EP1pXo(G1.m3c_bottom_sheet_collapse_description, s0, 0);
            String s2 = P.getString-2EP1pXo(G1.m3c_bottom_sheet_dismiss_description, s0, 0);
            String s3 = P.getString-2EP1pXo(G1.m3c_bottom_sheet_expand_description, s0, 0);
            w w2 = h0.align(t0, d0.getCenterHorizontally());
            boolean z1 = s0.changed(sheetState0);
            boolean z2 = s0.changed(z);
            boolean z3 = s0.changed(s3);
            boolean z4 = s0.changedInstance(v1);
            boolean z5 = s0.changed(s1);
            boolean z6 = s0.changed(s2);
            Object object0 = s0.rememberedValue();
            if((z1 | z2 | z3 | z4 | z5 | z6) != 0 || object0 == o.Companion.getEmpty()) {
                f2 = f1;
                object0 = new l(z, s3, s1, s2, v1) {
                    final String $dismissActionLabel;
                    final String $expandActionLabel;
                    final String $partialExpandActionLabel;
                    final V $scope;
                    final boolean $sheetSwipeEnabled;
                    final SheetState $state;

                    {
                        this.$state = sheetState0;
                        this.$sheetSwipeEnabled = z;
                        this.$expandActionLabel = s;
                        this.$partialExpandActionLabel = s1;
                        this.$dismissActionLabel = s2;
                        this.$scope = v0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.ui.semantics.w)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.semantics.w w0) {
                        SheetState sheetState0 = this.$state;
                        String s = this.$expandActionLabel;
                        String s1 = this.$partialExpandActionLabel;
                        String s2 = this.$dismissActionLabel;
                        V v0 = this.$scope;
                        if(((E)sheetState0.getAnchoredDraggableState$material3_release().getAnchors()).getSize() > 1 && this.$sheetSwipeEnabled) {
                            SheetValue sheetValue0 = sheetState0.getCurrentValue();
                            SheetValue sheetValue1 = SheetValue.PartiallyExpanded;
                            if(sheetValue0 != sheetValue1) {
                                if(((Boolean)sheetState0.getAnchoredDraggableState$material3_release().getConfirmValueChange$material3_release().invoke(sheetValue1)).booleanValue()) {
                                    SemanticsPropertiesKt.collapse(w0, s1, new a(sheetState0) {
                                        final V $scope;
                                        final SheetState $this_with;

                                        {
                                            this.$scope = v0;
                                            this.$this_with = sheetState0;
                                            super(0);
                                        }

                                        public final Boolean invoke() {
                                            androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.2.1.1.1.1.2.1 bottomSheetScaffoldKt$StandardBottomSheet$2$1$1$1$1$2$10 = new p(null) {
                                                final SheetState $this_with;
                                                int label;

                                                {
                                                    this.$this_with = sheetState0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                    return new androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.2.1.1.1.1.2.1(this.$this_with, d0);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                                }

                                                public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                                    return ((androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.2.1.1.1.1.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            r.throwOnFailure(object0);
                                                            this.label = 1;
                                                            return this.$this_with.partialExpand(this) == object1 ? object1 : L.INSTANCE;
                                                        }
                                                        case 1: {
                                                            r.throwOnFailure(object0);
                                                            return L.INSTANCE;
                                                        }
                                                        default: {
                                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                        }
                                                    }
                                                }
                                            };
                                            kotlinx.coroutines.l.launch$default(this.$scope, null, null, bottomSheetScaffoldKt$StandardBottomSheet$2$1$1$1$1$2$10, 3, null);
                                            return true;
                                        }

                                        @Override  // U7.a
                                        public Object invoke() {
                                            return this.invoke();
                                        }
                                    });
                                }
                            }
                            else if(((Boolean)sheetState0.getAnchoredDraggableState$material3_release().getConfirmValueChange$material3_release().invoke(SheetValue.Expanded)).booleanValue()) {
                                SemanticsPropertiesKt.expand(w0, s, new a(sheetState0) {
                                    final V $scope;
                                    final SheetState $this_with;

                                    {
                                        this.$scope = v0;
                                        this.$this_with = sheetState0;
                                        super(0);
                                    }

                                    public final Boolean invoke() {
                                        androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.2.1.1.1.1.1.1 bottomSheetScaffoldKt$StandardBottomSheet$2$1$1$1$1$1$10 = new p(null) {
                                            final SheetState $this_with;
                                            int label;

                                            {
                                                this.$this_with = sheetState0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                return new androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.2.1.1.1.1.1.1(this.$this_with, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                                return ((androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.2.1.1.1.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        this.label = 1;
                                                        return this.$this_with.expand(this) == object1 ? object1 : L.INSTANCE;
                                                    }
                                                    case 1: {
                                                        r.throwOnFailure(object0);
                                                        return L.INSTANCE;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                            }
                                        };
                                        kotlinx.coroutines.l.launch$default(this.$scope, null, null, bottomSheetScaffoldKt$StandardBottomSheet$2$1$1$1$1$1$10, 3, null);
                                        return true;
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        return this.invoke();
                                    }
                                });
                            }
                            if(!sheetState0.getSkipHiddenState$material3_release()) {
                                SemanticsPropertiesKt.dismiss(w0, s2, new a(sheetState0) {
                                    final V $scope;
                                    final SheetState $this_with;

                                    {
                                        this.$scope = v0;
                                        this.$this_with = sheetState0;
                                        super(0);
                                    }

                                    public final Boolean invoke() {
                                        androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.2.1.1.1.1.3.1 bottomSheetScaffoldKt$StandardBottomSheet$2$1$1$1$1$3$10 = new p(null) {
                                            final SheetState $this_with;
                                            int label;

                                            {
                                                this.$this_with = sheetState0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                return new androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.2.1.1.1.1.3.1(this.$this_with, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                                return ((androidx.compose.material3.BottomSheetScaffoldKt.StandardBottomSheet.2.1.1.1.1.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        this.label = 1;
                                                        return this.$this_with.hide(this) == object1 ? object1 : L.INSTANCE;
                                                    }
                                                    case 1: {
                                                        r.throwOnFailure(object0);
                                                        return L.INSTANCE;
                                                    }
                                                    default: {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                }
                                            }
                                        };
                                        kotlinx.coroutines.l.launch$default(this.$scope, null, null, bottomSheetScaffoldKt$StandardBottomSheet$2$1$1$1$1$3$10, 3, null);
                                        return true;
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        return this.invoke();
                                    }
                                });
                            }
                        }
                    }
                };
                s0.updateRememberedValue(object0);
            }
            else {
                f2 = f1;
            }
            w w3 = androidx.compose.ui.semantics.q.semantics(w2, true, ((l)object0));
            n0 n01 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            androidx.compose.runtime.F f3 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w3);
            a a1 = f2.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a1);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f2, s0, n01, s0, f3);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p2);
            }
            p0.invoke(s0, e.g(f2, s0, w4, 0));
            s0.endNode();
        }
        s0.endReplaceGroup();
        q0.invoke(h0, s0, 6);
        s0.endNode();
    }
}

