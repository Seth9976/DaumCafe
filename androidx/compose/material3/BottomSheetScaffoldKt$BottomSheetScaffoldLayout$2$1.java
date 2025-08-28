package androidx.compose.material3;

import B.e;
import U7.a;
import U7.l;
import W7.d;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.layout.w0;
import g0.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;

public final class BottomSheetScaffoldKt.BottomSheetScaffoldLayout.2.1 implements w0 {
    public final SheetState a;
    public final a b;

    public BottomSheetScaffoldKt.BottomSheetScaffoldLayout.2.1(SheetState sheetState0, a a0) {
        super();
        this.a = sheetState0;
        this.b = a0;
    }

    @Override  // androidx.compose.ui.layout.w0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return w0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return w0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.w0
    public final o0 measure-3p2s80s(q0 q00, List list0, long v) {
        Integer integer0;
        List list1 = (List)list0.get(0);
        List list2 = (List)list0.get(1);
        List list3 = (List)list0.get(2);
        List list4 = (List)list0.get(3);
        int v3 = c.getMaxWidth-impl(v);
        int v4 = c.getMaxHeight-impl(v);
        long v5 = c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null);
        ArrayList arrayList0 = new ArrayList(list3.size());
        int v6 = list3.size();
        for(int v7 = 0; v7 < v6; v7 = e.d(((m0)list3.get(v7)), v5, arrayList0, v7, 1)) {
        }
        ArrayList arrayList1 = new ArrayList(list1.size());
        int v8 = list1.size();
        for(int v9 = 0; v9 < v8; v9 = e.d(((m0)list1.get(v9)), v5, arrayList1, v9, 1)) {
        }
        if(arrayList1.isEmpty()) {
            integer0 = null;
        }
        else {
            integer0 = ((N0)arrayList1.get(0)).getHeight();
            int v10 = h0.getLastIndex(arrayList1);
            if(1 <= v10) {
                for(int v2 = 1; true; ++v2) {
                    Integer integer1 = ((N0)arrayList1.get(v2)).getHeight();
                    if(integer1.compareTo(integer0) > 0) {
                        integer0 = integer1;
                    }
                    if(v2 == v10) {
                        break;
                    }
                }
            }
        }
        int v11 = integer0 == null ? 0 : ((int)integer0);
        long v12 = c.copy-Zbe2FdA$default(v5, 0, 0, 0, v4 - v11, 7, null);
        ArrayList arrayList2 = new ArrayList(list2.size());
        int v13 = list2.size();
        for(int v14 = 0; v14 < v13; v14 = e.d(((m0)list2.get(v14)), v12, arrayList2, v14, 1)) {
        }
        ArrayList arrayList3 = new ArrayList(list4.size());
        int v15 = list4.size();
        for(int v1 = 0; v1 < v15; v1 = e.d(((m0)list4.get(v1)), v5, arrayList3, v1, 1)) {
        }
        return q0.layout$default(q00, v3, v4, null, new l(v3, arrayList3, this.a, this.b, v4, arrayList2, arrayList1, v11) {
            final List $bodyPlaceables;
            final int $layoutHeight;
            final int $layoutWidth;
            final a $sheetOffset;
            final List $sheetPlaceables;
            final SheetState $sheetState;
            final List $snackbarPlaceables;
            final int $topBarHeight;
            final List $topBarPlaceables;

            {
                this.$sheetPlaceables = list0;
                this.$layoutWidth = v;
                this.$snackbarPlaceables = list1;
                this.$sheetState = sheetState0;
                this.$sheetOffset = a0;
                this.$layoutHeight = v1;
                this.$bodyPlaceables = list2;
                this.$topBarPlaceables = list3;
                this.$topBarHeight = v2;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                int v12;
                Integer integer3;
                Integer integer1;
                List list0 = this.$sheetPlaceables;
                Integer integer0 = null;
                if(list0.isEmpty()) {
                    integer1 = null;
                }
                else {
                    integer1 = ((N0)list0.get(0)).getWidth();
                    int v1 = h0.getLastIndex(list0);
                    if(1 <= v1) {
                        for(int v2 = 1; true; ++v2) {
                            Integer integer2 = ((N0)list0.get(v2)).getWidth();
                            if(integer2.compareTo(integer1) > 0) {
                                integer1 = integer2;
                            }
                            if(v2 == v1) {
                                break;
                            }
                        }
                    }
                }
                int v3 = Integer.max(0, (this.$layoutWidth - (integer1 == null ? 0 : ((int)integer1))) / 2);
                List list1 = this.$snackbarPlaceables;
                if(list1.isEmpty()) {
                    integer3 = null;
                }
                else {
                    integer3 = ((N0)list1.get(0)).getWidth();
                    int v4 = h0.getLastIndex(list1);
                    if(1 <= v4) {
                        for(int v5 = 1; true; ++v5) {
                            Integer integer4 = ((N0)list1.get(v5)).getWidth();
                            if(integer4.compareTo(integer3) > 0) {
                                integer3 = integer4;
                            }
                            if(v5 == v4) {
                                break;
                            }
                        }
                    }
                }
                int v6 = integer3 == null ? 0 : ((int)integer3);
                List list2 = this.$snackbarPlaceables;
                if(!list2.isEmpty()) {
                    integer0 = ((N0)list2.get(0)).getHeight();
                    int v7 = h0.getLastIndex(list2);
                    if(1 <= v7) {
                        for(int v8 = 1; true; ++v8) {
                            Integer integer5 = ((N0)list2.get(v8)).getHeight();
                            if(integer5.compareTo(integer0) > 0) {
                                integer0 = integer5;
                            }
                            if(v8 == v7) {
                                break;
                            }
                        }
                    }
                }
                int v9 = integer0 == null ? 0 : ((int)integer0);
                int v10 = (this.$layoutWidth - v6) / 2;
                int v11 = k.$EnumSwitchMapping$0[this.$sheetState.getCurrentValue().ordinal()];
                switch(v11) {
                    case 1: {
                        v12 = d.roundToInt(((Number)this.$sheetOffset.invoke()).floatValue());
                        break;
                    }
                    case 2: {
                        v12 = this.$layoutHeight;
                        break;
                    }
                    default: {
                        if(v11 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        v12 = this.$layoutHeight;
                    }
                }
                List list3 = this.$bodyPlaceables;
                int v13 = this.$topBarHeight;
                int v14 = list3.size();
                for(int v15 = 0; v15 < v14; ++v15) {
                    M0.placeRelative$default(m00, ((N0)list3.get(v15)), 0, v13, 0.0f, 4, null);
                }
                List list4 = this.$topBarPlaceables;
                int v16 = list4.size();
                for(int v17 = 0; v17 < v16; ++v17) {
                    M0.placeRelative$default(m00, ((N0)list4.get(v17)), 0, 0, 0.0f, 4, null);
                }
                List list5 = this.$sheetPlaceables;
                int v18 = list5.size();
                for(int v19 = 0; v19 < v18; ++v19) {
                    M0.placeRelative$default(m00, ((N0)list5.get(v19)), v3, 0, 0.0f, 4, null);
                }
                List list6 = this.$snackbarPlaceables;
                int v20 = list6.size();
                for(int v = 0; v < v20; ++v) {
                    M0.placeRelative$default(m00, ((N0)list6.get(v)), v10, v12 - v9, 0.0f, 4, null);
                }
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return w0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.w0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return w0.super.minIntrinsicWidth(k0, list0, v);
    }
}

