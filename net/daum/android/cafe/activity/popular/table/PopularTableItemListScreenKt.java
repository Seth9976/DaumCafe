package net.daum.android.cafe.activity.popular.table;

import B.e;
import Fa.O;
import Fa.Z;
import U7.a;
import U7.l;
import U7.p;
import Vc.r0;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.model.popular.PopularContent;
import ud.c;

public abstract class PopularTableItemListScreenKt {
    public static final void PopularTableItemListScreen(t t0, b b0, a a0, a a1, l l0, o o0, int v) {
        A.checkNotNullParameter(t0, "uiState");
        A.checkNotNullParameter(b0, "readState");
        A.checkNotNullParameter(a0, "onFetchItems");
        A.checkNotNullParameter(a1, "onRetry");
        A.checkNotNullParameter(l0, "onItemClick");
        o o1 = ((s)o0).startRestartGroup(0x82021506);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(t0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(b0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v1 |= (((s)o1).changedInstance(a1) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v1 & 9363) != 9362 || !((s)o1).getSkipping()) {
            LazyListState lazyListState0 = LazyListStateKt.rememberLazyListState(0, 0, o1, 0, 3);
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
            }
            V v2 = ((I)object0).getCoroutineScope();
            Object object1 = s0.consume(TiaraSectionKt.getLocalTiaraSection());
            Context context0 = (Context)s0.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Object object2 = s0.rememberedValue();
            if(object2 == n0.getEmpty()) {
                object2 = N1.derivedStateOf(new k(lazyListState0, 0));
                s0.updateRememberedValue(object2);
            }
            Object object3 = context0.getSystemService("accessibility");
            A.checkNotNull(object3, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            Object object4 = s0.rememberedValue();
            if(object4 == n0.getEmpty()) {
                object4 = S1.mutableStateOf$default(Boolean.valueOf(((AccessibilityManager)object3).isEnabled()), null, 2, null);
                s0.updateRememberedValue(object4);
            }
            Object object5 = s0.rememberedValue();
            if(object5 == n0.getEmpty()) {
                object5 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                s0.updateRememberedValue(object5);
            }
            Object object6 = s0.rememberedValue();
            if(object6 == n0.getEmpty()) {
                object6 = new FocusRequester();
                s0.updateRememberedValue(object6);
            }
            Object object7 = s0.rememberedValue();
            if(object7 == n0.getEmpty()) {
                object7 = N1.derivedStateOf(new k(lazyListState0, 1));
                s0.updateRememberedValue(object7);
            }
            if(((Boolean)((D0)object4).getValue()).booleanValue()) {
                s0.startReplaceGroup(0x305DB682);
                Boolean boolean0 = (Boolean)((a2)object7).getValue();
                boolean0.getClass();
                Boolean boolean1 = (Boolean)((D0)object5).getValue();
                boolean1.getClass();
                Object object8 = s0.rememberedValue();
                if(object8 == n0.getEmpty()) {
                    object8 = new p(((FocusRequester)object6), ((a2)object7), ((D0)object5), null) {
                        final D0 $clickScrollTop$delegate;
                        final FocusRequester $focusRequester;
                        final a2 $isAtTop$delegate;
                        int label;

                        {
                            this.$focusRequester = focusRequester0;
                            this.$isAtTop$delegate = a20;
                            this.$clickScrollTop$delegate = d00;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt.PopularTableItemListScreen.1.1(this.$focusRequester, this.$isAtTop$delegate, this.$clickScrollTop$delegate, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt.PopularTableItemListScreen.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            if(PopularTableItemListScreenKt.access$PopularTableItemListScreen$lambda$11(this.$isAtTop$delegate) && PopularTableItemListScreenKt.access$PopularTableItemListScreen$lambda$6(this.$clickScrollTop$delegate)) {
                                this.$focusRequester.requestFocus();
                                PopularTableItemListScreenKt.access$PopularTableItemListScreen$lambda$7(this.$clickScrollTop$delegate, false);
                            }
                            return L.INSTANCE;
                        }
                    };
                    s0.updateRememberedValue(object8);
                }
                EffectsKt.LaunchedEffect(boolean0, boolean1, ((p)object8), s0, 0);
            }
            else {
                s0.startReplaceGroup(0x30308C3C);
            }
            s0.endReplaceGroup();
            SurfaceKt.Surface-T9BRK9s(null, null, c.INSTANCE.getColors(s0, 6).getBgFeed(s0, 0), 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.b.rememberComposableLambda(0x2AB4E4E1, true, new net.daum.android.cafe.activity.popular.table.l(t0, a0, lazyListState0, a1, b0, l0, v2, ((net.daum.android.cafe.external.tiara.n)object1), ((FocusRequester)object6), ((a2)object2), ((D0)object5)), s0, 54), s0, 0xC00000, 0x7B);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Z(t0, b0, a0, a1, l0, v));
        }

        @O7.d(c = "net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt$PopularTableItemListScreen$2$1$4$1$1", f = "PopularTableItemListScreen.kt", i = {}, l = {0x73}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt.PopularTableItemListScreen.2.1.4.1.1 extends SuspendLambda implements p {
            final D0 $clickScrollTop$delegate;
            final LazyListState $listState;
            int label;

            public net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt.PopularTableItemListScreen.2.1.4.1.1(LazyListState lazyListState0, D0 d00, d d0) {
                this.$listState = lazyListState0;
                this.$clickScrollTop$delegate = d00;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt.PopularTableItemListScreen.2.1.4.1.1(this.$listState, this.$clickScrollTop$delegate, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt.PopularTableItemListScreen.2.1.4.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        PopularTableItemListScreenKt.access$PopularTableItemListScreen$lambda$7(this.$clickScrollTop$delegate, true);
                        this.label = 1;
                        return LazyListState.scrollToItem$default(this.$listState, 0, 0, this, 2, null) == object1 ? object1 : L.INSTANCE;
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
        }

    }

    public static final void a(w w0, b b0, PopularCard popularCard0, int v, l l0, List list0, o o0, int v1) {
        s s0;
        o o1 = ((s)o0).startRestartGroup(1857004695);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(b0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(popularCard0) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)o1).changed(v) ? 0x800 : 0x400);
        }
        if((v1 & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v1) == 0) {
            v2 |= (((s)o1).changedInstance(list0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            PopularContent popularContent0 = popularCard0.getContent();
            boolean z = net.daum.android.cafe.activity.popular.read.c.rememberReadState(b0, popularCard0.getContent().getReadUnreadCheckable(), o1, v2 >> 3 & 14);
            boolean z1 = ((s)o1).changedInstance(popularCard0);
            Object object0 = ((s)o1).rememberedValue();
            if(((0xE000 & v2) == 0x4000 | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.popular.table.o(l0, popularCard0);
                ((s)o1).updateRememberedValue(object0);
            }
            O.PopularImageListItem(w0, popularContent0, z, v, ((l)object0), ((s)o1), v2 & 0x1C0E, 0);
            if(v == list0.size() - 1) {
                s0 = (s)o1;
                s0.startReplaceGroup(0xA9CAB714);
                i1.Spacer(SizeKt.size-3ABfNKs(w.Companion, 32.0f), s0, 6);
            }
            else {
                s0 = (s)o1;
                s0.startReplaceGroup(0xA965746B);
            }
            s0.endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new r0(w0, b0, popularCard0, v, l0, list0, v1));
        }
    }

    public static final boolean access$PopularTableItemListScreen$lambda$11(a2 a20) {
        return ((Boolean)a20.getValue()).booleanValue();
    }

    public static final boolean access$PopularTableItemListScreen$lambda$6(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    public static final void access$PopularTableItemListScreen$lambda$7(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    public static final void bindPlaceHolder(LazyListScope lazyListScope0) {
        A.checkNotNullParameter(lazyListScope0, "<this>");
        LazyListScope.items$default(lazyListScope0, 10, null, null, net.daum.android.cafe.activity.popular.table.b.INSTANCE.getLambda$1702278842$app_prodRelease(), 6, null);
    }

    public static final void bindPopularTableItem(LazyListScope lazyListScope0, b b0, List list0, l l0, FocusRequester focusRequester0) {
        A.checkNotNullParameter(lazyListScope0, "<this>");
        A.checkNotNullParameter(b0, "readState");
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(l0, "onItemClick");
        A.checkNotNullParameter(focusRequester0, "focusRequester");
        TiaraSectionKt.itemsIndexedWithTiaraSection$default(lazyListScope0, list0, new Ca.b(27), null, new Ca.b(28), androidx.compose.runtime.internal.b.composableLambdaInstance(49158104, true, new j(focusRequester0, b0, l0, list0)), 4, null);
    }

    public static void bindPopularTableItem$default(LazyListScope lazyListScope0, b b0, List list0, l l0, FocusRequester focusRequester0, int v, Object object0) {
        if((v & 8) != 0) {
            focusRequester0 = new FocusRequester();
        }
        PopularTableItemListScreenKt.bindPopularTableItem(lazyListScope0, b0, list0, l0, focusRequester0);
    }
}

