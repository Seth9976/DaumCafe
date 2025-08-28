package androidx.compose.ui.graphics.vector;

import O.r;
import U7.p;
import androidx.compose.runtime.A;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.k;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.u;
import androidx.compose.runtime.v;
import androidx.compose.ui.graphics.K;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.e;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.G0;

public abstract class VectorPainterKt {
    public static final String RootGroupName = "VectorRootGroup";

    public static final void RenderVectorGroup(J j0, Map map0, o o0, int v, int v1) {
        Iterator iterator1;
        Map map1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xE567D85F);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(j0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
            map1 = map0;
        }
        else if((v & 0x30) == 0) {
            map1 = map0;
            v2 |= (((s)o1).changedInstance(map1) ? 0x20 : 16);
        }
        else {
            map1 = map0;
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            Map map2 = (v1 & 2) == 0 ? map1 : G0.emptyMap();
            Iterator iterator0 = j0.iterator();
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                L l0 = (L)object0;
                if(l0 instanceof O) {
                    ((s)o1).startReplaceGroup(0xFE9729C0);
                    H h0 = (H)map2.get(((O)l0).getName());
                    if(h0 == null) {
                        h0 = new M();  // 初始化器: Ljava/lang/Object;-><init>()V
                    }
                    List list0 = ((O)l0).getPathData();
                    int v3 = ((O)l0).getPathFillType-Rg-k1Os();
                    String s = ((O)l0).getName();
                    P p0 = ((O)l0).getFill();
                    Float float0 = ((O)l0).getFillAlpha();
                    P p1 = ((O)l0).getStroke();
                    iterator1 = iterator0;
                    Float float1 = ((O)l0).getStrokeAlpha();
                    Float float2 = ((O)l0).getStrokeLineWidth();
                    int v4 = ((O)l0).getStrokeLineCap-KaPHkGw();
                    int v5 = ((O)l0).getStrokeLineJoin-LxFBmk8();
                    float f = ((O)l0).getStrokeLineMiter();
                    Float float3 = ((O)l0).getTrimPathStart();
                    Float float4 = ((O)l0).getTrimPathEnd();
                    Float float5 = ((O)l0).getTrimPathOffset();
                    VectorComposeKt.Path-9cdaXJ4(((List)h0.getOrDefault(S.INSTANCE, list0)), v3, s, ((P)h0.getOrDefault(androidx.compose.ui.graphics.vector.P.INSTANCE, p0)), ((Number)h0.getOrDefault(Q.INSTANCE, float0)).floatValue(), ((P)h0.getOrDefault(Y.INSTANCE, p1)), ((Number)h0.getOrDefault(Z.INSTANCE, float1)).floatValue(), ((Number)h0.getOrDefault(a0.INSTANCE, float2)).floatValue(), v4, v5, f, ((Number)h0.getOrDefault(f0.INSTANCE, float3)).floatValue(), ((Number)h0.getOrDefault(d0.INSTANCE, float4)).floatValue(), ((Number)h0.getOrDefault(e0.INSTANCE, float5)).floatValue(), ((s)o1), 0, 0, 0);
                    ((s)o1).endReplaceGroup();
                }
                else {
                    iterator1 = iterator0;
                    if(l0 instanceof J) {
                        ((s)o1).startReplaceGroup(0xFEB31EFF);
                        H h1 = (H)map2.get(((J)l0).getName());
                        if(h1 == null) {
                            h1 = new N();  // 初始化器: Ljava/lang/Object;-><init>()V
                        }
                        String s1 = ((J)l0).getName();
                        Float float6 = ((J)l0).getRotation();
                        Float float7 = ((J)l0).getScaleX();
                        Float float8 = ((J)l0).getScaleY();
                        Float float9 = ((J)l0).getTranslationX();
                        Float float10 = ((J)l0).getTranslationY();
                        Float float11 = ((J)l0).getPivotX();
                        Float float12 = ((J)l0).getPivotY();
                        List list1 = ((J)l0).getClipPathData();
                        a a0 = b.rememberComposableLambda(1450046638, true, new p(l0, map2) {
                            final Map $configs;
                            final L $vectorNode;

                            {
                                this.$vectorNode = l0;
                                this.$configs = map0;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                this.invoke(((o)object0), ((Number)object1).intValue());
                                return kotlin.L.INSTANCE;
                            }

                            public final void invoke(o o0, int v) {
                                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                                    ((s)o0).skipToGroupEnd();
                                    return;
                                }
                                VectorPainterKt.RenderVectorGroup(((J)this.$vectorNode), this.$configs, o0, 0, 0);
                            }
                        }, ((s)o1), 54);
                        VectorComposeKt.Group(s1, ((Number)h1.getOrDefault(V.INSTANCE, float6)).floatValue(), ((Number)h1.getOrDefault(T.INSTANCE, float11)).floatValue(), ((Number)h1.getOrDefault(U.INSTANCE, float12)).floatValue(), ((Number)h1.getOrDefault(W.INSTANCE, float7)).floatValue(), ((Number)h1.getOrDefault(X.INSTANCE, float8)).floatValue(), ((Number)h1.getOrDefault(b0.INSTANCE, float9)).floatValue(), ((Number)h1.getOrDefault(c0.INSTANCE, float10)).floatValue(), ((List)h1.getOrDefault(S.INSTANCE, list1)), a0, ((s)o1), 0x30000000, 0);
                        ((s)o1).endReplaceGroup();
                        iterator0 = iterator1;
                        continue;
                    }
                    else {
                        ((s)o1).startReplaceGroup(-20402883);
                        ((s)o1).endReplaceGroup();
                    }
                }
                iterator0 = iterator1;
            }
            map1 = map2;
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(j0, map1, v, v1) {
                final int $$changed;
                final int $$default;
                final Map $configs;
                final J $group;

                {
                    this.$group = j0;
                    this.$configs = map0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    VectorPainterKt.RenderVectorGroup(this.$group, this.$configs, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final VectorPainter configureVectorPainter-T4PVSW8(VectorPainter vectorPainter0, long v, long v1, String s, androidx.compose.ui.graphics.d0 d00, boolean z) {
        vectorPainter0.setSize-uvyYCjk$ui_release(v);
        vectorPainter0.setAutoMirror$ui_release(z);
        vectorPainter0.setIntrinsicColorFilter$ui_release(d00);
        vectorPainter0.setViewportSize-uvyYCjk$ui_release(v1);
        vectorPainter0.setName$ui_release(s);
        return vectorPainter0;
    }

    public static VectorPainter configureVectorPainter-T4PVSW8$default(VectorPainter vectorPainter0, long v, long v1, String s, androidx.compose.ui.graphics.d0 d00, boolean z, int v2, Object object0) {
        String s1 = (v2 & 4) == 0 ? s : "VectorRootGroup";
        return (v2 & 16) == 0 ? VectorPainterKt.configureVectorPainter-T4PVSW8(vectorPainter0, v, v1, s1, d00, z) : VectorPainterKt.configureVectorPainter-T4PVSW8(vectorPainter0, v, v1, s1, d00, false);
    }

    public static final GroupComponent createGroupComponent(GroupComponent groupComponent0, J j0) {
        int v = j0.getSize();
        for(int v1 = 0; v1 < v; ++v1) {
            L l0 = j0.get(v1);
            if(l0 instanceof O) {
                PathComponent pathComponent0 = new PathComponent();
                pathComponent0.setPathData(((O)l0).getPathData());
                pathComponent0.setPathFillType-oQ8Xj4U(((O)l0).getPathFillType-Rg-k1Os());
                pathComponent0.setName(((O)l0).getName());
                pathComponent0.setFill(((O)l0).getFill());
                pathComponent0.setFillAlpha(((O)l0).getFillAlpha());
                pathComponent0.setStroke(((O)l0).getStroke());
                pathComponent0.setStrokeAlpha(((O)l0).getStrokeAlpha());
                pathComponent0.setStrokeLineWidth(((O)l0).getStrokeLineWidth());
                pathComponent0.setStrokeLineCap-BeK7IIE(((O)l0).getStrokeLineCap-KaPHkGw());
                pathComponent0.setStrokeLineJoin-Ww9F2mQ(((O)l0).getStrokeLineJoin-LxFBmk8());
                pathComponent0.setStrokeLineMiter(((O)l0).getStrokeLineMiter());
                pathComponent0.setTrimPathStart(((O)l0).getTrimPathStart());
                pathComponent0.setTrimPathEnd(((O)l0).getTrimPathEnd());
                pathComponent0.setTrimPathOffset(((O)l0).getTrimPathOffset());
                groupComponent0.insertAt(v1, pathComponent0);
            }
            else if(l0 instanceof J) {
                GroupComponent groupComponent1 = new GroupComponent();
                groupComponent1.setName(((J)l0).getName());
                groupComponent1.setRotation(((J)l0).getRotation());
                groupComponent1.setScaleX(((J)l0).getScaleX());
                groupComponent1.setScaleY(((J)l0).getScaleY());
                groupComponent1.setTranslationX(((J)l0).getTranslationX());
                groupComponent1.setTranslationY(((J)l0).getTranslationY());
                groupComponent1.setPivotX(((J)l0).getPivotX());
                groupComponent1.setPivotY(((J)l0).getPivotY());
                groupComponent1.setClipPathData(((J)l0).getClipPathData());
                VectorPainterKt.createGroupComponent(groupComponent1, ((J)l0));
                groupComponent0.insertAt(v1, groupComponent1);
            }
        }
        return groupComponent0;
    }

    public static final VectorPainter createVectorPainterFromImageVector(e e0, f f0, GroupComponent groupComponent0) {
        long v = O.s.Size(e0.toPx-0680j_4(f0.getDefaultWidth-D9Ej5fM()), e0.toPx-0680j_4(f0.getDefaultHeight-D9Ej5fM()));
        float f1 = f0.getViewportWidth();
        float f2 = f0.getViewportHeight();
        if(Float.isNaN(f1)) {
            f1 = r.getWidth-impl(v);
        }
        if(Float.isNaN(f2)) {
            f2 = r.getHeight-impl(v);
        }
        long v1 = O.s.Size(f1, f2);
        VectorPainter vectorPainter0 = new VectorPainter(groupComponent0);
        String s = f0.getName();
        long v2 = f0.getTintColor-0d7_KjU();
        return v2 == 16L ? VectorPainterKt.configureVectorPainter-T4PVSW8(vectorPainter0, v, v1, s, null, f0.getAutoMirror()) : VectorPainterKt.configureVectorPainter-T4PVSW8(vectorPainter0, v, v1, s, androidx.compose.ui.graphics.d0.Companion.tint-xETnrds(v2, f0.getTintBlendMode-0nO6VwU()), f0.getAutoMirror());
    }

    public static final VectorPainter rememberVectorPainter(f f0, o o0, int v) {
        e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        boolean z = ((s)o0).changed(((long)Float.floatToRawIntBits(e0.getDensity())) & 0xFFFFFFFFL | ((long)Float.floatToRawIntBits(f0.getGenId$ui_release())) << 0x20);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            GroupComponent groupComponent0 = new GroupComponent();
            VectorPainterKt.createGroupComponent(groupComponent0, f0.getRoot());
            object0 = VectorPainterKt.createVectorPainterFromImageVector(e0, f0, groupComponent0);
            ((s)o0).updateRememberedValue(object0);
        }
        return (VectorPainter)object0;
    }

    @kotlin.f
    public static final VectorPainter rememberVectorPainter-mlNsNFs(float f, float f1, float f2, float f3, String s, long v, int v1, U7.r r0, o o0, int v2, int v3) {
        float f4 = (v3 & 4) == 0 ? f2 : NaNf;
        float f5 = (v3 & 8) == 0 ? f3 : NaNf;
        String s1 = (v3 & 16) == 0 ? s : "VectorRootGroup";
        long v4 = (v3 & 0x20) == 0 ? v : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        return (v3 & 0x40) == 0 ? VectorPainterKt.rememberVectorPainter-vIP8VLU(f, f1, f4, f5, s1, v4, v1, false, r0, o0, v2 & 14 | 0xC00000 | v2 & 0x70 | v2 & 0x380 | v2 & 0x1C00 | 0xE000 & v2 | 0x70000 & v2 | 0x380000 & v2 | v2 << 3 & 0xE000000, 0) : VectorPainterKt.rememberVectorPainter-vIP8VLU(f, f1, f4, f5, s1, v4, K.Companion.getSrcIn-0nO6VwU(), false, r0, o0, v2 & 14 | 0xC00000 | v2 & 0x70 | v2 & 0x380 | v2 & 0x1C00 | 0xE000 & v2 | 0x70000 & v2 | 0x380000 & v2 | v2 << 3 & 0xE000000, 0);
    }

    public static final VectorPainter rememberVectorPainter-vIP8VLU(float f, float f1, float f2, float f3, String s, long v, int v1, boolean z, U7.r r0, o o0, int v2, int v3) {
        float f4 = NaNf;
        float f5 = (v3 & 4) == 0 ? f2 : NaNf;
        if((v3 & 8) == 0) {
            f4 = f3;
        }
        long v4 = (v3 & 0x20) == 0 ? v : androidx.compose.ui.graphics.b0.Companion.getUnspecified-0d7_KjU();
        int v5 = (v3 & 0x40) == 0 ? v1 : K.Companion.getSrcIn-0nO6VwU();
        e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        long v6 = O.s.Size(e0.toPx-0680j_4(f), e0.toPx-0680j_4(f1));
        long v7 = O.s.Size((Float.isNaN(f5) ? r.getWidth-impl(v6) : f5), (Float.isNaN(f4) ? r.getHeight-impl(v6) : f4));
        int v8 = ((0x70000 & v2 ^ 0x30000) <= 0x20000 || !((s)o0).changed(v4)) && (v2 & 0x30000) != 0x20000 ? 0 : 1;
        int v9 = ((0x380000 & v2 ^ 0x180000) <= 0x100000 || !((s)o0).changed(v5)) && (v2 & 0x180000) != 0x100000 ? 0 : 1;
        Object object0 = ((s)o0).rememberedValue();
        if((v9 | v8) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = v4 == 16L ? null : androidx.compose.ui.graphics.d0.Companion.tint-xETnrds(v4, v5);
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).startReplaceGroup(-1837510348);
        Object object1 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object1 == n0.getEmpty()) {
            object1 = new VectorPainter(null, 1, null);
            ((s)o0).updateRememberedValue(object1);
        }
        VectorPainterKt.configureVectorPainter-T4PVSW8(((VectorPainter)object1), v6, v7, ((v3 & 16) == 0 ? s : "VectorRootGroup"), ((androidx.compose.ui.graphics.d0)object0), ((v3 & 0x80) == 0 ? z : false));
        v v10 = k.rememberCompositionContext(((s)o0), 0);
        int v11 = ((v2 & 0x380 ^ 0x180) <= 0x100 || !((s)o0).changed(f5)) && (v2 & 0x180) != 0x100 ? 0 : 1;
        int v12 = ((v2 & 0x1C00 ^ 0xC00) <= 0x800 || !((s)o0).changed(f4)) && (v2 & 0xC00) != 0x800 ? 0 : 1;
        int v13 = ((0xE000000 & v2 ^ 0x6000000) <= 0x4000000 || !((s)o0).changed(r0)) && (v2 & 0x6000000) != 0x4000000 ? 0 : 1;
        Object object2 = ((s)o0).rememberedValue();
        if((v11 | v12 | v13) != 0 || object2 == n0.getEmpty()) {
            u u0 = ((VectorPainter)object1).getComposition$ui_release();
            if(u0 == null || u0.isDisposed()) {
                u0 = A.Composition(new G(((VectorPainter)object1).getVector$ui_release().getRoot()), v10);
            }
            object2 = u0;
            ((u)object2).setContent(b.composableLambdaInstance(0xCEDC53F7, true, new p(r0, v7) {
                final U7.r $content;
                final long $viewport;

                {
                    this.$content = r0;
                    this.$viewport = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    Float float0 = r.getWidth-impl(this.$viewport);
                    Float float1 = r.getHeight-impl(this.$viewport);
                    this.$content.invoke(float0, float1, o0, 0);
                }
            }));
            ((s)o0).updateRememberedValue(object2);
        }
        ((VectorPainter)object1).setComposition$ui_release(((u)object2));
        ((s)o0).endReplaceGroup();
        return (VectorPainter)object1;
    }
}

