package com.kakao.kandinsky.crop.ui;

import U7.a;
import U7.l;
import U7.p;
import Z.k;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import com.kakao.kandinsky.crop.R.drawable;
import com.kakao.kandinsky.crop.R.string;
import com.kakao.kandinsky.crop.contract.FlipType;
import com.kakao.kandinsky.crop.contract.RotateType;
import com.kakao.kandinsky.designsystem.common.MenuButtonKt;
import com.kakao.kandinsky.designsystem.common.MenuListKt;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A;\u0010\u0006\u001A\u00020\u00022\u0014\b\u0002\u0010\u0003\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0014\b\u0002\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/Function1;", "Lcom/kakao/kandinsky/crop/contract/RotateType;", "Lkotlin/L;", "onClickRotate", "Lcom/kakao/kandinsky/crop/contract/FlipType;", "onClickFlip", "RotateMenu", "(LU7/l;LU7/l;Landroidx/compose/runtime/o;II)V", "crop_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class RotateMenuKt {
    public static final void RotateMenu(l l0, l l1, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xF516D208);
        if((v1 & 1) == 0) {
            v2 = (v & 14) == 0 ? (((s)o1).changedInstance(l0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x70) == 0) {
            v2 |= (((s)o1).changedInstance(l1) ? 0x20 : 16);
        }
        if((v2 & 91) != 18 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                l0 = com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.1.INSTANCE;
            }
            if((v1 & 2) != 0) {
                l1 = com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.2.INSTANCE;
            }
            MenuListKt.MenuList(null, null, b.rememberComposableLambda(-1426218020, true, new p(l0, l1) {
                final l $onClickFlip;
                final l $onClickRotate;

                {
                    this.$onClickRotate = l0;
                    this.$onClickFlip = l1;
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
                    int v1 = drawable.rotate_90;
                    String s = k.stringResource(string.crop_rotate_90, o0, 0);
                    s s1 = (s)o0;
                    s1.startReplaceGroup(13320805);
                    boolean z = s1.changed(this.$onClickRotate);
                    l l0 = this.$onClickRotate;
                    Object object0 = s1.rememberedValue();
                    if(z || object0 == o.Companion.getEmpty()) {
                        object0 = new a() {
                            final l $onClickRotate;

                            {
                                this.$onClickRotate = l0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                this.$onClickRotate.invoke(RotateType.Right);
                            }
                        };
                        s1.updateRememberedValue(object0);
                    }
                    s1.endReplaceGroup();
                    MenuButtonKt.MenuIconTextButton(v1, s, ((a)object0), s1, 0);
                    int v2 = drawable.horizontal_flip;
                    String s2 = k.stringResource(string.crop_horizontal_flip, s1, 0);
                    s1.startReplaceGroup(13321025);
                    boolean z1 = s1.changed(this.$onClickFlip);
                    l l1 = this.$onClickFlip;
                    Object object1 = s1.rememberedValue();
                    if(z1 || object1 == o.Companion.getEmpty()) {
                        object1 = new a() {
                            final l $onClickFlip;

                            {
                                this.$onClickFlip = l0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                this.$onClickFlip.invoke(FlipType.Horizontal);
                            }
                        };
                        s1.updateRememberedValue(object1);
                    }
                    s1.endReplaceGroup();
                    MenuButtonKt.MenuIconTextButton(v2, s2, ((a)object1), s1, 0);
                    int v3 = drawable.vertical_flip;
                    String s3 = k.stringResource(string.crop_vertical_flip, s1, 0);
                    s1.startReplaceGroup(0xCB441A);
                    boolean z2 = s1.changed(this.$onClickFlip);
                    l l2 = this.$onClickFlip;
                    Object object2 = s1.rememberedValue();
                    if(z2 || object2 == o.Companion.getEmpty()) {
                        object2 = new a() {
                            final l $onClickFlip;

                            {
                                this.$onClickFlip = l0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                this.$onClickFlip.invoke(FlipType.Vertical);
                            }
                        };
                        s1.updateRememberedValue(object2);
                    }
                    s1.endReplaceGroup();
                    MenuButtonKt.MenuIconTextButton(v3, s3, ((a)object2), s1, 0);
                }
            }, o1, 54), o1, 0x180, 3);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(l0, l1, v, v1) {
                final int $$changed;
                final int $$default;
                final l $onClickFlip;
                final l $onClickRotate;

                {
                    this.$onClickRotate = l0;
                    this.$onClickFlip = l1;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    RotateMenuKt.RotateMenu(this.$onClickRotate, this.$onClickFlip, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.1 INSTANCE;

            static {
                com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.1.INSTANCE = new com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.1();
            }

            public com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((RotateType)object0));
                return L.INSTANCE;
            }

            public final void invoke(RotateType rotateType0) {
                A.checkNotNullParameter(rotateType0, "it");
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.2 extends Lambda implements l {
            public static final com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.2 INSTANCE;

            static {
                com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.2.INSTANCE = new com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.2();
            }

            public com.kakao.kandinsky.crop.ui.RotateMenuKt.RotateMenu.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((FlipType)object0));
                return L.INSTANCE;
            }

            public final void invoke(FlipType flipType0) {
                A.checkNotNullParameter(flipType0, "it");
            }
        }

    }
}

