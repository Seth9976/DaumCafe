package M5;

import java.util.List;
import net.daum.android.cafe.widget.errorlayout.d;

public final class b0 extends k1 {
    public final List a;
    public final d1 b;
    public final J0 c;
    public final f1 d;
    public final List e;

    public b0(List list0, d1 d10, J0 j00, f1 f10, List list1) {
        super();
        this.a = list0;
        this.b = d10;
        this.c = j00;
        this.d = f10;
        this.e = list1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof k1) {
            List list0 = this.a;
            if(list0 != null) {
                if(list0.equals(((k1)object0).getThreads())) {
                label_8:
                    d1 d10 = this.b;
                    if(d10 != null) {
                        if(d10.equals(((k1)object0).getException())) {
                        label_13:
                            J0 j00 = this.c;
                            if(j00 != null) {
                                if(j00.equals(((k1)object0).getAppExitInfo())) {
                                label_18:
                                    f1 f10 = ((k1)object0).getSignal();
                                    if(this.d.equals(f10)) {
                                        List list1 = ((k1)object0).getBinaries();
                                        return this.e.equals(list1);
                                    }
                                }
                            }
                            else if(((k1)object0).getAppExitInfo() == null) {
                                goto label_18;
                            }
                        }
                    }
                    else if(((k1)object0).getException() == null) {
                        goto label_13;
                    }
                }
            }
            else if(((k1)object0).getThreads() == null) {
                goto label_8;
            }
            return false;
        }
        return false;
    }

    @Override  // M5.k1
    public J0 getAppExitInfo() {
        return this.c;
    }

    @Override  // M5.k1
    public List getBinaries() {
        return this.e;
    }

    @Override  // M5.k1
    public d1 getException() {
        return this.b;
    }

    @Override  // M5.k1
    public f1 getSignal() {
        return this.d;
    }

    @Override  // M5.k1
    public List getThreads() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        J0 j00 = this.c;
        if(j00 != null) {
            v = j00.hashCode();
        }
        return ((v ^ ((v1 ^ 1000003) * 1000003 ^ v2) * 1000003) * 1000003 ^ this.d.hashCode()) * 1000003 ^ this.e.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Execution{threads=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", exception=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", appExitInfo=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", signal=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", binaries=");
        return d.d(stringBuilder0, this.e, "}");
    }
}

