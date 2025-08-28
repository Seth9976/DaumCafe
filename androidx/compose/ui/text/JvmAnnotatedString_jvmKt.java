package androidx.compose.ui.text;

import U7.l;
import U7.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.S0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.t;

public abstract class JvmAnnotatedString_jvmKt {
    public static final void a(List list0, TreeSet treeSet0) {
        if(list0 != null) {
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                g g0 = (g)list0.get(v1);
                treeSet0.add(g0.getStart());
                treeSet0.add(g0.getEnd());
            }
        }
    }

    public static final i transform(i i0, q q0) {
        ArrayList arrayList2;
        ArrayList arrayList1;
        TreeSet treeSet0 = S0.sortedSetOf(new Integer[]{0, i0.getText().length()});
        JvmAnnotatedString_jvmKt.a(i0.getSpanStylesOrNull$ui_text_release(), treeSet0);
        JvmAnnotatedString_jvmKt.a(i0.getParagraphStylesOrNull$ui_text_release(), treeSet0);
        JvmAnnotatedString_jvmKt.a(i0.getAnnotations$ui_text_release(), treeSet0);
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        ref$ObjectRef0.element = "";
        Map map0 = G0.mutableMapOf(new Pair[]{t.to(0, 0)});
        s0.windowed$default(treeSet0, 2, 0, false, new l(ref$ObjectRef0, q0, i0, map0) {
            final Map $offsetMap;
            final Ref.ObjectRef $resultStr;
            final i $this_transform;
            final q $transform;

            {
                this.$resultStr = ref$ObjectRef0;
                this.$transform = q0;
                this.$this_transform = i0;
                this.$offsetMap = map0;
                super(1);
            }

            public final Integer invoke(List list0) {
                int v = ((Number)list0.get(0)).intValue();
                int v1 = ((Number)list0.get(1)).intValue();
                this.$resultStr.element = ((String)this.$resultStr.element) + ((String)this.$transform.invoke(this.$this_transform.getText(), v, v1));
                return (Integer)this.$offsetMap.put(v1, ((String)this.$resultStr.element).length());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((List)object0));
            }
        }, 6, null);
        List list0 = i0.getSpanStylesOrNull$ui_text_release();
        ArrayList arrayList0 = null;
        if(list0 == null) {
            arrayList1 = null;
        }
        else {
            arrayList1 = new ArrayList(list0.size());
            int v1 = list0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                g g0 = (g)list0.get(v2);
                Object object0 = map0.get(g0.getStart());
                A.checkNotNull(object0);
                Object object1 = map0.get(g0.getEnd());
                A.checkNotNull(object1);
                arrayList1.add(new g(g0.getItem(), ((Number)object0).intValue(), ((Number)object1).intValue()));
            }
        }
        List list1 = i0.getParagraphStylesOrNull$ui_text_release();
        if(list1 == null) {
            arrayList2 = null;
        }
        else {
            arrayList2 = new ArrayList(list1.size());
            int v3 = list1.size();
            for(int v4 = 0; v4 < v3; ++v4) {
                g g1 = (g)list1.get(v4);
                Object object2 = map0.get(g1.getStart());
                A.checkNotNull(object2);
                Object object3 = map0.get(g1.getEnd());
                A.checkNotNull(object3);
                arrayList2.add(new g(g1.getItem(), ((Number)object2).intValue(), ((Number)object3).intValue()));
            }
        }
        List list2 = i0.getAnnotations$ui_text_release();
        if(list2 != null) {
            arrayList0 = new ArrayList(list2.size());
            int v5 = list2.size();
            for(int v = 0; v < v5; ++v) {
                g g2 = (g)list2.get(v);
                Object object4 = map0.get(g2.getStart());
                A.checkNotNull(object4);
                Object object5 = map0.get(g2.getEnd());
                A.checkNotNull(object5);
                arrayList0.add(new g(g2.getItem(), ((Number)object4).intValue(), ((Number)object5).intValue()));
            }
        }
        return new i(((String)ref$ObjectRef0.element), arrayList1, arrayList2, arrayList0);
    }
}

