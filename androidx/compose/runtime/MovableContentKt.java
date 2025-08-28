package androidx.compose.runtime;

import U7.p;
import U7.q;
import U7.r;
import androidx.compose.runtime.internal.b;
import com.google.common.base.z;
import kotlin.L;
import kotlin.Pair;
import kotlin.t;

public abstract class MovableContentKt {
    public static final int movableContentKey = 0x78CC281;

    public static final p movableContentOf(p p0) {
        return b.composableLambdaInstance(0xD9B6ABEF, true, new p(new v0(b.composableLambdaInstance(-1079330685, true, new q(p0) {
            final p $content;

            {
                this.$content = p0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((L)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(L l0, o o0, int v) {
                if((v & 17) == 16 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                boolean z = !z.A(this.$content, o0, 0);
            }
        }))) {
            final v0 $movableContent;

            {
                this.$movableContent = v00;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((o)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(o o0, int v) {
                if((v & 3) == 2 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                ((s)o0).insertMovableContent(this.$movableContent, L.INSTANCE);
            }
        });
    }

    public static final q movableContentOf(q q0) {
        return b.composableLambdaInstance(-434707029, true, new q(new v0(q0)) {
            final v0 $movableContent;

            {
                this.$movableContent = v00;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(object0, ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Object object0, o o0, int v) {
                if((v & 6) == 0) {
                    v |= (((v & 8) == 0 ? ((s)o0).changed(object0) : ((s)o0).changedInstance(object0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                ((s)o0).insertMovableContent(this.$movableContent, object0);
            }
        });
    }

    public static final r movableContentOf(r r0) {
        return b.composableLambdaInstance(-1200019734, true, new r(new v0(b.composableLambdaInstance(0x6E41EDF1, true, new q(r0) {
            final r $content;

            {
                this.$content = r0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((Pair)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Pair pair0, o o0, int v) {
                if((v & 6) == 0) {
                    v |= (((v & 8) == 0 ? ((s)o0).changed(pair0) : ((s)o0).changedInstance(pair0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$content.invoke(pair0.getFirst(), pair0.getSecond(), o0, 0);
            }
        }))) {
            final v0 $movableContent;

            {
                this.$movableContent = v00;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(object0, object1, ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Object object0, Object object1, o o0, int v) {
                int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o0).changed(object0) : ((s)o0).changedInstance(object0)) ? 4 : 2) | v : v;
                if((v & 0x30) == 0) {
                    v1 |= (((v & 0x40) == 0 ? ((s)o0).changed(object1) : ((s)o0).changedInstance(object1)) ? 0x20 : 16);
                }
                if((v1 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Pair pair0 = t.to(object0, object1);
                ((s)o0).insertMovableContent(this.$movableContent, pair0);
            }
        });
    }

    public static final U7.s movableContentOf(U7.s s0) {
        return b.composableLambdaInstance(-1083870185, true, new U7.s(new v0(b.composableLambdaInstance(0xEF0C23B3, true, new q(s0) {
            final U7.s $content;

            {
                this.$content = s0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((Pair)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Pair pair0, o o0, int v) {
                if((v & 6) == 0) {
                    v |= (((v & 8) == 0 ? ((s)o0).changed(pair0) : ((s)o0).changedInstance(pair0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$content.invoke(((Pair)pair0.getFirst()).getFirst(), ((Pair)pair0.getFirst()).getSecond(), pair0.getSecond(), o0, 0);
            }
        }))) {
            final v0 $movableContent;

            {
                this.$movableContent = v00;
                super(5);
            }

            @Override  // U7.s
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
                this.invoke(object0, object1, object2, ((o)object3), ((Number)object4).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Object object0, Object object1, Object object2, o o0, int v) {
                int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o0).changed(object0) : ((s)o0).changedInstance(object0)) ? 4 : 2) | v : v;
                if((v & 0x30) == 0) {
                    v1 |= (((v & 0x40) == 0 ? ((s)o0).changed(object1) : ((s)o0).changedInstance(object1)) ? 0x20 : 16);
                }
                if((v & 0x180) == 0) {
                    v1 |= (((v & 0x200) == 0 ? ((s)o0).changed(object2) : ((s)o0).changedInstance(object2)) ? 0x100 : 0x80);
                }
                if((v1 & 0x493) == 1170 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Pair pair0 = t.to(t.to(object0, object1), object2);
                ((s)o0).insertMovableContent(this.$movableContent, pair0);
            }
        });
    }

    public static final U7.t movableContentOf(U7.t t0) {
        return b.composableLambdaInstance(0x982D0E4F, true, new U7.t(new v0(b.composableLambdaInstance(0x6FD65975, true, new q(t0) {
            final U7.t $content;

            {
                this.$content = t0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((Pair)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Pair pair0, o o0, int v) {
                if((v & 6) == 0) {
                    v |= (((v & 8) == 0 ? ((s)o0).changed(pair0) : ((s)o0).changedInstance(pair0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$content.invoke(((Pair)pair0.getFirst()).getFirst(), ((Pair)pair0.getFirst()).getSecond(), ((Pair)pair0.getSecond()).getFirst(), ((Pair)pair0.getSecond()).getSecond(), o0, 0);
            }
        }))) {
            final v0 $movableContent;

            {
                this.$movableContent = v00;
                super(6);
            }

            @Override  // U7.t
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
                this.invoke(object0, object1, object2, object3, ((o)object4), ((Number)object5).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Object object0, Object object1, Object object2, Object object3, o o0, int v) {
                int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o0).changed(object0) : ((s)o0).changedInstance(object0)) ? 4 : 2) | v : v;
                if((v & 0x30) == 0) {
                    v1 |= (((v & 0x40) == 0 ? ((s)o0).changed(object1) : ((s)o0).changedInstance(object1)) ? 0x20 : 16);
                }
                if((v & 0x180) == 0) {
                    v1 |= (((v & 0x200) == 0 ? ((s)o0).changed(object2) : ((s)o0).changedInstance(object2)) ? 0x100 : 0x80);
                }
                if((v & 0xC00) == 0) {
                    v1 |= (((v & 0x1000) == 0 ? ((s)o0).changed(object3) : ((s)o0).changedInstance(object3)) ? 0x800 : 0x400);
                }
                if((v1 & 9363) == 9362 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Pair pair0 = t.to(t.to(object0, object1), t.to(object2, object3));
                ((s)o0).insertMovableContent(this.$movableContent, pair0);
            }
        });
    }

    public static final q movableContentWithReceiverOf(q q0) {
        return b.composableLambdaInstance(506997506, true, new q(new v0(b.composableLambdaInstance(0xEF37CA2, true, new q(q0) {
            final q $content;

            {
                this.$content = q0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(object0, ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Object object0, o o0, int v) {
                if((v & 6) == 0) {
                    v |= (((v & 8) == 0 ? ((s)o0).changed(object0) : ((s)o0).changedInstance(object0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$content.invoke(object0, o0, ((int)(v & 14)));
            }
        }))) {
            final v0 $movableContent;

            {
                this.$movableContent = v00;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(object0, ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Object object0, o o0, int v) {
                if((v & 6) == 0) {
                    v |= (((v & 8) == 0 ? ((s)o0).changed(object0) : ((s)o0).changedInstance(object0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                ((s)o0).insertMovableContent(this.$movableContent, object0);
            }
        });
    }

    public static final r movableContentWithReceiverOf(r r0) {
        return b.composableLambdaInstance(0x2564AA06, true, new r(new v0(b.composableLambdaInstance(0x306766A6, true, new q(r0) {
            final r $content;

            {
                this.$content = r0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((Pair)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Pair pair0, o o0, int v) {
                if((v & 6) == 0) {
                    v |= (((v & 8) == 0 ? ((s)o0).changed(pair0) : ((s)o0).changedInstance(pair0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$content.invoke(pair0.getFirst(), pair0.getSecond(), o0, 0);
            }
        }))) {
            final v0 $movableContent;

            {
                this.$movableContent = v00;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(object0, object1, ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Object object0, Object object1, o o0, int v) {
                int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o0).changed(object0) : ((s)o0).changedInstance(object0)) ? 4 : 2) | v : v;
                if((v & 0x30) == 0) {
                    v1 |= (((v & 0x40) == 0 ? ((s)o0).changed(object1) : ((s)o0).changedInstance(object1)) ? 0x20 : 16);
                }
                if((v1 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Pair pair0 = t.to(object0, object1);
                ((s)o0).insertMovableContent(this.$movableContent, pair0);
            }
        });
    }

    public static final U7.s movableContentWithReceiverOf(U7.s s0) {
        return b.composableLambdaInstance(0x22C605C5, true, new U7.s(new v0(b.composableLambdaInstance(-1322148760, true, new q(s0) {
            final U7.s $content;

            {
                this.$content = s0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((Pair)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Pair pair0, o o0, int v) {
                if((v & 6) == 0) {
                    v |= (((v & 8) == 0 ? ((s)o0).changed(pair0) : ((s)o0).changedInstance(pair0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$content.invoke(((Pair)pair0.getFirst()).getFirst(), ((Pair)pair0.getFirst()).getSecond(), pair0.getSecond(), o0, 0);
            }
        }))) {
            final v0 $movableContent;

            {
                this.$movableContent = v00;
                super(5);
            }

            @Override  // U7.s
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
                this.invoke(object0, object1, object2, ((o)object3), ((Number)object4).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Object object0, Object object1, Object object2, o o0, int v) {
                int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o0).changed(object0) : ((s)o0).changedInstance(object0)) ? 4 : 2) | v : v;
                if((v & 0x30) == 0) {
                    v1 |= (((v & 0x40) == 0 ? ((s)o0).changed(object1) : ((s)o0).changedInstance(object1)) ? 0x20 : 16);
                }
                if((v & 0x180) == 0) {
                    v1 |= (((v & 0x200) == 0 ? ((s)o0).changed(object2) : ((s)o0).changedInstance(object2)) ? 0x100 : 0x80);
                }
                if((v1 & 0x493) == 1170 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Pair pair0 = t.to(t.to(object0, object1), object2);
                ((s)o0).insertMovableContent(this.$movableContent, pair0);
            }
        });
    }

    public static final U7.t movableContentWithReceiverOf(U7.t t0) {
        return b.composableLambdaInstance(1468683306, true, new U7.t(new v0(b.composableLambdaInstance(0x31FBD22A, true, new q(t0) {
            final U7.t $content;

            {
                this.$content = t0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((Pair)object0), ((o)object1), ((Number)object2).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Pair pair0, o o0, int v) {
                if((v & 6) == 0) {
                    v |= (((v & 8) == 0 ? ((s)o0).changed(pair0) : ((s)o0).changedInstance(pair0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$content.invoke(((Pair)pair0.getFirst()).getFirst(), ((Pair)pair0.getFirst()).getSecond(), ((Pair)pair0.getSecond()).getFirst(), ((Pair)pair0.getSecond()).getSecond(), o0, 0);
            }
        }))) {
            final v0 $movableContent;

            {
                this.$movableContent = v00;
                super(6);
            }

            @Override  // U7.t
            public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
                this.invoke(object0, object1, object2, object3, ((o)object4), ((Number)object5).intValue());
                return L.INSTANCE;
            }

            public final void invoke(Object object0, Object object1, Object object2, Object object3, o o0, int v) {
                int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o0).changed(object0) : ((s)o0).changedInstance(object0)) ? 4 : 2) | v : v;
                if((v & 0x30) == 0) {
                    v1 |= (((v & 0x40) == 0 ? ((s)o0).changed(object1) : ((s)o0).changedInstance(object1)) ? 0x20 : 16);
                }
                if((v & 0x180) == 0) {
                    v1 |= (((v & 0x200) == 0 ? ((s)o0).changed(object2) : ((s)o0).changedInstance(object2)) ? 0x100 : 0x80);
                }
                if((v & 0xC00) == 0) {
                    v1 |= (((v & 0x1000) == 0 ? ((s)o0).changed(object3) : ((s)o0).changedInstance(object3)) ? 0x800 : 0x400);
                }
                if((v1 & 9363) == 9362 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Pair pair0 = t.to(t.to(object0, object1), t.to(object2, object3));
                ((s)o0).insertMovableContent(this.$movableContent, pair0);
            }
        });
    }
}

