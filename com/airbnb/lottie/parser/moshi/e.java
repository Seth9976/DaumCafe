package com.airbnb.lottie.parser.moshi;

import com.squareup.moshi.Z;
import java.util.Map.Entry;

public final class e {
    public int a;
    public int b;
    public int c;
    public Map.Entry d;

    public void a(l l0) {
        l0.d = null;
        l0.b = null;
        l0.c = null;
        l0.j = 1;
        int v = this.a;
        if(v > 0) {
            int v1 = this.c;
            if((v1 & 1) == 0) {
                this.c = v1 + 1;
                this.a = v - 1;
                ++this.b;
            }
        }
        l0.b = (l)this.d;
        this.d = l0;
        int v2 = this.c;
        this.c = v2 + 1;
        int v3 = this.a;
        if(v3 > 0 && (v2 + 1 & 1) == 0) {
            this.c = v2 + 2;
            this.a = v3 - 1;
            ++this.b;
        }
        for(int v4 = 4; (this.c & v4 - 1) == v4 - 1; v4 *= 2) {
            int v5 = this.b;
            if(v5 == 0) {
                l l1 = (l)this.d;
                l l2 = l1.b;
                l l3 = l2.b;
                l2.b = l3.b;
                this.d = l2;
                l2.c = l3;
                l2.d = l1;
                l2.j = l1.j + 1;
                l3.b = l2;
                l1.b = l2;
            }
            else {
                switch(v5) {
                    case 1: {
                        l l4 = (l)this.d;
                        this.d = l4.b;
                        l4.b.d = l4;
                        l4.b.j = l4.j + 1;
                        l4.b = l4.b;
                        this.b = 0;
                        break;
                    }
                    case 2: {
                        this.b = 0;
                    }
                }
            }
        }
    }

    public void b(Z z0) {
        z0.d = null;
        z0.b = null;
        z0.c = null;
        z0.j = 1;
        int v = this.a;
        if(v > 0) {
            int v1 = this.c;
            if((v1 & 1) == 0) {
                this.c = v1 + 1;
                this.a = v - 1;
                ++this.b;
            }
        }
        z0.b = (Z)this.d;
        this.d = z0;
        int v2 = this.c;
        this.c = v2 + 1;
        int v3 = this.a;
        if(v3 > 0 && (v2 + 1 & 1) == 0) {
            this.c = v2 + 2;
            this.a = v3 - 1;
            ++this.b;
        }
        for(int v4 = 4; (this.c & v4 - 1) == v4 - 1; v4 *= 2) {
            int v5 = this.b;
            if(v5 == 0) {
                Z z1 = (Z)this.d;
                Z z2 = z1.b;
                Z z3 = z2.b;
                z2.b = z3.b;
                this.d = z2;
                z2.c = z3;
                z2.d = z1;
                z2.j = z1.j + 1;
                z3.b = z2;
                z1.b = z2;
            }
            else {
                switch(v5) {
                    case 1: {
                        Z z4 = (Z)this.d;
                        this.d = z4.b;
                        z4.b.d = z4;
                        z4.b.j = z4.j + 1;
                        z4.b = z4.b;
                        this.b = 0;
                        break;
                    }
                    case 2: {
                        this.b = 0;
                    }
                }
            }
        }
    }
}

