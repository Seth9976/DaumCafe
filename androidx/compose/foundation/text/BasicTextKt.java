package androidx.compose.foundation.text;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.SelectionController;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.foundation.text.selection.I;
import androidx.compose.foundation.text.selection.K;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.foundation.text.selection.W;
import androidx.compose.foundation.text.selection.X;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.k;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.w;
import com.google.common.base.z;
import g0.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.f;
import kotlin.jvm.internal.A;

public abstract class BasicTextKt {
    @f
    public static final void BasicText-4YKlhWE(i i0, w w0, k0 k00, l l0, int v, boolean z, int v1, Map map0, o o0, int v2, int v3) {
        Map map1;
        int v6;
        l l1;
        k0 k02;
        int v5;
        boolean z1;
        w w1;
        k0 k01;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0xD9570F18);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
            k01 = k00;
        }
        else if((v2 & 0x180) == 0) {
            k01 = k00;
            v4 |= (((s)o1).changed(k01) ? 0x100 : 0x80);
        }
        else {
            k01 = k00;
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((0x30000 & v2) == 0) {
            v4 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100000 : 0x80000);
        }
        if((v3 & 0x80) != 0) {
            v4 |= 0xC00000;
        }
        else if((v2 & 0xC00000) == 0) {
            v4 |= (((s)o1).changedInstance(map0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v4) != 4793490 || !((s)o1).getSkipping()) {
            w w2 = (v3 & 2) == 0 ? w0 : w.Companion;
            if((v3 & 4) != 0) {
                k01 = k0.Companion.getDefault();
            }
            l1 = (v3 & 8) == 0 ? l0 : null;
            v6 = (v3 & 16) == 0 ? v : Q.Companion.getClip-gIe3tQ8();
            z1 = (v3 & 0x20) == 0 ? z : true;
            v5 = (v3 & 0x40) == 0 ? v1 : 0x7FFFFFFF;
            Map map2 = (v3 & 0x80) == 0 ? map0 : G0.emptyMap();
            BasicTextKt.BasicText-RWo7tUw(i0, w2, k01, l1, v6, z1, v5, 1, map2, null, o1, v4 & 14 | 0xC00000 | v4 & 0x70 | v4 & 0x380 | v4 & 0x1C00 | 0xE000 & v4 | 0x70000 & v4 | 0x380000 & v4 | v4 << 3 & 0xE000000, 0x200);
            w1 = w2;
            k02 = k01;
            map1 = map2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z1 = z;
            v5 = v1;
            k02 = k01;
            l1 = l0;
            v6 = v;
            map1 = map0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(i0, w1, k02, l1, v6, z1, v5, map1, v2, v3) {
                final int $$changed;
                final int $$default;
                final Map $inlineContent;
                final int $maxLines;
                final w $modifier;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final i $text;

                {
                    this.$text = i0;
                    this.$modifier = w0;
                    this.$style = k00;
                    this.$onTextLayout = l0;
                    this.$overflow = v;
                    this.$softWrap = z;
                    this.$maxLines = v1;
                    this.$inlineContent = map0;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BasicTextKt.BasicText-4YKlhWE(this.$text, this.$modifier, this.$style, this.$onTextLayout, this.$overflow, this.$softWrap, this.$maxLines, this.$inlineContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void BasicText-4YKlhWE(String s, w w0, k0 k00, l l0, int v, boolean z, int v1, int v2, o o0, int v3, int v4) {
        int v8;
        int v7;
        l l1;
        k0 k02;
        int v6;
        boolean z1;
        w w1;
        k0 k01;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0x5BF3FBC9);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
            k01 = k00;
        }
        else if((v3 & 0x180) == 0) {
            k01 = k00;
            v5 |= (((s)o1).changed(k01) ? 0x100 : 0x80);
        }
        else {
            k01 = k00;
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v5 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(v1) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v5 |= (((s)o1).changed(v2) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v5) != 4793490 || !((s)o1).getSkipping()) {
            w w2 = (v4 & 2) == 0 ? w0 : w.Companion;
            if((v4 & 4) != 0) {
                k01 = k0.Companion.getDefault();
            }
            l1 = (v4 & 8) == 0 ? l0 : null;
            v7 = (v4 & 16) == 0 ? v : Q.Companion.getClip-gIe3tQ8();
            int v9 = 1;
            boolean z2 = (v4 & 0x20) == 0 ? z : true;
            int v10 = (v4 & 0x40) == 0 ? v1 : 0x7FFFFFFF;
            if((v4 & 0x80) == 0) {
                v9 = v2;
            }
            BasicTextKt.BasicText-VhcvRP8(s, w2, k01, l1, v7, z2, v10, v9, null, o1, v5 & 0x1FFFFFE, 0x100);
            w1 = w2;
            k02 = k01;
            v8 = v9;
            z1 = z2;
            v6 = v10;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z1 = z;
            v6 = v1;
            k02 = k01;
            l1 = l0;
            v7 = v;
            v8 = v2;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, w1, k02, l1, v7, z1, v6, v8, v3, v4) {
                final int $$changed;
                final int $$default;
                final int $maxLines;
                final int $minLines;
                final w $modifier;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final String $text;

                {
                    this.$text = s;
                    this.$modifier = w0;
                    this.$style = k00;
                    this.$onTextLayout = l0;
                    this.$overflow = v;
                    this.$softWrap = z;
                    this.$maxLines = v1;
                    this.$minLines = v2;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BasicTextKt.BasicText-4YKlhWE(this.$text, this.$modifier, this.$style, this.$onTextLayout, this.$overflow, this.$softWrap, this.$maxLines, this.$minLines, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void BasicText-BpD7jsM(String s, w w0, k0 k00, l l0, int v, boolean z, int v1, o o0, int v2, int v3) {
        boolean z1;
        int v6;
        l l1;
        k0 k01;
        w w2;
        int v5;
        w w1;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x3CF10926);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
            w1 = w0;
        }
        else if((v2 & 0x30) == 0) {
            w1 = w0;
            v4 |= (((s)o1).changed(w1) ? 0x20 : 16);
        }
        else {
            w1 = w0;
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(k00) ? 0x100 : 0x80);
        }
        if((v3 & 8) != 0) {
            v4 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v3 & 16) != 0) {
            v4 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v3 & 0x20) != 0) {
            v4 |= 0x30000;
        }
        else if((0x30000 & v2) == 0) {
            v4 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v4) != 0x92492 || !((s)o1).getSkipping()) {
            if((v3 & 2) != 0) {
                w1 = w.Companion;
            }
            k0 k02 = (v3 & 4) == 0 ? k00 : k0.Companion.getDefault();
            l l2 = (v3 & 8) == 0 ? l0 : null;
            int v7 = (v3 & 16) == 0 ? v : Q.Companion.getClip-gIe3tQ8();
            boolean z2 = (v3 & 0x20) == 0 ? z : true;
            v5 = (v3 & 0x40) == 0 ? v1 : 0x7FFFFFFF;
            BasicTextKt.BasicText-VhcvRP8(s, w1, k02, l2, v7, z2, v5, 1, null, o1, v4 & 14 | 0xC00000 | v4 & 0x70 | v4 & 0x380 | v4 & 0x1C00 | 0xE000 & v4 | 0x70000 & v4 | v4 & 0x380000, 0x100);
            w2 = w1;
            z1 = z2;
            v6 = v7;
            l1 = l2;
            k01 = k02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v5 = v1;
            w2 = w1;
            k01 = k00;
            l1 = l0;
            v6 = v;
            z1 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, w2, k01, l1, v6, z1, v5, v2, v3) {
                final int $$changed;
                final int $$default;
                final int $maxLines;
                final w $modifier;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final String $text;

                {
                    this.$text = s;
                    this.$modifier = w0;
                    this.$style = k00;
                    this.$onTextLayout = l0;
                    this.$overflow = v;
                    this.$softWrap = z;
                    this.$maxLines = v1;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BasicTextKt.BasicText-BpD7jsM(this.$text, this.$modifier, this.$style, this.$onTextLayout, this.$overflow, this.$softWrap, this.$maxLines, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void BasicText-RWo7tUw(i i0, w w0, k0 k00, l l0, int v, boolean z, int v1, int v2, Map map0, i0 i00, o o0, int v3, int v4) {
        int v8;
        i0 i01;
        Map map1;
        int v7;
        int v6;
        boolean z1;
        l l1;
        k0 k01;
        w w1;
        int v15;
        int v14;
        SelectionController selectionController0;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0xC08FFDC4);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v5 |= (((s)o1).changed(k00) ? 0x100 : 0x80);
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v5 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v5 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(v1) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v5 |= (((s)o1).changed(v2) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v3 & 0x6000000) == 0) {
            v5 |= (((s)o1).changedInstance(map0) ? 0x4000000 : 0x2000000);
        }
        if((v4 & 0x200) != 0) {
            v5 |= 0x30000000;
        }
        else if((v3 & 0x30000000) == 0) {
            v5 |= (((s)o1).changedInstance(i00) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v5) != 306783378 || !((s)o1).getSkipping()) {
            w w2 = (v4 & 2) == 0 ? w0 : w.Companion;
            k0 k02 = (v4 & 4) == 0 ? k00 : k0.Companion.getDefault();
            l l2 = (v4 & 8) == 0 ? l0 : null;
            int v9 = (v4 & 16) == 0 ? v : Q.Companion.getClip-gIe3tQ8();
            boolean z2 = true;
            boolean z3 = (v4 & 0x20) == 0 ? z : true;
            int v10 = (v4 & 0x40) == 0 ? v1 : 0x7FFFFFFF;
            int v11 = (v4 & 0x80) == 0 ? v2 : 1;
            Map map2 = (v4 & 0x100) == 0 ? map0 : G0.emptyMap();
            i0 i02 = (v4 & 0x200) == 0 ? i00 : null;
            HeightInLinesModifierKt.validateMinMaxLines(v11, v10);
            I i1 = (I)((s)o1).consume(K.getLocalSelectionRegistrar());
            if(i1 == null) {
                ((s)o1).startReplaceGroup(0xA18EF1BA);
                ((s)o1).endReplaceGroup();
                selectionController0 = null;
            }
            else {
                ((s)o1).startReplaceGroup(0xA187127C);
                long v12 = ((W)((s)o1).consume(X.getLocalTextSelectionColors())).getBackgroundColor-0d7_KjU();
                Object[] arr_object = {i1};
                androidx.compose.runtime.saveable.i i2 = k.Saver(new BasicTextKt.selectionIdSaver.1(i1), BasicTextKt.selectionIdSaver.2.INSTANCE);
                boolean z4 = ((s)o1).changedInstance(i1);
                Object object0 = ((s)o1).rememberedValue();
                if(z4 || object0 == o.Companion.getEmpty()) {
                    object0 = new a(i1) {
                        final I $selectionRegistrar;

                        {
                            this.$selectionRegistrar = i0;
                            super(0);
                        }

                        public final Long invoke() {
                            return ((SelectionRegistrarImpl)this.$selectionRegistrar).nextSelectableId();
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    };
                    ((s)o1).updateRememberedValue(object0);
                }
                long v13 = ((Number)RememberSaveableKt.rememberSaveable(arr_object, i2, null, ((a)object0), ((s)o1), 0, 4)).longValue();
                boolean z5 = ((s)o1).changed(v13);
                boolean z6 = ((s)o1).changed(i1);
                boolean z7 = ((s)o1).changed(v12);
                Object object1 = ((s)o1).rememberedValue();
                if((z5 | z6 | z7) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new SelectionController(v13, i1, v12, null, 8, null);
                    ((s)o1).updateRememberedValue(object1);
                }
                ((s)o1).endReplaceGroup();
                selectionController0 = (SelectionController)object1;
            }
            boolean z8 = AnnotatedStringResolveInlineContentKt.hasInlineContent(i0);
            if(z8 || androidx.compose.foundation.text.modifiers.p.hasLinks(i0)) {
                v14 = v11;
                v15 = v10;
                ((s)o1).startReplaceGroup(0xA19F5B70);
                if((v5 & 14) != 4) {
                    z2 = false;
                }
                Object object2 = ((s)o1).rememberedValue();
                if(z2 || object2 == o.Companion.getEmpty()) {
                    object2 = S1.mutableStateOf$default(i0, null, 2, null);
                    ((s)o1).updateRememberedValue(object2);
                }
                Object object3 = ((D0)object2).getValue();
                Object object4 = ((s)o1).consume(CompositionLocalsKt.getLocalFontFamilyResolver());
                boolean z9 = ((s)o1).changed(((D0)object2));
                Object object5 = ((s)o1).rememberedValue();
                if(z9 || object5 == o.Companion.getEmpty()) {
                    object5 = new l(((D0)object2)) {
                        final D0 $displayedText$delegate;

                        {
                            this.$displayedText$delegate = d00;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((androidx.compose.foundation.text.modifiers.o)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(androidx.compose.foundation.text.modifiers.o o0) {
                            BasicTextKt.access$BasicText_RWo7tUw$lambda$6(this.$displayedText$delegate, (o0.isShowingSubstitution() ? o0.getSubstitution() : o0.getOriginal()));
                        }
                    };
                    ((s)o1).updateRememberedValue(object5);
                }
                BasicTextKt.a(w2, ((i)object3), l2, z8, map2, k02, v9, z3, v15, v14, ((androidx.compose.ui.text.font.s)object4), selectionController0, i02, ((l)object5), ((s)o1), v5 >> 3 & 910 | v5 >> 12 & 0xE000 | v5 << 9 & 0x70000 | 0x380000 & v5 << 6 | 0x1C00000 & v5 << 6 | 0xE000000 & v5 << 6 | v5 << 6 & 0x70000000, v5 >> 21 & 0x380, 0);
            }
            else {
                ((s)o1).startReplaceGroup(0xA19195CB);
                v14 = v11;
                v15 = v10;
                w w3 = BasicTextKt.b(w0.graphicsLayer-Ap8cVGQ$default(w2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFFF, null), i0, k02, l2, v9, z3, v10, v11, ((androidx.compose.ui.text.font.s)((s)o1).consume(CompositionLocalsKt.getLocalFontFamilyResolver())), null, null, selectionController0, i02, null);
                androidx.compose.foundation.text.o o2 = androidx.compose.foundation.text.o.INSTANCE;
                int v16 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
                w w4 = n.materializeModifier(((s)o1), w3);
                F f0 = ((s)o1).getCurrentCompositionLocalMap();
                androidx.compose.ui.node.f f1 = g.Companion;
                a a0 = f1.getConstructor();
                if(((s)o1).getApplier() == null) {
                    androidx.compose.runtime.k.invalidApplier();
                }
                ((s)o1).startReusableNode();
                if(((s)o1).getInserting()) {
                    ((s)o1).createNode(a0);
                }
                else {
                    ((s)o1).useNode();
                }
                o o3 = Updater.constructor-impl(((s)o1));
                Updater.set-impl(o3, o2, f1.getSetMeasurePolicy());
                Updater.set-impl(o3, f0, f1.getSetResolvedCompositionLocals());
                Updater.set-impl(o3, w4, f1.getSetModifier());
                p p0 = f1.getSetCompositeKeyHash();
                if(((s)o3).getInserting() || !A.areEqual(((s)o3).rememberedValue(), v16)) {
                    z.w(v16, ((s)o3), v16, p0);
                }
                ((s)o1).endNode();
            }
            ((s)o1).endReplaceGroup();
            v7 = v14;
            v6 = v15;
            w1 = w2;
            k01 = k02;
            l1 = l2;
            v8 = v9;
            z1 = z3;
            map1 = map2;
            i01 = i02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            k01 = k00;
            l1 = l0;
            z1 = z;
            v6 = v1;
            v7 = v2;
            map1 = map0;
            i01 = i00;
            v8 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(i0, w1, k01, l1, v8, z1, v6, v7, map1, i01, v3, v4) {
                final int $$changed;
                final int $$default;
                final i0 $color;
                final Map $inlineContent;
                final int $maxLines;
                final int $minLines;
                final w $modifier;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final i $text;

                {
                    this.$text = i0;
                    this.$modifier = w0;
                    this.$style = k00;
                    this.$onTextLayout = l0;
                    this.$overflow = v;
                    this.$softWrap = z;
                    this.$maxLines = v1;
                    this.$minLines = v2;
                    this.$inlineContent = map0;
                    this.$color = i00;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BasicTextKt.BasicText-RWo7tUw(this.$text, this.$modifier, this.$style, this.$onTextLayout, this.$overflow, this.$softWrap, this.$maxLines, this.$minLines, this.$inlineContent, this.$color, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void BasicText-VhcvRP8(i i0, w w0, k0 k00, l l0, int v, boolean z, int v1, int v2, Map map0, o o0, int v3, int v4) {
        int v8;
        l l1;
        Map map1;
        int v7;
        int v6;
        boolean z1;
        k0 k01;
        w w1;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0x32BF773B);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v5 |= (((s)o1).changed(k00) ? 0x100 : 0x80);
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v5 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(v1) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v5 |= (((s)o1).changed(v2) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v3 & 0x6000000) == 0) {
            v5 |= (((s)o1).changedInstance(map0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v5) != 0x2492492 || !((s)o1).getSkipping()) {
            w w2 = (v4 & 2) == 0 ? w0 : w.Companion;
            k0 k02 = (v4 & 4) == 0 ? k00 : k0.Companion.getDefault();
            l l2 = (v4 & 8) == 0 ? l0 : null;
            int v9 = (v4 & 16) == 0 ? v : Q.Companion.getClip-gIe3tQ8();
            v7 = 1;
            boolean z2 = (v4 & 0x20) == 0 ? z : true;
            int v10 = (v4 & 0x40) == 0 ? v1 : 0x7FFFFFFF;
            if((v4 & 0x80) == 0) {
                v7 = v2;
            }
            Map map2 = (v4 & 0x100) == 0 ? map0 : G0.emptyMap();
            BasicTextKt.BasicText-RWo7tUw(i0, w2, k02, l2, v9, z2, v10, v7, map2, null, o1, v5 & 0xFFFFFFE, 0x200);
            w1 = w2;
            k01 = k02;
            l1 = l2;
            v8 = v9;
            z1 = z2;
            v6 = v10;
            map1 = map2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            k01 = k00;
            z1 = z;
            v6 = v1;
            v7 = v2;
            map1 = map0;
            l1 = l0;
            v8 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(i0, w1, k01, l1, v8, z1, v6, v7, map1, v3, v4) {
                final int $$changed;
                final int $$default;
                final Map $inlineContent;
                final int $maxLines;
                final int $minLines;
                final w $modifier;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final i $text;

                {
                    this.$text = i0;
                    this.$modifier = w0;
                    this.$style = k00;
                    this.$onTextLayout = l0;
                    this.$overflow = v;
                    this.$softWrap = z;
                    this.$maxLines = v1;
                    this.$minLines = v2;
                    this.$inlineContent = map0;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BasicTextKt.BasicText-VhcvRP8(this.$text, this.$modifier, this.$style, this.$onTextLayout, this.$overflow, this.$softWrap, this.$maxLines, this.$minLines, this.$inlineContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void BasicText-VhcvRP8(String s, w w0, k0 k00, l l0, int v, boolean z, int v1, int v2, i0 i00, o o0, int v3, int v4) {
        int v8;
        l l1;
        i0 i01;
        int v7;
        int v6;
        boolean z1;
        k0 k01;
        w w1;
        w w3;
        int v14;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0xB94271D2);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v5 |= (((s)o1).changed(k00) ? 0x100 : 0x80);
        }
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v5 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changed(z) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(v1) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v5 |= (((s)o1).changed(v2) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v3 & 0x6000000) == 0) {
            v5 |= (((s)o1).changedInstance(i00) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v5) != 0x2492492 || !((s)o1).getSkipping()) {
            w w2 = (v4 & 2) == 0 ? w0 : w.Companion;
            k0 k02 = (v4 & 4) == 0 ? k00 : k0.Companion.getDefault();
            SelectionController selectionController0 = null;
            l l2 = (v4 & 8) == 0 ? l0 : null;
            int v9 = (v4 & 16) == 0 ? v : Q.Companion.getClip-gIe3tQ8();
            int v10 = 1;
            boolean z2 = (v4 & 0x20) == 0 ? z : true;
            int v11 = (v4 & 0x40) == 0 ? v1 : 0x7FFFFFFF;
            if((v4 & 0x80) == 0) {
                v10 = v2;
            }
            i0 i02 = (v4 & 0x100) == 0 ? i00 : null;
            HeightInLinesModifierKt.validateMinMaxLines(v10, v11);
            s s1 = (s)o1;
            I i0 = (I)s1.consume(K.getLocalSelectionRegistrar());
            if(i0 == null) {
                s1.startReplaceGroup(-1588686502);
                s1.endReplaceGroup();
            }
            else {
                s1.startReplaceGroup(-1589202404);
                long v12 = ((W)s1.consume(X.getLocalTextSelectionColors())).getBackgroundColor-0d7_KjU();
                Object[] arr_object = {i0};
                androidx.compose.runtime.saveable.i i1 = k.Saver(new BasicTextKt.selectionIdSaver.1(i0), BasicTextKt.selectionIdSaver.2.INSTANCE);
                boolean z3 = s1.changedInstance(i0);
                Object object0 = s1.rememberedValue();
                if(z3 || object0 == o.Companion.getEmpty()) {
                    object0 = new a(i0) {
                        final I $selectionRegistrar;

                        {
                            this.$selectionRegistrar = i0;
                            super(0);
                        }

                        public final Long invoke() {
                            return ((SelectionRegistrarImpl)this.$selectionRegistrar).nextSelectableId();
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    };
                    s1.updateRememberedValue(object0);
                }
                long v13 = ((Number)RememberSaveableKt.rememberSaveable(arr_object, i1, null, ((a)object0), s1, 0, 4)).longValue();
                boolean z4 = s1.changed(v13);
                boolean z5 = s1.changed(i0);
                boolean z6 = s1.changed(v12);
                Object object1 = s1.rememberedValue();
                if((z4 | z5 | z6) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new SelectionController(v13, i0, v12, null, 8, null);
                    s1.updateRememberedValue(object1);
                }
                s1.endReplaceGroup();
                selectionController0 = (SelectionController)object1;
            }
            if(selectionController0 == null && l2 == null) {
                s1.startReplaceGroup(0xA15B1521);
                v14 = v11;
                w3 = w0.graphicsLayer-Ap8cVGQ$default(w2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFFF, null).then(new TextStringSimpleElement(s, k02, ((androidx.compose.ui.text.font.s)s1.consume(CompositionLocalsKt.getLocalFontFamilyResolver())), v9, z2, v14, v10, i02, null));
            }
            else {
                v14 = v11;
                s1.startReplaceGroup(0xA1506FAC);
                w3 = BasicTextKt.b(w0.graphicsLayer-Ap8cVGQ$default(w2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFFF, null), new i(s, null, null, 6, null), k02, l2, v9, z2, v14, v10, ((androidx.compose.ui.text.font.s)s1.consume(CompositionLocalsKt.getLocalFontFamilyResolver())), null, null, selectionController0, i02, null);
            }
            s1.endReplaceGroup();
            androidx.compose.foundation.text.o o2 = androidx.compose.foundation.text.o.INSTANCE;
            int v15 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s1, 0);
            w w4 = n.materializeModifier(s1, w3);
            F f0 = s1.getCurrentCompositionLocalMap();
            androidx.compose.ui.node.f f1 = g.Companion;
            a a0 = f1.getConstructor();
            if(s1.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a0);
            }
            else {
                s1.useNode();
            }
            Updater.set-impl(s1, o2, f1.getSetMeasurePolicy());
            Updater.set-impl(s1, f0, f1.getSetResolvedCompositionLocals());
            Updater.set-impl(s1, w4, f1.getSetModifier());
            p p0 = f1.getSetCompositeKeyHash();
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v15)) {
                z.w(v15, s1, v15, p0);
            }
            s1.endNode();
            w1 = w2;
            k01 = k02;
            l1 = l2;
            v8 = v9;
            v7 = v10;
            v6 = v14;
            z1 = z2;
            i01 = i02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            k01 = k00;
            z1 = z;
            v6 = v1;
            v7 = v2;
            i01 = i00;
            l1 = l0;
            v8 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s, w1, k01, l1, v8, z1, v6, v7, i01, v3, v4) {
                final int $$changed;
                final int $$default;
                final i0 $color;
                final int $maxLines;
                final int $minLines;
                final w $modifier;
                final l $onTextLayout;
                final int $overflow;
                final boolean $softWrap;
                final k0 $style;
                final String $text;

                {
                    this.$text = s;
                    this.$modifier = w0;
                    this.$style = k00;
                    this.$onTextLayout = l0;
                    this.$overflow = v;
                    this.$softWrap = z;
                    this.$maxLines = v1;
                    this.$minLines = v2;
                    this.$color = i00;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BasicTextKt.BasicText-VhcvRP8(this.$text, this.$modifier, this.$style, this.$onTextLayout, this.$overflow, this.$softWrap, this.$maxLines, this.$minLines, this.$color, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(w w0, i i0, l l0, boolean z, Map map0, k0 k00, int v, boolean z1, int v1, int v2, androidx.compose.ui.text.font.s s0, SelectionController selectionController0, i0 i00, l l1, o o0, int v3, int v4, int v5) {
        Map map1;
        LinksTextMeasurePolicy linksTextMeasurePolicy0;
        D0 d00;
        l l2;
        Map map3;
        a a0;
        TextLinkScope textLinkScope0;
        int v8;
        int v6;
        o o1 = ((s)o0).startRestartGroup(0x2673E498);
        if((v5 & 1) == 0) {
            v6 = (v3 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v3 : v3;
        }
        else {
            v6 = v3 | 6;
        }
        if((v5 & 2) != 0) {
            v6 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v6 |= (((s)o1).changed(i0) ? 0x20 : 16);
        }
        if((v5 & 4) != 0) {
            v6 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v6 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        int v7 = 0x400;
        if((v5 & 8) != 0) {
            v6 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v6 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v5 & 16) != 0) {
            v6 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v6 |= (((s)o1).changedInstance(map0) ? 0x4000 : 0x2000);
        }
        if((v5 & 0x20) != 0) {
            v6 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v6 |= (((s)o1).changed(k00) ? 0x20000 : 0x10000);
        }
        if((v5 & 0x40) != 0) {
            v6 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v6 |= (((s)o1).changed(v) ? 0x100000 : 0x80000);
        }
        if((v5 & 0x80) != 0) {
            v6 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v6 |= (((s)o1).changed(z1) ? 0x800000 : 0x400000);
        }
        if((v5 & 0x100) != 0) {
            v6 |= 0x6000000;
        }
        else if((0x6000000 & v3) == 0) {
            v6 |= (((s)o1).changed(v1) ? 0x4000000 : 0x2000000);
        }
        if((v5 & 0x200) != 0) {
            v6 |= 0x30000000;
        }
        else if((0x30000000 & v3) == 0) {
            v6 |= (((s)o1).changed(v2) ? 0x20000000 : 0x10000000);
        }
        if((v5 & 0x400) == 0) {
            v8 = (v4 & 6) == 0 ? (((s)o1).changedInstance(s0) ? 4 : 2) | v4 : v4;
        }
        else {
            v8 = v4 | 6;
        }
        if((v5 & 0x800) != 0) {
            v8 |= 0x30;
        }
        else if((v4 & 0x30) == 0) {
            v8 |= (((s)o1).changedInstance(selectionController0) ? 0x20 : 16);
        }
        if((v5 & 0x1000) != 0) {
            v8 |= 0x180;
        }
        else if((v4 & 0x180) == 0) {
            v8 |= (((s)o1).changedInstance(i00) ? 0x100 : 0x80);
        }
        if((v5 & 0x2000) != 0) {
            v8 |= 0xC00;
        }
        else if((v4 & 0xC00) == 0) {
            if(((s)o1).changedInstance(l1)) {
                v7 = 0x800;
            }
            v8 |= v7;
        }
        if((306783379 & v6) != 306783378 || (v8 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            Map map2 = (v5 & 16) == 0 ? map0 : G0.emptyMap();
            boolean z2 = true;
            if(androidx.compose.foundation.text.modifiers.p.hasLinks(i0)) {
                ((s)o1).startReplaceGroup(0xDB15E0E1);
                Object object0 = ((s)o1).rememberedValue();
                if((v6 & 0x70) == 0x20 || object0 == o.Companion.getEmpty()) {
                    object0 = new TextLinkScope(i0);
                    ((s)o1).updateRememberedValue(object0);
                }
                textLinkScope0 = (TextLinkScope)object0;
                ((s)o1).endReplaceGroup();
            }
            else {
                ((s)o1).startReplaceGroup(0xDB16C352);
                ((s)o1).endReplaceGroup();
                textLinkScope0 = null;
            }
            if(androidx.compose.foundation.text.modifiers.p.hasLinks(i0)) {
                ((s)o1).startReplaceGroup(0xDB19AC0D);
                boolean z3 = ((s)o1).changed(textLinkScope0);
                Object object1 = ((s)o1).rememberedValue();
                if(((v6 & 0x70) == 0x20 | z3) != 0 || object1 == o.Companion.getEmpty()) {
                    object1 = new BasicTextKt.LayoutWithLinksAndInlineContent.styledText.1.1(textLinkScope0, i0);
                    ((s)o1).updateRememberedValue(object1);
                }
                a0 = (a)object1;
            }
            else {
                ((s)o1).startReplaceGroup(0xDB1B52AB);
                Object object2 = ((s)o1).rememberedValue();
                if((v6 & 0x70) == 0x20 || object2 == o.Companion.getEmpty()) {
                    object2 = new BasicTextKt.LayoutWithLinksAndInlineContent.styledText.2.1(i0);
                    ((s)o1).updateRememberedValue(object2);
                }
                a0 = (a)object2;
            }
            ((s)o1).endReplaceGroup();
            Pair pair0 = z ? AnnotatedStringResolveInlineContentKt.resolveInlineContent(i0, map2) : new Pair(null, null);
            List list0 = (List)pair0.component1();
            List list1 = (List)pair0.component2();
            if(z) {
                map3 = map2;
                ((s)o1).startReplaceGroup(0xDB1FD1AA);
                Object object3 = ((s)o1).rememberedValue();
                if(object3 == o.Companion.getEmpty()) {
                    l2 = null;
                    object3 = S1.mutableStateOf$default(null, null, 2, null);
                    ((s)o1).updateRememberedValue(object3);
                }
                else {
                    l2 = null;
                }
                d00 = (D0)object3;
                ((s)o1).endReplaceGroup();
            }
            else {
                map3 = map2;
                l2 = null;
                ((s)o1).startReplaceGroup(0xDB210A72);
                ((s)o1).endReplaceGroup();
                d00 = null;
            }
            if(z) {
                ((s)o1).startReplaceGroup(-618506565);
                boolean z4 = ((s)o1).changed(d00);
                Object object4 = ((s)o1).rememberedValue();
                if(z4 || object4 == o.Companion.getEmpty()) {
                    object4 = new BasicTextKt.LayoutWithLinksAndInlineContent.onPlaceholderLayout.1.1(d00);
                    ((s)o1).updateRememberedValue(object4);
                }
                ((s)o1).endReplaceGroup();
                l2 = (l)object4;
            }
            else {
                ((s)o1).startReplaceGroup(0xDB234FB2);
                ((s)o1).endReplaceGroup();
            }
            w w1 = w0.graphicsLayer-Ap8cVGQ$default(w0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0x1FFFF, null);
            Object object5 = a0.invoke();
            s s1 = (s)o1;
            boolean z5 = s1.changedInstance(textLinkScope0);
            if((v6 & 0x380) != 0x100) {
                z2 = false;
            }
            Object object6 = s1.rememberedValue();
            if((z5 | z2) != 0 || object6 == o.Companion.getEmpty()) {
                object6 = new BasicTextKt.LayoutWithLinksAndInlineContent.2.1(textLinkScope0, l0);
                s1.updateRememberedValue(object6);
            }
            w w2 = BasicTextKt.b(w1, ((i)object5), k00, ((l)object6), v, z1, v1, v2, s0, list0, l2, selectionController0, i00, l1);
            if(z) {
                s1.startReplaceGroup(-617202116);
                boolean z7 = s1.changedInstance(textLinkScope0);
                Object object8 = s1.rememberedValue();
                if(z7 || object8 == o.Companion.getEmpty()) {
                    object8 = new BasicTextKt.LayoutWithLinksAndInlineContent.4.1(textLinkScope0);
                    s1.updateRememberedValue(object8);
                }
                boolean z8 = s1.changed(d00);
                Object object9 = s1.rememberedValue();
                if(z8 || object9 == o.Companion.getEmpty()) {
                    object9 = new BasicTextKt.LayoutWithLinksAndInlineContent.5.1(d00);
                    s1.updateRememberedValue(object9);
                }
                linksTextMeasurePolicy0 = new TextMeasurePolicy(((a)object8), ((a)object9));
            }
            else {
                s1.startReplaceGroup(0xDB33CA5D);
                boolean z6 = s1.changedInstance(textLinkScope0);
                Object object7 = s1.rememberedValue();
                if(z6 || object7 == o.Companion.getEmpty()) {
                    object7 = new BasicTextKt.LayoutWithLinksAndInlineContent.3.1(textLinkScope0);
                    s1.updateRememberedValue(object7);
                }
                linksTextMeasurePolicy0 = new LinksTextMeasurePolicy(((a)object7));
            }
            s1.endReplaceGroup();
            int v9 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(s1, 0);
            F f0 = s1.getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(s1, w2);
            androidx.compose.ui.node.f f1 = g.Companion;
            a a1 = f1.getConstructor();
            if(s1.getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            s1.startReusableNode();
            if(s1.getInserting()) {
                s1.createNode(a1);
            }
            else {
                s1.useNode();
            }
            p p0 = z.e(f1, s1, linksTextMeasurePolicy0, s1, f0);
            if(s1.getInserting() || !A.areEqual(s1.rememberedValue(), v9)) {
                z.w(v9, s1, v9, p0);
            }
            Updater.set-impl(s1, w3, f1.getSetModifier());
            if(textLinkScope0 == null) {
                s1.startReplaceGroup(-515480539);
            }
            else {
                s1.startReplaceGroup(0x200A875C);
                textLinkScope0.LinksComposables(s1, 0);
            }
            s1.endReplaceGroup();
            if(list1 == null) {
                s1.startReplaceGroup(0xE1472DE3);
            }
            else {
                s1.startReplaceGroup(0xE1472DE4);
                AnnotatedStringResolveInlineContentKt.InlineChildren(i0, list1, s1, v6 >> 3 & 14);
            }
            s1.endReplaceGroup();
            s1.endNode();
            map1 = map3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            map1 = map0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new BasicTextKt.LayoutWithLinksAndInlineContent.6(w0, i0, l0, z, map1, k00, v, z1, v1, v2, s0, selectionController0, i00, l1, v3, v4, v5));
        }
    }

    public static final void access$BasicText_RWo7tUw$lambda$6(D0 d00, i i0) {
        d00.setValue(i0);
    }

    public static final void access$LayoutWithLinksAndInlineContent-vOo2fZY(w w0, i i0, l l0, boolean z, Map map0, k0 k00, int v, boolean z1, int v1, int v2, androidx.compose.ui.text.font.s s0, SelectionController selectionController0, i0 i00, l l1, o o0, int v3, int v4, int v5) {
        BasicTextKt.a(w0, i0, l0, z, map0, k00, v, z1, v1, v2, s0, selectionController0, i00, l1, o0, v3, v4, v5);
    }

    public static final List access$measureWithTextRangeMeasureConstraints(List list0, a a0) {
        if(((Boolean)a0.invoke()).booleanValue()) {
            l0 l00 = new l0();
            List list1 = new ArrayList(list0.size());
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                m0 m00 = (m0)list0.get(v1);
                Object object0 = m00.getParentData();
                A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier");
                androidx.compose.foundation.text.k0 k00 = ((f0)((androidx.compose.foundation.text.m0)object0).getMeasurePolicy()).measure(l00);
                ((ArrayList)list1).add(new Pair(m00.measure-BRTryo0(c.Companion.fitPrioritizingWidth-Zbe2FdA(k00.getWidth(), k00.getWidth(), k00.getHeight(), k00.getHeight())), k00.getPlace()));
            }
            return list1;
        }
        return null;
    }

    public static final w b(w w0, i i0, k0 k00, l l0, int v, boolean z, int v1, int v2, androidx.compose.ui.text.font.s s0, List list0, l l1, SelectionController selectionController0, i0 i00, l l2) {
        if(selectionController0 == null) {
            TextAnnotatedStringElement textAnnotatedStringElement0 = new TextAnnotatedStringElement(i0, k00, s0, l0, v, z, v1, v2, list0, l1, null, i00, l2, null);
            return w0.then(w.Companion).then(textAnnotatedStringElement0);
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement0 = new SelectableTextAnnotatedStringElement(i0, k00, s0, l0, v, z, v1, v2, list0, l1, selectionController0, i00, null);
        return w0.then(selectionController0.getModifier()).then(selectableTextAnnotatedStringElement0);
    }
}

