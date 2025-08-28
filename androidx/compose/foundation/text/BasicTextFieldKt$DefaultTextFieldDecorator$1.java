package androidx.compose.foundation.text;

import U7.p;
import androidx.compose.foundation.text.input.n;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import com.google.common.base.z;
import kotlin.L;

public final class BasicTextFieldKt.DefaultTextFieldDecorator.1 implements n {
    public static final BasicTextFieldKt.DefaultTextFieldDecorator.1 INSTANCE;

    static {
        BasicTextFieldKt.DefaultTextFieldDecorator.1.INSTANCE = new BasicTextFieldKt.DefaultTextFieldDecorator.1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.foundation.text.input.n
    public final void Decoration(p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-1669748801);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(p0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(this) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            boolean z = !z.A(p0, o1, v1 & 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(p0, v) {
                final int $$changed;
                final p $it;
                final BasicTextFieldKt.DefaultTextFieldDecorator.1 $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = basicTextFieldKt$DefaultTextFieldDecorator$10;
                    this.$it = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.Decoration(this.$it, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

