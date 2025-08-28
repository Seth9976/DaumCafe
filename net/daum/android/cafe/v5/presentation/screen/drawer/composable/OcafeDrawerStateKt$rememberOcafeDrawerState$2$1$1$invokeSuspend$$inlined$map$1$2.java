package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import androidx.compose.ui.text.input.Y;
import java.util.List;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.presentation.model.UserSideMenu;

public final class OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2 implements i {
    public final i b;
    public final a c;
    public final UserSideMenu d;

    public OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2(i i0, a a0, UserSideMenu userSideMenu0) {
        this.b = i0;
        this.c = a0;
        this.d = userSideMenu0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        List list0;
        net.daum.android.cafe.v5.presentation.screen.drawer.composable.OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2.1 ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.presentation.screen.drawer.composable.OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2.1) {
            ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.presentation.screen.drawer.composable.OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2.1)d0;
            int v = ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2.this = ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2.this = ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Y y0 = (Y)object0;
                a a0 = this.c;
                if(a0.getQuery().getText().length() == 0) {
                    list0 = h0.emptyList();
                }
                else {
                    String s = a0.getQuery().getText();
                    list0 = this.d.getSearchResultTables(s);
                }
                ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.L$0 = null;
                ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.L$1 = null;
                ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.L$2 = null;
                ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.L$3 = null;
                ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.I$0 = 0;
                ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.label = 1;
                return this.b.emit(list0, ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                i i0 = (i)ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.presentation.screen.drawer.composable.OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2.1 ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.presentation.screen.drawer.composable.OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2.1)ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

