package com.kakao.kandinsky.signature.ui;

import U7.a;
import U7.l;
import U7.p;
import Z.k;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import com.kakao.kandinsky.designsystem.common.MenuButtonKt;
import com.kakao.kandinsky.designsystem.common.MenuListKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A-\u0010\u0005\u001A\u00020\u00032\b\u0010\u0001\u001A\u0004\u0018\u00010\u00002\u0012\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/kandinsky/signature/ui/SignatureMenu;", "selected", "Lkotlin/Function1;", "Lkotlin/L;", "onClick", "SignatureMenu", "(Lcom/kakao/kandinsky/signature/ui/SignatureMenu;LU7/l;Landroidx/compose/runtime/o;I)V", "signature_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class SignatureMenuKt {
    public static final void SignatureMenu(SignatureMenu signatureMenu0, l l0, o o0, int v) {
        A.checkNotNullParameter(l0, "onClick");
        o o1 = ((s)o0).startRestartGroup(0x335A1AEA);
        int v1 = (v & 14) == 0 ? (((s)o1).changed(signatureMenu0) ? 4 : 2) | v : v;
        if((v & 0x70) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 91) != 18 || !((s)o1).getSkipping()) {
            MenuListKt.MenuList(null, null, b.rememberComposableLambda(396551830, true, new p(signatureMenu0, l0) {
                final l $onClick;
                final SignatureMenu $selected;

                {
                    this.$selected = signatureMenu0;
                    this.$onClick = l0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 11) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    SignatureMenu signatureMenu0 = this.$selected;
                    l l0 = this.$onClick;
                    for(Object object0: SignatureMenu.getEntries()) {
                        SignatureMenu signatureMenu1 = (SignatureMenu)object0;
                        int v1 = signatureMenu1.getIconResId();
                        boolean z = false;
                        String s = k.stringResource(signatureMenu1.getTitleResId(), o0, 0);
                        if(signatureMenu0 == signatureMenu1) {
                            z = true;
                        }
                        ((s)o0).startReplaceGroup(0xEE6FCE94);
                        boolean z1 = ((s)o0).changed(l0);
                        boolean z2 = ((s)o0).changed(signatureMenu1);
                        Object object1 = ((s)o0).rememberedValue();
                        if((z1 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                            object1 = new a(signatureMenu1) {
                                final SignatureMenu $menu;
                                final l $onClick;

                                {
                                    this.$onClick = l0;
                                    this.$menu = signatureMenu0;
                                    super(0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    this.invoke();
                                    return L.INSTANCE;
                                }

                                public final void invoke() {
                                    this.$onClick.invoke(this.$menu);
                                }
                            };
                            ((s)o0).updateRememberedValue(object1);
                        }
                        ((s)o0).endReplaceGroup();
                        MenuButtonKt.MenuIconTextToggleButton(v1, s, z, ((a)object1), ((s)o0), 0);
                    }
                }
            }, o1, 54), o1, 0x180, 3);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(signatureMenu0, l0, v) {
                final int $$changed;
                final l $onClick;
                final SignatureMenu $selected;

                {
                    this.$selected = signatureMenu0;
                    this.$onClick = l0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    SignatureMenuKt.SignatureMenu(this.$selected, this.$onClick, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }
}

