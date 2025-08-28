package androidx.compose.ui.input.pointer;

import O.i;
import O.j;
import android.os.Build.VERSION;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;

public final class h {
    public static final int $stable = 8;
    public long a;
    public final SparseLongArray b;
    public final SparseBooleanArray c;
    public final ArrayList d;
    public int e;
    public int f;

    public h() {
        super();
        this.b = new SparseLongArray();
        this.c = new SparseBooleanArray();
        this.d = new ArrayList();
        this.e = -1;
        this.f = -1;
    }

    public final B convertToPointerInputEvent$ui_release(MotionEvent motionEvent0, N n0) {
        int v25;
        long v24;
        long v23;
        long v22;
        int v18;
        int v17;
        long v16;
        int v11;
        int v = motionEvent0.getActionMasked();
        SparseLongArray sparseLongArray0 = this.b;
        SparseBooleanArray sparseBooleanArray0 = this.c;
        if(v != 3 && v != 4) {
            if(motionEvent0.getPointerCount() == 1) {
                int v1 = motionEvent0.getToolType(0);
                int v2 = motionEvent0.getSource();
                if(v1 != this.e || v2 != this.f) {
                    this.e = v1;
                    this.f = v2;
                    sparseBooleanArray0.clear();
                    sparseLongArray0.clear();
                }
            }
            int v3 = motionEvent0.getActionMasked();
            if(v3 == 0) {
            label_22:
                int v6 = motionEvent0.getActionIndex();
                int v7 = motionEvent0.getPointerId(v6);
                if(sparseLongArray0.indexOfKey(v7) < 0) {
                    long v8 = this.a;
                    this.a = v8 + 1L;
                    sparseLongArray0.put(v7, v8);
                    if(motionEvent0.getToolType(v6) == 3) {
                        sparseBooleanArray0.put(v7, true);
                    }
                }
            }
            else {
                switch(v3) {
                    case 5: {
                        goto label_22;
                    }
                    case 9: {
                        int v4 = motionEvent0.getPointerId(0);
                        if(sparseLongArray0.indexOfKey(v4) < 0) {
                            long v5 = this.a;
                            this.a = v5 + 1L;
                            sparseLongArray0.put(v4, v5);
                        }
                    }
                }
            }
            int v9 = v == 9 || (v == 7 || v == 10) ? 1 : 0;
            int v10 = v == 8 ? 1 : 0;
            if(v9 != 0) {
                sparseBooleanArray0.put(motionEvent0.getPointerId(motionEvent0.getActionIndex()), true);
            }
            switch(v) {
                case 1: {
                    v11 = 0;
                    break;
                }
                case 6: {
                    v11 = motionEvent0.getActionIndex();
                    break;
                }
                default: {
                    v11 = -1;
                }
            }
            ArrayList arrayList0 = this.d;
            arrayList0.clear();
            int v12 = motionEvent0.getPointerCount();
            int v13 = 0;
            while(v13 < v12) {
                boolean z = v9 == 0 && v13 != v11 && (v10 == 0 || motionEvent0.getButtonState() != 0);
                int v14 = motionEvent0.getPointerId(v13);
                int v15 = sparseLongArray0.indexOfKey(v14);
                if(v15 >= 0) {
                    v16 = sparseLongArray0.valueAt(v15);
                    v17 = v9;
                    v18 = v10;
                }
                else {
                    v17 = v9;
                    long v19 = this.a;
                    v18 = v10;
                    this.a = v19 + 1L;
                    sparseLongArray0.put(v14, v19);
                    v16 = v19;
                }
                float f = motionEvent0.getPressure(v13);
                long v20 = j.Offset(motionEvent0.getX(v13), motionEvent0.getY(v13));
                long v21 = i.copy-dBAh8RU$default(v20, 0.0f, 0.0f, 3, null);
                if(v13 == 0) {
                    v22 = j.Offset(motionEvent0.getRawX(), motionEvent0.getRawY());
                    v23 = v22;
                    v24 = ((AndroidComposeView)n0).screenToLocal-MK-Hz9U(v22);
                }
                else if(Build.VERSION.SDK_INT >= 29) {
                    v22 = androidx.compose.ui.input.pointer.i.INSTANCE.toRawOffset-dBAh8RU(motionEvent0, v13);
                    v23 = v22;
                    v24 = ((AndroidComposeView)n0).screenToLocal-MK-Hz9U(v22);
                }
                else {
                    v24 = v20;
                    v23 = ((AndroidComposeView)n0).localToScreen-MK-Hz9U(v20);
                }
                switch(motionEvent0.getToolType(v13)) {
                    case 0: {
                        v25 = M.Companion.getUnknown-T8wyACA();
                        break;
                    }
                    case 1: {
                        v25 = M.Companion.getTouch-T8wyACA();
                        break;
                    }
                    case 2: {
                        v25 = M.Companion.getStylus-T8wyACA();
                        break;
                    }
                    case 3: {
                        v25 = M.Companion.getMouse-T8wyACA();
                        break;
                    }
                    case 4: {
                        v25 = M.Companion.getEraser-T8wyACA();
                        break;
                    }
                    default: {
                        v25 = M.Companion.getUnknown-T8wyACA();
                    }
                }
                ArrayList arrayList1 = new ArrayList(motionEvent0.getHistorySize());
                int v26 = motionEvent0.getHistorySize();
                for(int v27 = 0; v27 < v26; ++v27) {
                    float f1 = motionEvent0.getHistoricalX(v13, v27);
                    float f2 = motionEvent0.getHistoricalY(v13, v27);
                    if(!Float.isInfinite(f1) && !Float.isNaN(f1) && !Float.isInfinite(f2) && !Float.isNaN(f2)) {
                        long v28 = j.Offset(f1, f2);
                        arrayList1.add(new e(motionEvent0.getHistoricalEventTime(v27), v28, v28, null));
                    }
                }
                long v29 = motionEvent0.getActionMasked() == 8 ? j.Offset(motionEvent0.getAxisValue(10), 0.0f - motionEvent0.getAxisValue(9)) : i.Companion.getZero-F1C5BW0();
                boolean z1 = sparseBooleanArray0.get(motionEvent0.getPointerId(v13), false);
                arrayList0.add(new C(v16, motionEvent0.getEventTime(), v23, v24, z, f, v25, z1, arrayList1, v29, v21, null));
                ++v13;
                v9 = v17;
                v10 = v18;
            }
            switch(motionEvent0.getActionMasked()) {
                case 1: 
                case 6: {
                    int v30 = motionEvent0.getPointerId(motionEvent0.getActionIndex());
                    if(!sparseBooleanArray0.get(v30, false)) {
                        sparseLongArray0.delete(v30);
                        sparseBooleanArray0.delete(v30);
                    }
                }
            }
            if(sparseLongArray0.size() > motionEvent0.getPointerCount()) {
                int v31 = sparseLongArray0.size() - 1;
                while(-1 < v31) {
                    int v32 = sparseLongArray0.keyAt(v31);
                    int v33 = motionEvent0.getPointerCount();
                    int v34 = 0;
                    while(true) {
                        if(v34 < v33) {
                            if(motionEvent0.getPointerId(v34) == v32) {
                                break;
                            }
                            else {
                                ++v34;
                                continue;
                            }
                        }
                        sparseLongArray0.removeAt(v31);
                        sparseBooleanArray0.delete(v32);
                        break;
                    }
                    --v31;
                }
            }
            return new B(motionEvent0.getEventTime(), arrayList0, motionEvent0);
        }
        sparseLongArray0.clear();
        sparseBooleanArray0.clear();
        return null;
    }

    public final void endStream(int v) {
        this.c.delete(v);
        this.b.delete(v);
    }

    public final SparseLongArray getMotionEventToComposePointerIdMap$ui_release() {
        return this.b;
    }

    public static void getMotionEventToComposePointerIdMap$ui_release$annotations() {
    }
}

