package androidx.compose.foundation.text;

import U7.a;
import U7.p;
import androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.i;
import androidx.compose.foundation.contextmenu.j;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState_androidKt;
import androidx.compose.foundation.text.selection.SelectionManager;
import androidx.compose.foundation.text.selection.SelectionManager_androidKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.L;

public abstract class ContextMenu_androidKt {
    public static final void ContextMenuArea(TextFieldSelectionState textFieldSelectionState0, boolean z, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x7D608533);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(textFieldSelectionState0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new i(null, 1, null);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new a(((i)object0)) {
                    final i $state;

                    {
                        this.$state = i0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        j.close(this.$state);
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ContextMenuArea_androidKt.ContextMenuArea(((i)object0), ((a)object1), TextFieldSelectionState_androidKt.contextMenuBuilder(textFieldSelectionState0, ((i)object0)), null, z, p0, ((s)o1), 0xE000 & v1 << 9 | 54 | v1 << 9 & 0x70000, 8);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(textFieldSelectionState0, z, p0, v) {
                final int $$changed;
                final p $content;
                final boolean $enabled;
                final TextFieldSelectionState $selectionState;

                {
                    this.$selectionState = textFieldSelectionState0;
                    this.$enabled = z;
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ContextMenu_androidKt.ContextMenuArea(this.$selectionState, this.$enabled, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void ContextMenuArea(SelectionManager selectionManager0, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(605522716);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(selectionManager0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new i(null, 1, null);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new a(((i)object0)) {
                    final i $state;

                    {
                        this.$state = i0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        j.close(this.$state);
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ContextMenuArea_androidKt.ContextMenuArea(((i)object0), ((a)object1), SelectionManager_androidKt.contextMenuBuilder(selectionManager0, ((i)object0)), null, false, p0, ((s)o1), v1 << 12 & 0x70000 | 54, 24);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(selectionManager0, p0, v) {
                final int $$changed;
                final p $content;
                final SelectionManager $manager;

                {
                    this.$manager = selectionManager0;
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ContextMenu_androidKt.ContextMenuArea(this.$manager, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void ContextMenuArea(TextFieldSelectionManager textFieldSelectionManager0, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x89A76B73);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(textFieldSelectionManager0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new i(null, 1, null);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new a(((i)object0)) {
                    final i $state;

                    {
                        this.$state = i0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        j.close(this.$state);
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            ContextMenuArea_androidKt.ContextMenuArea(((i)object0), ((a)object1), TextFieldSelectionManager_androidKt.contextMenuBuilder(textFieldSelectionManager0, ((i)object0)), null, textFieldSelectionManager0.getEnabled(), p0, ((s)o1), v1 << 12 & 0x70000 | 54, 8);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(textFieldSelectionManager0, p0, v) {
                final int $$changed;
                final p $content;
                final TextFieldSelectionManager $manager;

                {
                    this.$manager = textFieldSelectionManager0;
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    ContextMenu_androidKt.ContextMenuArea(this.$manager, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void TextItem(ContextMenuScope contextMenuScope0, i i0, TextContextMenuItems textContextMenuItems0, boolean z, a a0) {
        ContextMenuScope.item$default(contextMenuScope0, new p(textContextMenuItems0) {
            final TextContextMenuItems $label;

            {
                this.$label = textContextMenuItems0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((o)object0), ((Number)object1).intValue());
            }

            public final String invoke(o o0, int v) {
                ((s)o0).startReplaceGroup(-1451087197);
                String s = this.$label.resolvedString(((s)o0), 0);
                ((s)o0).endReplaceGroup();
                return s;
            }
        }, null, z, null, new a(a0, i0) {
            final a $operation;
            final i $state;

            {
                this.$operation = a0;
                this.$state = i0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                this.$operation.invoke();
                j.close(this.$state);
            }
        }, 10, null);
    }
}

