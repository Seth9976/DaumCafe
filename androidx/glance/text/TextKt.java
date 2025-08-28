package androidx.glance.text;

import U7.a;
import U7.p;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.GlanceNodeKt.GlanceNode..inlined.ComposeNode.1;
import androidx.glance.b;
import androidx.glance.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;

public abstract class TextKt {
    public static final void Text(String s, y y0, m m0, int v, o o0, int v1, int v2) {
        int v3;
        o o1 = ((s)o0).startRestartGroup(0xF48067EF);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
        }
        else if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changed(y0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o1).changed(m0) ? 0x80 : 0x100);
        }
        if((v2 & 8) != 0) {
            v3 |= 0xC00;
        }
        else if((v1 & 0xC00) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x800 : 0x400);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v2 & 2) != 0) {
                    y0 = y.Companion;
                }
                if((v2 & 4) != 0) {
                    m0 = l.INSTANCE.getDefaultTextStyle();
                }
                if((v2 & 8) != 0) {
                    v = 0x7FFFFFFF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
            }
            ((s)o1).endDefaults();
            androidx.glance.text.TextKt.Text.1 textKt$Text$10 = androidx.glance.text.TextKt.Text.1.INSTANCE;
            ((s)o1).startReplaceableGroup(0xBD7CCD0A);
            ((s)o1).startReplaceableGroup(0x7076B8D0);
            if(!(((s)o1).getApplier() instanceof b)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(new GlanceNodeKt.GlanceNode..inlined.ComposeNode.1(textKt$Text$10));
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, s, androidx.glance.text.TextKt.Text.2.1.INSTANCE);
            Updater.set-impl(o2, y0, androidx.glance.text.TextKt.Text.2.2.INSTANCE);
            Updater.set-impl(o2, m0, androidx.glance.text.TextKt.Text.2.3.INSTANCE);
            androidx.glance.text.TextKt.Text.2.4 textKt$Text$2$40 = androidx.glance.text.TextKt.Text.2.4.INSTANCE;
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v)) {
                ((s)o2).updateRememberedValue(v);
                ((s)o2).apply(v, textKt$Text$2$40);
            }
            ((s)o1).endNode();
            ((s)o1).endReplaceableGroup();
            ((s)o1).endReplaceableGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, y0, m0, v, v1, v2) {
                final int $$changed;
                final int $$default;
                final int $maxLines;
                final y $modifier;
                final m $style;
                final String $text;

                {
                    this.$text = s;
                    this.$modifier = y0;
                    this.$style = m0;
                    this.$maxLines = v;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TextKt.Text(this.$text, this.$modifier, this.$style, this.$maxLines, o0, this.$$changed | 1, this.$$default);
                }
            });
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.glance.text.TextKt.Text.1 extends FunctionReferenceImpl implements a {
            public static final androidx.glance.text.TextKt.Text.1 INSTANCE;

            static {
                androidx.glance.text.TextKt.Text.1.INSTANCE = new androidx.glance.text.TextKt.Text.1();
            }

            public androidx.glance.text.TextKt.Text.1() {
                super(0, androidx.glance.text.a.class, "<init>", "<init>()V", 0);
            }

            public final androidx.glance.text.a invoke() {
                return new androidx.glance.text.a();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/text/a;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/text/a;Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.text.TextKt.Text.2.1 extends Lambda implements p {
            public static final androidx.glance.text.TextKt.Text.2.1 INSTANCE;

            static {
                androidx.glance.text.TextKt.Text.2.1.INSTANCE = new androidx.glance.text.TextKt.Text.2.1();
            }

            public androidx.glance.text.TextKt.Text.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.text.a)object0), ((String)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.text.a a0, String s) {
                a0.setText(s);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/text/a;", "Landroidx/glance/y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/text/a;Landroidx/glance/y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.text.TextKt.Text.2.2 extends Lambda implements p {
            public static final androidx.glance.text.TextKt.Text.2.2 INSTANCE;

            static {
                androidx.glance.text.TextKt.Text.2.2.INSTANCE = new androidx.glance.text.TextKt.Text.2.2();
            }

            public androidx.glance.text.TextKt.Text.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.text.a)object0), ((y)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.text.a a0, y y0) {
                a0.setModifier(y0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/text/a;", "Landroidx/glance/text/m;", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/text/a;Landroidx/glance/text/m;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.text.TextKt.Text.2.3 extends Lambda implements p {
            public static final androidx.glance.text.TextKt.Text.2.3 INSTANCE;

            static {
                androidx.glance.text.TextKt.Text.2.3.INSTANCE = new androidx.glance.text.TextKt.Text.2.3();
            }

            public androidx.glance.text.TextKt.Text.2.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.text.a)object0), ((m)object1));
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.text.a a0, m m0) {
                a0.setStyle(m0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/glance/text/a;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/glance/text/a;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.glance.text.TextKt.Text.2.4 extends Lambda implements p {
            public static final androidx.glance.text.TextKt.Text.2.4 INSTANCE;

            static {
                androidx.glance.text.TextKt.Text.2.4.INSTANCE = new androidx.glance.text.TextKt.Text.2.4();
            }

            public androidx.glance.text.TextKt.Text.2.4() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((androidx.glance.text.a)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.glance.text.a a0, int v) {
                a0.setMaxLines(v);
            }
        }

    }
}

