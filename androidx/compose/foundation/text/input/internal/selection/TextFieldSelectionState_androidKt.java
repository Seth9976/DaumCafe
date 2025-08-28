package androidx.compose.foundation.text.input.internal.selection;

import U7.a;
import U7.l;
import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.i;
import androidx.compose.foundation.contextmenu.j;
import androidx.compose.foundation.text.TextContextMenuItems;
import kotlin.L;

public abstract class TextFieldSelectionState_androidKt {
    public static final l contextMenuBuilder(TextFieldSelectionState textFieldSelectionState0, i i0) {
        return new l(i0, textFieldSelectionState0) {
            final i $state;
            final TextFieldSelectionState $this_contextMenuBuilder;

            {
                this.$state = i0;
                this.$this_contextMenuBuilder = textFieldSelectionState0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ContextMenuScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(ContextMenuScope contextMenuScope0) {
                boolean z = this.$this_contextMenuBuilder.canCut();
                ContextMenuScope.item$default(contextMenuScope0, new androidx.compose.foundation.text.ContextMenu_androidKt.TextItem.1(TextContextMenuItems.Cut), null, z, null, new a(this.$this_contextMenuBuilder) {
                    final i $state;
                    final TextFieldSelectionState $this_contextMenuBuilder$inlined;

                    {
                        this.$state = i0;
                        this.$this_contextMenuBuilder$inlined = textFieldSelectionState0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$this_contextMenuBuilder$inlined.cut();
                        j.close(this.$state);
                    }
                }, 10, null);
                boolean z1 = this.$this_contextMenuBuilder.canCopy();
                ContextMenuScope.item$default(contextMenuScope0, new androidx.compose.foundation.text.ContextMenu_androidKt.TextItem.1(TextContextMenuItems.Copy), null, z1, null, new a(this.$this_contextMenuBuilder) {
                    final i $state;
                    final TextFieldSelectionState $this_contextMenuBuilder$inlined;

                    {
                        this.$state = i0;
                        this.$this_contextMenuBuilder$inlined = textFieldSelectionState0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$this_contextMenuBuilder$inlined.copy(false);
                        j.close(this.$state);
                    }
                }, 10, null);
                boolean z2 = this.$this_contextMenuBuilder.canPaste();
                ContextMenuScope.item$default(contextMenuScope0, new androidx.compose.foundation.text.ContextMenu_androidKt.TextItem.1(TextContextMenuItems.Paste), null, z2, null, new a(this.$this_contextMenuBuilder) {
                    final i $state;
                    final TextFieldSelectionState $this_contextMenuBuilder$inlined;

                    {
                        this.$state = i0;
                        this.$this_contextMenuBuilder$inlined = textFieldSelectionState0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$this_contextMenuBuilder$inlined.paste();
                        j.close(this.$state);
                    }
                }, 10, null);
                boolean z3 = this.$this_contextMenuBuilder.canSelectAll();
                ContextMenuScope.item$default(contextMenuScope0, new androidx.compose.foundation.text.ContextMenu_androidKt.TextItem.1(TextContextMenuItems.SelectAll), null, z3, null, new a(this.$this_contextMenuBuilder) {
                    final i $state;
                    final TextFieldSelectionState $this_contextMenuBuilder$inlined;

                    {
                        this.$state = i0;
                        this.$this_contextMenuBuilder$inlined = textFieldSelectionState0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$this_contextMenuBuilder$inlined.selectAll();
                        j.close(this.$state);
                    }
                }, 10, null);
            }
        };
    }
}

