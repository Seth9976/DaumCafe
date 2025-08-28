package aa;

import kotlin.jvm.internal.A;
import kotlin.text.N;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.util.z;

public final class e implements c {
    public static final int $stable = 8;
    public final f a;
    public final RetrofitManager b;
    public final b c;

    public e(f f0, RetrofitManager retrofitManager0, b b0) {
        A.checkNotNullParameter(f0, "createCafeView");
        A.checkNotNullParameter(retrofitManager0, "retrofitManager");
        A.checkNotNullParameter(b0, "createCafeApi");
        super();
        this.a = f0;
        this.b = retrofitManager0;
        this.c = b0;
        retrofitManager0.subscribe(b0.checkProvisionAgree(), new d(this, 2), new d(this, 3));
    }

    @Override  // aa.c
    public void requestCreate(String s, String s1, String s2, boolean z, boolean z1) {
        A.checkNotNullParameter(s, "cafeName");
        A.checkNotNullParameter(s1, "cafeAddress");
        A.checkNotNullParameter(s2, "cafeJoinType");
        boolean z2 = z.isEmpty(s);
        f f0 = this.a;
        boolean z3 = false;
        if(z2) {
            ((w)f0).onCafeNameEmpty();
        }
        else if(z.hasNotAcceptedCharacter(s1)) {
            ((w)f0).onAddressNotValid();
        }
        else if(N.endsWith$default(s1, ".", false, 2, null)) {
            ((w)f0).onAddressNotValid();
            ((w)f0).showCafeAddressLastDotIsInvalid();
        }
        else {
            int v = s1.length() - 1;
            int v1 = 0;
            boolean z4 = false;
            while(v1 <= v) {
                boolean z5 = A.compare(s1.charAt((z4 ? v : v1)), 0x20) <= 0;
                if(z4) {
                    if(!z5) {
                        break;
                    }
                    --v;
                }
                else if(z5) {
                    ++v1;
                }
                else {
                    z4 = true;
                }
            }
            if(z.isEmpty(s1.subSequence(v1, v + 1).toString())) {
                ((w)f0).onCafeAddressEmpty();
            }
            else if(!z1) {
                ((w)f0).onNotAcceptPrivateDuty();
            }
            else if(z) {
                z3 = true;
            }
            else {
                ((w)f0).onNotAcceptProvision();
            }
        }
        if(!z3) {
            ((w)f0).scrollToFocus();
        }
        if(z3) {
            ((w)f0).showProgress();
            v7.N n0 = this.c.createCafe(s1, s, s2);
            d d0 = new d(this, 0);
            d d1 = new d(this, 1);
            this.b.subscribe(n0, d0, d1);
        }
    }
}

