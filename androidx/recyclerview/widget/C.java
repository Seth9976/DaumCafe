package androidx.recyclerview.widget;

import O2.a;
import androidx.core.util.j;
import java.util.ArrayList;

public final class c implements D0 {
    public final j a;
    public final ArrayList b;
    public final ArrayList c;
    public final O0 d;
    public final a e;
    public int f;

    public c(O0 o00) {
        super();
        this.a = new j(30);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = 0;
        this.d = o00;
        this.e = new a(this);
    }

    public final boolean a(int v) {
        ArrayList arrayList0 = this.c;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            b b0 = (b)arrayList0.get(v2);
            int v3 = b0.a;
            if(v3 == 8) {
                if(this.f(b0.d, v2 + 1) == v) {
                    return true;
                }
            }
            else if(v3 == 1) {
                int v4 = b0.b;
                int v5 = b0.d + v4;
                while(v4 < v5) {
                    if(this.f(v4, v2 + 1) == v) {
                        return true;
                    }
                    ++v4;
                }
            }
        }
        return false;
    }

    public int applyPendingUpdatesToPosition(int v) {
        ArrayList arrayList0 = this.b;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            b b0 = (b)arrayList0.get(v2);
            switch(b0.a) {
                case 1: {
                    if(b0.b <= v) {
                        v += b0.d;
                    }
                    break;
                }
                case 2: {
                    int v3 = b0.b;
                    if(v3 <= v) {
                        int v4 = b0.d;
                        if(v3 + v4 > v) {
                            return -1;
                        }
                        v -= v4;
                    }
                    break;
                }
                case 8: {
                    int v5 = b0.b;
                    if(v5 == v) {
                        v = b0.d;
                    }
                    else {
                        if(v5 < v) {
                            --v;
                        }
                        if(b0.d <= v) {
                            ++v;
                        }
                    }
                }
            }
        }
        return v;
    }

    public final void b() {
        ArrayList arrayList0 = this.c;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            b b0 = (b)arrayList0.get(v1);
            this.d.onDispatchSecondPass(b0);
        }
        this.j(arrayList0);
        this.f = 0;
    }

    public final void c() {
        this.b();
        ArrayList arrayList0 = this.b;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            b b0 = (b)arrayList0.get(v1);
            O0 o00 = this.d;
            switch(b0.a) {
                case 1: {
                    o00.onDispatchSecondPass(b0);
                    o00.offsetPositionsForAdd(b0.b, b0.d);
                    break;
                }
                case 2: {
                    o00.onDispatchSecondPass(b0);
                    o00.offsetPositionsForRemovingInvisible(b0.b, b0.d);
                    break;
                }
                case 4: {
                    o00.onDispatchSecondPass(b0);
                    o00.markViewHoldersUpdated(b0.b, b0.d, b0.c);
                    break;
                }
                case 8: {
                    o00.onDispatchSecondPass(b0);
                    o00.offsetPositionsForMove(b0.b, b0.d);
                }
            }
        }
        this.j(arrayList0);
        this.f = 0;
    }

    public final void d(b b0) {
        int v3;
        int v = b0.a;
        if(v == 1 || v == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int v1 = this.k(b0.b, v);
        int v2 = b0.b;
        switch(b0.a) {
            case 2: {
                v3 = 0;
                break;
            }
            case 4: {
                v3 = 1;
                break;
            }
            default: {
                throw new IllegalArgumentException("op should be remove or update." + b0);
            }
        }
        int v5 = 1;
        for(int v4 = 1; v4 < b0.d; ++v4) {
            int v6 = this.k(v3 * v4 + b0.b, b0.a);
            int v7 = b0.a;
            switch(v7) {
                case 2: {
                    if(v6 == v1) {
                        ++v5;
                        continue;
                    }
                    break;
                }
                case 4: {
                    if(v6 == v1 + 1) {
                        ++v5;
                        continue;
                    }
                }
            }
            b b1 = this.obtainUpdateOp(v7, v1, v5, b0.c);
            this.e(b1, v2);
            this.recycleUpdateOp(b1);
            if(b0.a == 4) {
                v2 += v5;
            }
            v5 = 1;
            v1 = v6;
        }
        Object object0 = b0.c;
        this.recycleUpdateOp(b0);
        if(v5 > 0) {
            b b2 = this.obtainUpdateOp(b0.a, v1, v5, object0);
            this.e(b2, v2);
            this.recycleUpdateOp(b2);
        }
    }

    public final void e(b b0, int v) {
        O0 o00 = this.d;
        o00.onDispatchFirstPass(b0);
        switch(b0.a) {
            case 2: {
                o00.offsetPositionsForRemovingInvisible(v, b0.d);
                return;
            }
            case 4: {
                o00.markViewHoldersUpdated(v, b0.d, b0.c);
                return;
            }
            default: {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
        }
    }

    public final int f(int v, int v1) {
        ArrayList arrayList0 = this.c;
        int v2 = arrayList0.size();
        while(v1 < v2) {
            b b0 = (b)arrayList0.get(v1);
            int v3 = b0.a;
            if(v3 == 8) {
                int v4 = b0.b;
                if(v4 == v) {
                    v = b0.d;
                }
                else {
                    if(v4 < v) {
                        --v;
                    }
                    if(b0.d <= v) {
                        ++v;
                    }
                }
            }
            else {
                int v5 = b0.b;
                if(v5 <= v) {
                    switch(v3) {
                        case 1: {
                            v += b0.d;
                            break;
                        }
                        case 2: {
                            int v6 = b0.d;
                            if(v < v5 + v6) {
                                return -1;
                            }
                            v -= v6;
                        }
                    }
                }
            }
            ++v1;
        }
        return v;
    }

    public final boolean g() {
        return this.b.size() > 0;
    }

    public final void h(b b0) {
        this.c.add(b0);
        O0 o00 = this.d;
        switch(b0.a) {
            case 1: {
                o00.offsetPositionsForAdd(b0.b, b0.d);
                return;
            }
            case 2: {
                o00.offsetPositionsForRemovingLaidOutOrNewView(b0.b, b0.d);
                return;
            }
            case 4: {
                o00.markViewHoldersUpdated(b0.b, b0.d, b0.c);
                return;
            }
            case 8: {
                o00.offsetPositionsForMove(b0.b, b0.d);
                return;
            }
            default: {
                throw new IllegalArgumentException("Unknown update op type for " + b0);
            }
        }
    }

    public final void i() {
        int v38;
        boolean z3;
        b b3;
        boolean z2;
        boolean z1;
        ArrayList arrayList0 = this.b;
        a a0 = this.e;
        a0.getClass();
        while(true) {
            int v = arrayList0.size() - 1;
            boolean z = false;
            while(true) {
                if(v < 0) {
                    v = -1;
                    break;
                }
                if(((b)arrayList0.get(v)).a != 8) {
                    z = true;
                }
                else if(z) {
                    break;
                }
                --v;
            }
            b b0 = null;
            if(v == -1) {
                break;
            }
            b b1 = (b)arrayList0.get(v);
            b b2 = (b)arrayList0.get(v + 1);
            int v2 = b2.a;
            if(v2 == 1) {
                int v25 = b1.d;
                int v26 = b2.b;
                int v27 = v25 >= v26 ? 0 : -1;
                int v28 = b1.b;
                if(v28 < v26) {
                    ++v27;
                }
                if(v26 <= v28) {
                    b1.b = v28 + b2.d;
                }
                int v29 = b2.b;
                if(v29 <= v25) {
                    b1.d = v25 + b2.d;
                }
                b2.b = v29 + v27;
                arrayList0.set(v, b2);
                arrayList0.set(v + 1, b1);
            }
            else {
                c c0 = (c)a0.a;
                switch(v2) {
                    case 2: {
                        int v3 = b1.b;
                        int v4 = b1.d;
                        if(v3 < v4) {
                            z1 = b2.b == v3 && b2.d == v4 - v3;
                            z2 = false;
                        }
                        else if(b2.b != v4 + 1 || b2.d != v3 - v4) {
                            z2 = true;
                            z1 = false;
                        }
                        else {
                            z1 = true;
                            z2 = true;
                        }
                        int v5 = b2.b;
                        if(v4 < v5) {
                            b2.b = v5 - 1;
                        }
                        else {
                            int v6 = b2.d;
                            if(v4 < v5 + v6) {
                                b2.d = v6 - 1;
                                b1.a = 2;
                                b1.d = 1;
                                if(b2.d != 0) {
                                    break;
                                }
                                arrayList0.remove(v + 1);
                                c0.recycleUpdateOp(b2);
                                break;
                            }
                        }
                        int v7 = b1.b;
                        int v8 = b2.b;
                        if(v7 <= v8) {
                            b2.b = v8 + 1;
                        }
                        else {
                            int v9 = v8 + b2.d;
                            if(v7 < v9) {
                                b0 = c0.obtainUpdateOp(2, v7 + 1, v9 - v7, null);
                                b2.d = b1.b - b2.b;
                            }
                        }
                        if(z1) {
                            arrayList0.set(v, b2);
                            arrayList0.remove(v + 1);
                            c0.recycleUpdateOp(b1);
                        }
                        else {
                            if(z2) {
                                if(b0 != null) {
                                    int v10 = b1.b;
                                    if(v10 > b0.b) {
                                        b1.b = v10 - b0.d;
                                    }
                                    int v11 = b1.d;
                                    if(v11 > b0.b) {
                                        b1.d = v11 - b0.d;
                                    }
                                }
                                int v12 = b1.b;
                                if(v12 > b2.b) {
                                    b1.b = v12 - b2.d;
                                }
                                int v13 = b1.d;
                                if(v13 > b2.b) {
                                    b1.d = v13 - b2.d;
                                }
                            }
                            else {
                                if(b0 != null) {
                                    int v14 = b1.b;
                                    if(v14 >= b0.b) {
                                        b1.b = v14 - b0.d;
                                    }
                                    int v15 = b1.d;
                                    if(v15 >= b0.b) {
                                        b1.d = v15 - b0.d;
                                    }
                                }
                                int v16 = b1.b;
                                if(v16 >= b2.b) {
                                    b1.b = v16 - b2.d;
                                }
                                int v17 = b1.d;
                                if(v17 >= b2.b) {
                                    b1.d = v17 - b2.d;
                                }
                            }
                            arrayList0.set(v, b2);
                            if(b1.b == b1.d) {
                                arrayList0.remove(v + 1);
                            }
                            else {
                                arrayList0.set(v + 1, b1);
                            }
                            if(b0 == null) {
                                break;
                            }
                            arrayList0.add(v, b0);
                        }
                        break;
                    }
                    case 4: {
                        int v18 = b1.d;
                        int v19 = b2.b;
                        if(v18 < v19) {
                            b2.b = v19 - 1;
                        }
                        else {
                            int v20 = b2.d;
                            if(v18 < v19 + v20) {
                                b2.d = v20 - 1;
                                b3 = c0.obtainUpdateOp(4, b1.b, 1, b2.c);
                                goto label_110;
                            }
                        }
                        b3 = null;
                    label_110:
                        int v21 = b1.b;
                        int v22 = b2.b;
                        if(v21 <= v22) {
                            b2.b = v22 + 1;
                        }
                        else {
                            int v23 = v22 + b2.d;
                            if(v21 < v23) {
                                int v24 = v23 - v21;
                                b0 = c0.obtainUpdateOp(4, v21 + 1, v24, b2.c);
                                b2.d -= v24;
                            }
                        }
                        arrayList0.set(v + 1, b1);
                        if(b2.d > 0) {
                            arrayList0.set(v, b2);
                        }
                        else {
                            arrayList0.remove(v);
                            c0.recycleUpdateOp(b2);
                        }
                        if(b3 != null) {
                            arrayList0.add(v, b3);
                        }
                        if(b0 == null) {
                            break;
                        }
                        arrayList0.add(v, b0);
                    }
                }
            }
        }
        int v30 = arrayList0.size();
        int v31 = 0;
        for(int v1 = -1; v31 < v30; v1 = -1) {
            b b4 = (b)arrayList0.get(v31);
            int v32 = b4.a;
            if(v32 == 1) {
                this.h(b4);
            }
            else {
                O0 o00 = this.d;
                switch(v32) {
                    case 2: {
                        int v33 = b4.b;
                        int v34 = b4.d + v33;
                        int v35 = v33;
                        int v36 = 0;
                        int v37;
                        for(v37 = -1; v35 < v34; v37 = v38) {
                            if(o00.findViewHolder(v35) != null || this.a(v35)) {
                                if(v37 == 0) {
                                    this.d(this.obtainUpdateOp(2, v33, v36, null));
                                    z3 = true;
                                }
                                else {
                                    z3 = false;
                                }
                                v38 = 1;
                            }
                            else {
                                if(v37 == 1) {
                                    this.h(this.obtainUpdateOp(2, v33, v36, null));
                                    z3 = true;
                                }
                                else {
                                    z3 = false;
                                }
                                v38 = 0;
                            }
                            if(z3) {
                                v35 -= v36;
                                v34 -= v36;
                                v36 = 1;
                            }
                            else {
                                ++v36;
                            }
                            ++v35;
                        }
                        if(v36 != b4.d) {
                            this.recycleUpdateOp(b4);
                            b4 = this.obtainUpdateOp(2, v33, v36, null);
                        }
                        if(v37 == 0) {
                            this.d(b4);
                        }
                        else {
                            this.h(b4);
                        }
                        break;
                    }
                    case 4: {
                        int v39 = b4.b;
                        int v40 = b4.d + v39;
                        int v41 = v39;
                        int v42 = 0;
                        while(v39 < v40) {
                            if(o00.findViewHolder(v39) != null || this.a(v39)) {
                                if(v1 == 0) {
                                    this.d(this.obtainUpdateOp(4, v41, v42, b4.c));
                                    v41 = v39;
                                    v42 = 0;
                                }
                                v1 = 1;
                            }
                            else {
                                if(v1 == 1) {
                                    this.h(this.obtainUpdateOp(4, v41, v42, b4.c));
                                    v41 = v39;
                                    v42 = 0;
                                }
                                v1 = 0;
                            }
                            ++v42;
                            ++v39;
                        }
                        if(v42 != b4.d) {
                            Object object0 = b4.c;
                            this.recycleUpdateOp(b4);
                            b4 = this.obtainUpdateOp(4, v41, v42, object0);
                        }
                        if(v1 == 0) {
                            this.d(b4);
                        }
                        else {
                            this.h(b4);
                        }
                        break;
                    }
                    case 8: {
                        this.h(b4);
                    }
                }
            }
            ++v31;
        }
        arrayList0.clear();
    }

    public final void j(ArrayList arrayList0) {
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            this.recycleUpdateOp(((b)arrayList0.get(v1)));
        }
        arrayList0.clear();
    }

    public final int k(int v, int v1) {
        int v7;
        int v6;
        ArrayList arrayList0 = this.c;
        for(int v2 = arrayList0.size() - 1; v2 >= 0; --v2) {
            b b0 = (b)arrayList0.get(v2);
            int v3 = b0.a;
            if(v3 == 8) {
                int v4 = b0.b;
                int v5 = b0.d;
                if(v4 < v5) {
                    v6 = v4;
                    v7 = v5;
                }
                else {
                    v7 = v4;
                    v6 = v5;
                }
                if(v < v6 || v > v7) {
                    if(v < v4) {
                        if(v1 == 1) {
                            b0.b = v4 + 1;
                            b0.d = v5 + 1;
                        }
                        else if(v1 == 2) {
                            b0.b = v4 - 1;
                            b0.d = v5 - 1;
                        }
                    }
                }
                else if(v6 == v4) {
                    if(v1 == 1) {
                        b0.d = v5 + 1;
                    }
                    else if(v1 == 2) {
                        b0.d = v5 - 1;
                    }
                    ++v;
                }
                else {
                    if(v1 == 1) {
                        b0.b = v4 + 1;
                    }
                    else if(v1 == 2) {
                        b0.b = v4 - 1;
                    }
                    --v;
                }
            }
            else {
                int v8 = b0.b;
                if(v8 > v) {
                    if(v1 == 1) {
                        b0.b = v8 + 1;
                    }
                    else if(v1 == 2) {
                        b0.b = v8 - 1;
                    }
                }
                else if(v3 == 1) {
                    v -= b0.d;
                }
                else if(v3 == 2) {
                    v += b0.d;
                }
            }
        }
        for(int v9 = arrayList0.size() - 1; v9 >= 0; --v9) {
            b b1 = (b)arrayList0.get(v9);
            if(b1.a != 8) {
                if(b1.d <= 0) {
                    arrayList0.remove(v9);
                    this.recycleUpdateOp(b1);
                }
            }
            else if(b1.d == b1.b || b1.d < 0) {
                arrayList0.remove(v9);
                this.recycleUpdateOp(b1);
            }
        }
        return v;
    }

    @Override  // androidx.recyclerview.widget.D0
    public b obtainUpdateOp(int v, int v1, int v2, Object object0) {
        b b0 = (b)this.a.acquire();
        if(b0 == null) {
            b0 = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
            b0.a = v;
            b0.b = v1;
            b0.d = v2;
            b0.c = object0;
            return b0;
        }
        b0.a = v;
        b0.b = v1;
        b0.d = v2;
        b0.c = object0;
        return b0;
    }

    @Override  // androidx.recyclerview.widget.D0
    public void recycleUpdateOp(b b0) {
        b0.c = null;
        this.a.release(b0);
    }
}

