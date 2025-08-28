package v2;

import com.airbnb.lottie.j;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.parser.moshi.a;
import java.util.Collections;
import r2.d;
import r2.k;
import r2.l;
import r2.m;

public abstract class b {
    public static final a a;
    public static final a b;
    public static final a c;

    static {
        b.a = a.of(new String[]{"s", "a"});
        b.b = a.of(new String[]{"s", "e", "o", "r"});
        b.c = a.of(new String[]{"fc", "sc", "sw", "t", "o"});
    }

    public static k parse(com.airbnb.lottie.parser.moshi.b b0, j j0) {
        d d3;
        r2.b b2;
        r2.b b1;
        r2.a a1;
        r2.a a0;
        b0.beginObject();
        m m0 = null;
        l l0 = null;
        while(b0.hasNext()) {
        alab1:
            switch(b0.selectName(b.a)) {
                case 0: {
                    b0.beginObject();
                    d d0 = null;
                    d d1 = null;
                    d d2 = null;
                    TextRangeUnits textRangeUnits0 = null;
                    while(b0.hasNext()) {
                        switch(b0.selectName(b.b)) {
                            case 0: {
                                d0 = v2.d.b(b0, j0);
                                break;
                            }
                            case 1: {
                                d1 = v2.d.b(b0, j0);
                                break;
                            }
                            case 2: {
                                d2 = v2.d.b(b0, j0);
                                break;
                            }
                            case 3: {
                                int v = b0.nextInt();
                                if(v != 1 && v != 2) {
                                    j0.addWarning("Unsupported text range units: " + v);
                                    textRangeUnits0 = TextRangeUnits.INDEX;
                                }
                                else if(v == 1) {
                                    textRangeUnits0 = TextRangeUnits.PERCENT;
                                }
                                else {
                                    goto label_33;
                                }
                                break;
                            }
                            default: {
                                b0.skipName();
                                b0.skipValue();
                            }
                        }
                        continue;
                    label_33:
                        textRangeUnits0 = TextRangeUnits.INDEX;
                    }
                    b0.endObject();
                    if(d0 == null && d1 != null) {
                        d0 = new d(Collections.singletonList(new x2.a(0)));
                    }
                    l0 = new l(d0, d1, d2, textRangeUnits0);
                    continue;
                }
                case 1: {
                    b0.beginObject();
                    a0 = null;
                    a1 = null;
                    b1 = null;
                    b2 = null;
                    d3 = null;
                    while(true) {
                        if(!b0.hasNext()) {
                            break alab1;
                        }
                        int v1 = b0.selectName(b.c);
                        switch(v1) {
                            case 0: {
                                a0 = v2.d.a(b0, j0);
                                break;
                            }
                            case 1: {
                                a1 = v2.d.a(b0, j0);
                                break;
                            }
                            case 2: {
                                b1 = v2.d.parseFloat(b0, j0);
                                break;
                            }
                            case 3: {
                                b2 = v2.d.parseFloat(b0, j0);
                                break;
                            }
                            default: {
                                if(v1 == 4) {
                                    d3 = v2.d.b(b0, j0);
                                }
                                else {
                                    b0.skipName();
                                    b0.skipValue();
                                }
                                break;
                            }
                        }
                    }
                }
                default: {
                    b0.skipName();
                    b0.skipValue();
                    continue;
                }
            }
            b0.endObject();
            m0 = new m(a0, a1, b1, b2, d3);
        }
        b0.endObject();
        return new k(m0, l0);
    }
}

