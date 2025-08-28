package com.kakao.kandinsky.base;

import U7.a;
import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import com.kakao.kandinsky.base.contract.DialogUiState;
import com.kakao.kandinsky.designsystem.common.CommonDialogKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0002\u001A\u001D\u0010\u0004\u001A\u00020\u00032\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t²\u0006\u000E\u0010\u0006\u001A\u0004\u0018\u00010\u00018\nX\u008A\u0084\u0002²\u0006\u000E\u0010\b\u001A\u00020\u00078\n@\nX\u008A\u008E\u0002"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lcom/kakao/kandinsky/base/contract/DialogUiState;", "event", "Lkotlin/L;", "ConsumeDialog", "(Lkotlinx/coroutines/flow/h;Landroidx/compose/runtime/o;I)V", "dialogEvent", "", "showDialog", "base_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ConsumeDialogKt {
    public static final void ConsumeDialog(h h0, o o0, int v) {
        A.checkNotNullParameter(h0, "event");
        o o1 = ((s)o0).startRestartGroup(0x772CBD5F);
        a2 a20 = N1.collectAsState(h0, null, null, o1, 56, 2);
        DialogUiState dialogUiState0 = ConsumeDialogKt.ConsumeDialog$lambda$0(a20);
        s s0 = (s)o1;
        s0.startReplaceGroup(0x10864D6D);
        boolean z = s0.changed(dialogUiState0);
        Object object0 = s0.rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = S1.mutableStateOf$default(Boolean.valueOf(ConsumeDialogKt.ConsumeDialog$lambda$0(a20) != null), null, 2, null);
            s0.updateRememberedValue(object0);
        }
        s0.endReplaceGroup();
        s0.startReplaceGroup(0x10864DBD);
        boolean z1 = s0.changed(((D0)object0));
        Object object1 = s0.rememberedValue();
        if(z1 || object1 == o.Companion.getEmpty()) {
            object1 = new a(((D0)object0)) {
                final D0 $showDialog$delegate;

                {
                    this.$showDialog$delegate = d00;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    ConsumeDialogKt.access$ConsumeDialog$lambda$3(this.$showDialog$delegate, false);
                }
            };
            s0.updateRememberedValue(object1);
        }
        s0.endReplaceGroup();
        DialogUiState dialogUiState1 = ConsumeDialogKt.ConsumeDialog$lambda$0(a20);
        if(dialogUiState1 != null) {
            s0.startReplaceGroup(0x10864DF4);
            if(ConsumeDialogKt.ConsumeDialog$lambda$2(((D0)object0))) {
                int v1 = dialogUiState1.getTitleResId();
                int v2 = dialogUiState1.getMessageResId();
                s0.startReplaceGroup(-504077219);
                boolean z2 = s0.changed(dialogUiState1);
                boolean z3 = s0.changed(((a)object1));
                Object object2 = s0.rememberedValue();
                if((z2 | z3) != 0 || object2 == o.Companion.getEmpty()) {
                    object2 = new a(dialogUiState1, ((a)object1)) {
                        final a $dismiss;
                        final DialogUiState $it;

                        {
                            this.$it = dialogUiState0;
                            this.$dismiss = a0;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            this.invoke();
                            return L.INSTANCE;
                        }

                        public final void invoke() {
                            this.$it.getOnConfirm().invoke();
                            this.$dismiss.invoke();
                        }
                    };
                    s0.updateRememberedValue(object2);
                }
                s0.endReplaceGroup();
                CommonDialogKt.CommonDialog(v1, v2, ((a)object1), ((a)object2), s0, 0);
            }
            s0.endReplaceGroup();
        }
        u1 u10 = s0.endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(h0, v) {
                final int $$changed;
                final h $event;

                {
                    this.$event = h0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ConsumeDialogKt.ConsumeDialog(this.$event, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    private static final DialogUiState ConsumeDialog$lambda$0(a2 a20) {
        return (DialogUiState)a20.getValue();
    }

    private static final boolean ConsumeDialog$lambda$2(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    private static final void ConsumeDialog$lambda$3(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    public static final void access$ConsumeDialog$lambda$3(D0 d00, boolean z) {
        ConsumeDialogKt.ConsumeDialog$lambda$3(d00, z);
    }
}

