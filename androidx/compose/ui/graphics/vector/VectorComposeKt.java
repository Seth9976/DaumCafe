package androidx.compose.ui.graphics.vector;

import U7.a;
import U7.p;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.B1;
import androidx.compose.ui.graphics.D1;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.Y0;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class VectorComposeKt {
    public static final void Group(String s, float f, float f1, float f2, float f3, float f4, float f5, float f6, List list0, p p0, o o0, int v, int v1) {
        List list1;
        float f13;
        float f12;
        float f11;
        float f10;
        float f9;
        float f8;
        String s1;
        List list2;
        float f19;
        float f18;
        float f17;
        float f16;
        float f15;
        float f14;
        String s2;
        float f7;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xF3478136);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(s) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(f1) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            f7 = f2;
        }
        else if((v & 0xC00) == 0) {
            f7 = f2;
            v2 |= (((s)o1).changed(f7) ? 0x800 : 0x400);
        }
        else {
            f7 = f2;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(f3) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changed(f4) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changed(f5) ? 0x100000 : 0x80000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(f6) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= ((v1 & 0x100) != 0 || !((s)o1).changedInstance(list0) ? 0x2000000 : 0x4000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                s2 = (v1 & 1) == 0 ? s : "";
                f19 = 0.0f;
                f14 = (v1 & 2) == 0 ? f : 0.0f;
                f15 = (v1 & 4) == 0 ? f1 : 0.0f;
                if((v1 & 8) != 0) {
                    f7 = 0.0f;
                }
                f17 = 1.0f;
                f16 = (v1 & 16) == 0 ? f3 : 1.0f;
                if((v1 & 0x20) == 0) {
                    f17 = f4;
                }
                f18 = (v1 & 0x40) == 0 ? f5 : 0.0f;
                if((v1 & 0x80) == 0) {
                    f19 = f6;
                }
                if((v1 & 0x100) == 0) {
                    list2 = list0;
                }
                else {
                    list2 = K.getEmptyPath();
                    v2 &= 0xF1FFFFFF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 0x100) != 0) {
                    v2 &= 0xF1FFFFFF;
                }
                s2 = s;
                f14 = f;
                f15 = f1;
                f16 = f3;
                f17 = f4;
                f18 = f5;
                f19 = f6;
                list2 = list0;
            }
            ((s)o1).endDefaults();
            androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1 vectorComposeKt$Group$10 = androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1.INSTANCE;
            if(!(((s)o1).getApplier() instanceof G)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(vectorComposeKt$Group$10);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, s2, androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.1.INSTANCE);
            Updater.set-impl(o2, f14, androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.2.INSTANCE);
            Updater.set-impl(o2, f15, androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.3.INSTANCE);
            Updater.set-impl(o2, f7, androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.4.INSTANCE);
            Updater.set-impl(o2, f16, androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.5.INSTANCE);
            Updater.set-impl(o2, f17, androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.6.INSTANCE);
            Updater.set-impl(o2, f18, androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.7.INSTANCE);
            Updater.set-impl(o2, f19, androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.8.INSTANCE);
            Updater.set-impl(o2, list2, androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.9.INSTANCE);
            p0.invoke(((s)o1), ((int)(v2 >> 27 & 14)));
            ((s)o1).endNode();
            f12 = f18;
            s1 = s2;
            f8 = f14;
            f9 = f15;
            f11 = f17;
            f13 = f19;
            f10 = f16;
            list1 = list2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            s1 = s;
            f8 = f;
            f9 = f1;
            f10 = f3;
            f11 = f4;
            f12 = f5;
            f13 = f6;
            list1 = list0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s1, f8, f9, f7, f10, f11, f12, f13, list1, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final List $clipPathData;
                final p $content;
                final String $name;
                final float $pivotX;
                final float $pivotY;
                final float $rotation;
                final float $scaleX;
                final float $scaleY;
                final float $translationX;
                final float $translationY;

                {
                    this.$name = s;
                    this.$rotation = f;
                    this.$pivotX = f1;
                    this.$pivotY = f2;
                    this.$scaleX = f3;
                    this.$scaleY = f4;
                    this.$translationX = f5;
                    this.$translationY = f6;
                    this.$clipPathData = list0;
                    this.$content = p0;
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
                    VectorComposeKt.Group(this.$name, this.$rotation, this.$pivotX, this.$pivotY, this.$scaleX, this.$scaleY, this.$translationX, this.$translationY, this.$clipPathData, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1 extends Lambda implements a {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Group.1() {
                super(0);
            }

            public final GroupComponent invoke() {
                return new GroupComponent();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/GroupComponent;Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.1 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.1 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.1.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.1();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((GroupComponent)object0), ((String)object1));
                return L.INSTANCE;
            }

            public final void invoke(GroupComponent groupComponent0, String s) {
                groupComponent0.setName(s);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/GroupComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.2 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.2 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.2.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.2();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((GroupComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(GroupComponent groupComponent0, float f) {
                groupComponent0.setRotation(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/GroupComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.3 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.3 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.3.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.3();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((GroupComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(GroupComponent groupComponent0, float f) {
                groupComponent0.setPivotX(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/GroupComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.4 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.4 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.4.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.4();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.4() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((GroupComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(GroupComponent groupComponent0, float f) {
                groupComponent0.setPivotY(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/GroupComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.5 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.5 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.5.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.5();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.5() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((GroupComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(GroupComponent groupComponent0, float f) {
                groupComponent0.setScaleX(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/GroupComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.6 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.6 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.6.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.6();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.6() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((GroupComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(GroupComponent groupComponent0, float f) {
                groupComponent0.setScaleY(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/GroupComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.7 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.7 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.7.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.7();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.7() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((GroupComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(GroupComponent groupComponent0, float f) {
                groupComponent0.setTranslationX(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/GroupComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.8 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.8 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.8.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.8();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.8() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((GroupComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(GroupComponent groupComponent0, float f) {
                groupComponent0.setTranslationY(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "", "Landroidx/compose/ui/graphics/vector/B;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/GroupComponent;Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.9 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.9 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.9.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.9();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Group.2.9() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((GroupComponent)object0), ((List)object1));
                return L.INSTANCE;
            }

            public final void invoke(GroupComponent groupComponent0, List list0) {
                groupComponent0.setClipPathData(list0);
            }
        }

    }

    public static final void Path-9cdaXJ4(List list0, int v, String s, P p0, float f, P p1, float f1, float f2, int v1, int v2, float f3, float f4, float f5, float f6, o o0, int v3, int v4, int v5) {
        float f13;
        float f12;
        float f11;
        float f10;
        int v15;
        int v14;
        float f9;
        float f8;
        P p3;
        float f7;
        P p2;
        String s1;
        int v13;
        int v12;
        int v11;
        int v10;
        int v9;
        int v8;
        int v6;
        o o1 = ((s)o0).startRestartGroup(-1478270750);
        if((v5 & 1) == 0) {
            v6 = (v3 & 6) == 0 ? (((s)o1).changedInstance(list0) ? 4 : 2) | v3 : v3;
        }
        else {
            v6 = v3 | 6;
        }
        if((v5 & 2) != 0) {
            v6 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v6 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v5 & 4) != 0) {
            v6 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v6 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        int v7 = 0x400;
        if((v5 & 8) != 0) {
            v6 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            v6 |= (((s)o1).changed(p0) ? 0x800 : 0x400);
        }
        if((v5 & 16) != 0) {
            v6 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v6 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((v5 & 0x20) != 0) {
            v6 |= 0x30000;
        }
        else if((v3 & 0x30000) == 0) {
            v6 |= (((s)o1).changed(p1) ? 0x20000 : 0x10000);
        }
        if((v5 & 0x40) != 0) {
            v6 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v6 |= (((s)o1).changed(f1) ? 0x100000 : 0x80000);
        }
        if((v5 & 0x80) != 0) {
            v6 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v6 |= (((s)o1).changed(f2) ? 0x800000 : 0x400000);
        }
        if((v5 & 0x100) != 0) {
            v6 |= 0x6000000;
        }
        else if((v3 & 0x6000000) == 0) {
            v6 |= (((s)o1).changed(v1) ? 0x4000000 : 0x2000000);
        }
        if((v5 & 0x200) != 0) {
            v6 |= 0x30000000;
        }
        else if((v3 & 0x30000000) == 0) {
            v6 |= (((s)o1).changed(v2) ? 0x20000000 : 0x10000000);
        }
        if((v5 & 0x400) == 0) {
            v8 = (v4 & 6) == 0 ? v4 | (((s)o1).changed(f3) ? 4 : 2) : v4;
        }
        else {
            v8 = v4 | 6;
        }
        if((v5 & 0x800) == 0) {
            if((v4 & 0x30) == 0) {
                v9 = v5 & 0x800;
                v8 |= (((s)o1).changed(f4) ? 0x20 : 16);
            }
            else {
                v9 = v5 & 0x800;
            }
            v10 = v8;
        }
        else {
            v9 = v5 & 0x800;
            v10 = v8 | 0x30;
        }
        if((v5 & 0x1000) == 0) {
            v12 = v5 & 0x1000;
            if((v4 & 0x180) == 0) {
                v11 = v5 & 0x400;
                v10 |= (((s)o1).changed(f5) ? 0x100 : 0x80);
            }
            else {
                v11 = v5 & 0x400;
            }
        }
        else {
            v10 |= 0x180;
            v11 = v5 & 0x400;
            v12 = v5 & 0x1000;
        }
        if((v5 & 0x2000) != 0) {
            v10 |= 0xC00;
        }
        else if((v4 & 0xC00) == 0) {
            if(((s)o1).changed(f6)) {
                v7 = 0x800;
            }
            v10 |= v7;
        }
        if((306783379 & v6) != 306783378 || (v10 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            int v16 = (v5 & 2) == 0 ? v : K.getDefaultFillType();
            String s2 = (v5 & 4) == 0 ? s : "";
            p2 = (v5 & 8) == 0 ? p0 : null;
            float f14 = 1.0f;
            float f15 = (v5 & 16) == 0 ? f : 1.0f;
            P p4 = (v5 & 0x20) == 0 ? p1 : null;
            float f16 = (v5 & 0x40) == 0 ? f1 : 1.0f;
            float f17 = 0.0f;
            float f18 = (v5 & 0x80) == 0 ? f2 : 0.0f;
            int v17 = (v5 & 0x100) == 0 ? v1 : K.getDefaultStrokeLineCap();
            v15 = (v5 & 0x200) == 0 ? v2 : K.getDefaultStrokeLineJoin();
            float f19 = v11 == 0 ? f3 : 4.0f;
            float f20 = v9 == 0 ? f4 : 0.0f;
            if(v12 == 0) {
                f14 = f5;
            }
            if((v5 & 0x2000) == 0) {
                f17 = f6;
            }
            androidx.compose.ui.graphics.vector.VectorComposeKt.Path.1 vectorComposeKt$Path$10 = androidx.compose.ui.graphics.vector.VectorComposeKt.Path.1.INSTANCE;
            if(!(((s)o1).getApplier() instanceof G)) {
                k.invalidApplier();
            }
            ((s)o1).startNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(vectorComposeKt$Path$10);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            Updater.set-impl(o2, s2, androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.1.INSTANCE);
            Updater.set-impl(o2, list0, androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.2.INSTANCE);
            Updater.set-impl(o2, Y0.box-impl(v16), androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.3.INSTANCE);
            Updater.set-impl(o2, p2, androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.4.INSTANCE);
            Updater.set-impl(o2, f15, androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.5.INSTANCE);
            Updater.set-impl(o2, p4, androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.6.INSTANCE);
            Updater.set-impl(o2, f16, androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.7.INSTANCE);
            Updater.set-impl(o2, f18, androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.8.INSTANCE);
            Updater.set-impl(o2, D1.box-impl(v15), androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.9.INSTANCE);
            Updater.set-impl(o2, B1.box-impl(v17), androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.10.INSTANCE);
            Updater.set-impl(o2, f19, androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.11.INSTANCE);
            Updater.set-impl(o2, f20, androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.12.INSTANCE);
            Updater.set-impl(o2, f14, androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.13.INSTANCE);
            Updater.set-impl(o2, f17, androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.14.INSTANCE);
            ((s)o1).endNode();
            s1 = s2;
            p3 = p4;
            f13 = f17;
            f10 = f19;
            v14 = v17;
            f12 = f14;
            f11 = f20;
            f9 = f18;
            f7 = f15;
            f8 = f16;
            v13 = v16;
        }
        else {
            ((s)o1).skipToGroupEnd();
            v13 = v;
            s1 = s;
            p2 = p0;
            f7 = f;
            p3 = p1;
            f8 = f1;
            f9 = f2;
            v14 = v1;
            v15 = v2;
            f10 = f3;
            f11 = f4;
            f12 = f5;
            f13 = f6;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(list0, v13, s1, p2, f7, p3, f8, f9, v14, v15, f10, f11, f12, f13, v3, v4, v5) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final P $fill;
                final float $fillAlpha;
                final String $name;
                final List $pathData;
                final int $pathFillType;
                final P $stroke;
                final float $strokeAlpha;
                final int $strokeLineCap;
                final int $strokeLineJoin;
                final float $strokeLineMiter;
                final float $strokeLineWidth;
                final float $trimPathEnd;
                final float $trimPathOffset;
                final float $trimPathStart;

                {
                    this.$pathData = list0;
                    this.$pathFillType = v;
                    this.$name = s;
                    this.$fill = p0;
                    this.$fillAlpha = f;
                    this.$stroke = p1;
                    this.$strokeAlpha = f1;
                    this.$strokeLineWidth = f2;
                    this.$strokeLineCap = v1;
                    this.$strokeLineJoin = v2;
                    this.$strokeLineMiter = f3;
                    this.$trimPathStart = f4;
                    this.$trimPathEnd = f5;
                    this.$trimPathOffset = f6;
                    this.$$changed = v3;
                    this.$$changed1 = v4;
                    this.$$default = v5;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    VectorComposeKt.Path-9cdaXJ4(this.$pathData, this.$pathFillType, this.$name, this.$fill, this.$fillAlpha, this.$stroke, this.$strokeAlpha, this.$strokeLineWidth, this.$strokeLineCap, this.$strokeLineJoin, this.$strokeLineMiter, this.$trimPathStart, this.$trimPathEnd, this.$trimPathOffset, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/compose/ui/graphics/vector/PathComponent;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.1 extends Lambda implements a {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.1 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.1.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.1();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.1() {
                super(0);
            }

            public final PathComponent invoke() {
                return new PathComponent();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "Landroidx/compose/ui/graphics/B1;", "it", "Lkotlin/L;", "invoke-CSYIeUk", "(Landroidx/compose/ui/graphics/vector/PathComponent;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.10 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.10 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.10.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.10();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.10() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke-CSYIeUk(((PathComponent)object0), ((B1)object1).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-CSYIeUk(PathComponent pathComponent0, int v) {
                pathComponent0.setStrokeLineCap-BeK7IIE(v);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/PathComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.11 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.11 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.11.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.11();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.11() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((PathComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(PathComponent pathComponent0, float f) {
                pathComponent0.setStrokeLineMiter(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/PathComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.12 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.12 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.12.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.12();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.12() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((PathComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(PathComponent pathComponent0, float f) {
                pathComponent0.setTrimPathStart(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/PathComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.13 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.13 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.13.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.13();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.13() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((PathComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(PathComponent pathComponent0, float f) {
                pathComponent0.setTrimPathEnd(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/PathComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.14 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.14 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.14.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.14();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.14() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((PathComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(PathComponent pathComponent0, float f) {
                pathComponent0.setTrimPathOffset(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/PathComponent;Ljava/lang/String;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.1 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.1 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.1.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.1();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((PathComponent)object0), ((String)object1));
                return L.INSTANCE;
            }

            public final void invoke(PathComponent pathComponent0, String s) {
                pathComponent0.setName(s);
            }
        }


        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u0004*\u00020\u00002\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "", "Landroidx/compose/ui/graphics/vector/B;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/PathComponent;Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.2 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.2 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.2.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.2();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((PathComponent)object0), ((List)object1));
                return L.INSTANCE;
            }

            public final void invoke(PathComponent pathComponent0, List list0) {
                pathComponent0.setPathData(list0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "Landroidx/compose/ui/graphics/Y0;", "it", "Lkotlin/L;", "invoke-pweu1eQ", "(Landroidx/compose/ui/graphics/vector/PathComponent;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.3 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.3 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.3.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.3();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.3() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke-pweu1eQ(((PathComponent)object0), ((Y0)object1).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-pweu1eQ(PathComponent pathComponent0, int v) {
                pathComponent0.setPathFillType-oQ8Xj4U(v);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "Landroidx/compose/ui/graphics/P;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/PathComponent;Landroidx/compose/ui/graphics/P;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.4 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.4 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.4.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.4();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.4() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((PathComponent)object0), ((P)object1));
                return L.INSTANCE;
            }

            public final void invoke(PathComponent pathComponent0, P p0) {
                pathComponent0.setFill(p0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/PathComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.5 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.5 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.5.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.5();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.5() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((PathComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(PathComponent pathComponent0, float f) {
                pathComponent0.setFillAlpha(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "Landroidx/compose/ui/graphics/P;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/PathComponent;Landroidx/compose/ui/graphics/P;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.6 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.6 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.6.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.6();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.6() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((PathComponent)object0), ((P)object1));
                return L.INSTANCE;
            }

            public final void invoke(PathComponent pathComponent0, P p0) {
                pathComponent0.setStroke(p0);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/PathComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.7 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.7 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.7.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.7();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.7() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((PathComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(PathComponent pathComponent0, float f) {
                pathComponent0.setStrokeAlpha(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/graphics/vector/PathComponent;F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.8 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.8 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.8.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.8();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.8() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((PathComponent)object0), ((Number)object1).floatValue());
                return L.INSTANCE;
            }

            public final void invoke(PathComponent pathComponent0, float f) {
                pathComponent0.setStrokeLineWidth(f);
            }
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/graphics/vector/PathComponent;", "Landroidx/compose/ui/graphics/D1;", "it", "Lkotlin/L;", "invoke-kLtJ_vA", "(Landroidx/compose/ui/graphics/vector/PathComponent;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.9 extends Lambda implements p {
            public static final androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.9 INSTANCE;

            static {
                androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.9.INSTANCE = new androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.9();
            }

            public androidx.compose.ui.graphics.vector.VectorComposeKt.Path.2.9() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke-kLtJ_vA(((PathComponent)object0), ((D1)object1).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-kLtJ_vA(PathComponent pathComponent0, int v) {
                pathComponent0.setStrokeLineJoin-Ww9F2mQ(v);
            }
        }

    }
}

