package b0;

import Z7.B;
import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public final class p {
    public static final int $stable = 8;
    public final Layout a;
    public final ArrayList b;
    public final ArrayList c;
    public final boolean[] d;
    public char[] e;
    public final int f;

    public p(Layout layout0) {
        super();
        this.a = layout0;
        ArrayList arrayList0 = new ArrayList();
        int v1 = 0;
        do {
            int v2 = T.indexOf$default(this.a.getText(), '\n', v1, false, 4, null);
            v1 = v2 >= 0 ? v2 + 1 : this.a.getText().length();
            arrayList0.add(v1);
        }
        while(v1 < this.a.getText().length());
        this.b = arrayList0;
        int v3 = arrayList0.size();
        ArrayList arrayList1 = new ArrayList(v3);
        for(int v = 0; v < v3; ++v) {
            arrayList1.add(null);
        }
        this.c = arrayList1;
        this.d = new boolean[this.b.size()];
        this.f = this.b.size();
    }

    public final float a(int v, boolean z) {
        int v1 = B.coerceAtMost(v, this.a.getLineEnd(this.a.getLineForOffset(v)));
        return z ? this.a.getPrimaryHorizontal(v1) : this.a.getSecondaryHorizontal(v1);
    }

    public final Bidi analyzeBidi(int v) {
        Bidi bidi0;
        boolean[] arr_z = this.d;
        ArrayList arrayList0 = this.c;
        if(arr_z[v]) {
            return (Bidi)arrayList0.get(v);
        }
        int v1 = v == 0 ? 0 : ((Number)this.b.get(v - 1)).intValue();
        int v2 = ((Number)this.b.get(v)).intValue();
        int v3 = v2 - v1;
        char[] arr_c = this.e != null && this.e.length >= v3 ? this.e : new char[v3];
        TextUtils.getChars(this.a.getText(), v1, v2, arr_c, 0);
        if(Bidi.requiresBidi(arr_c, 0, v3)) {
            bidi0 = new Bidi(arr_c, 0, null, 0, v3, ((int)this.isRtlParagraph(v)));
            if(bidi0.getRunCount() == 1) {
                bidi0 = null;
            }
        }
        else {
            bidi0 = null;
        }
        arrayList0.set(v, bidi0);
        arr_z[v] = true;
        if(bidi0 != null) {
            arr_c = arr_c == this.e ? null : this.e;
        }
        this.e = arr_c;
        return bidi0;
    }

    public final int b(int v, int v1) {
        while(v > v1 && this.isLineEndSpace(this.a.getText().charAt(v - 1))) {
            --v;
        }
        return v;
    }

    public final float getHorizontalPosition(int v, boolean z, boolean z1) {
        int v1 = v;
        if(!z1) {
            return this.a(v, z);
        }
        Layout layout0 = this.a;
        int v2 = n.getLineForOffset(layout0, v1, true);
        int v3 = layout0.getLineStart(v2);
        int v4 = layout0.getLineEnd(v2);
        if(v1 != v3 && v1 != v4) {
            return this.a(v, z);
        }
        if(v1 != 0 && v1 != layout0.getText().length()) {
            int v5 = this.getParagraphForOffset(v1, true);
            boolean z2 = this.isRtlParagraph(v5);
            int v6 = this.b(v4, v3);
            int v7 = this.getParagraphStart(v5);
            Bidi bidi0 = this.analyzeBidi(v5);
            Bidi bidi1 = bidi0 == null ? null : bidi0.createLineBidi(v3 - v7, v6 - v7);
            if(bidi1 != null && bidi1.getRunCount() != 1) {
                int v8 = bidi1.getRunCount();
                o[] arr_o = new o[v8];
                for(int v9 = 0; v9 < v8; ++v9) {
                    arr_o[v9] = new o(bidi1.getRunStart(v9) + v3, bidi1.getRunLimit(v9) + v3, bidi1.getRunLevel(v9) % 2 == 1);
                }
                int v10 = bidi1.getRunCount();
                byte[] arr_b = new byte[v10];
                for(int v11 = 0; v11 < v10; ++v11) {
                    arr_b[v11] = (byte)bidi1.getRunLevel(v11);
                }
                Bidi.reorderVisually(arr_b, 0, arr_o, 0, v8);
                int v12 = -1;
                if(v1 == v3) {
                    for(int v13 = 0; v13 < v8; ++v13) {
                        if(arr_o[v13].getStart() == v1) {
                            v12 = v13;
                            break;
                        }
                    }
                    if(z || z2 == arr_o[v12].isRtl()) {
                        z2 = !z2;
                    }
                    if(v12 == 0 && z2) {
                        return layout0.getLineLeft(v2);
                    }
                    if(v12 == b0.getLastIndex(arr_o) && !z2) {
                        return layout0.getLineRight(v2);
                    }
                    return z2 ? layout0.getPrimaryHorizontal(arr_o[v12 - 1].getStart()) : layout0.getPrimaryHorizontal(arr_o[v12 + 1].getStart());
                }
                if(v1 > v6) {
                    v1 = this.b(v1, v3);
                }
                for(int v14 = 0; v14 < v8; ++v14) {
                    if(arr_o[v14].getEnd() == v1) {
                        v12 = v14;
                        break;
                    }
                }
                if(!z && z2 != arr_o[v12].isRtl()) {
                    z2 = !z2;
                }
                if(v12 == 0 && z2) {
                    return layout0.getLineLeft(v2);
                }
                if(v12 == b0.getLastIndex(arr_o) && !z2) {
                    return layout0.getLineRight(v2);
                }
                return z2 ? layout0.getPrimaryHorizontal(arr_o[v12 - 1].getEnd()) : layout0.getPrimaryHorizontal(arr_o[v12 + 1].getEnd());
            }
            if(z || z2 == layout0.isRtlCharAt(v3)) {
                z2 = !z2;
            }
            if(v1 == v3) {
                return z2 ? layout0.getLineLeft(v2) : layout0.getLineRight(v2);
            }
            return z2 ? layout0.getLineRight(v2) : layout0.getLineLeft(v2);
        }
        return this.a(v, z);
    }

    public final Layout getLayout() {
        return this.a;
    }

    public final o[] getLineBidiRuns$ui_text_release(int v) {
        Layout layout0 = this.a;
        int v1 = layout0.getLineStart(v);
        int v2 = layout0.getLineEnd(v);
        int v3 = p.getParagraphForOffset$default(this, v1, false, 2, null);
        int v4 = this.getParagraphStart(v3);
        Bidi bidi0 = this.analyzeBidi(v3);
        if(bidi0 != null) {
            Bidi bidi1 = bidi0.createLineBidi(v1 - v4, v2 - v4);
            if(bidi1 != null) {
                int v5 = bidi1.getRunCount();
                o[] arr_o = new o[v5];
                for(int v6 = 0; v6 < v5; ++v6) {
                    arr_o[v6] = new o(bidi1.getRunStart(v6) + v1, bidi1.getRunLimit(v6) + v1, bidi1.getRunLevel(v6) % 2 == 1);
                }
                return arr_o;
            }
        }
        return new o[]{new o(v1, v2, layout0.isRtlCharAt(v1))};
    }

    public final int getLineVisibleEnd(int v) {
        return this.b(this.a.getLineEnd(v), this.a.getLineStart(v));
    }

    public final int getParagraphCount() {
        return this.f;
    }

    public final int getParagraphEnd(int v) {
        return ((Number)this.b.get(v)).intValue();
    }

    public final int getParagraphForOffset(int v, boolean z) {
        int v1 = h0.binarySearch$default(this.b, v, 0, 0, 6, null);
        int v2 = v1 >= 0 ? v1 + 1 : -(v1 + 1);
        return !z || v2 <= 0 || v != ((Number)this.b.get(v2 - 1)).intValue() ? v2 : v2 - 1;
    }

    public static int getParagraphForOffset$default(p p0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        return p0.getParagraphForOffset(v, z);
    }

    public final int getParagraphStart(int v) {
        return v == 0 ? 0 : ((Number)this.b.get(v - 1)).intValue();
    }

    public final boolean isLineEndSpace(char c) {
        return c == 10 || c == 0x20 || c == 5760 || A.compare(c, 0x2000) >= 0 && A.compare(c, 0x200A) <= 0 && c != 0x2007 || (c == 0x205F || c == 0x3000);
    }

    public final boolean isRtlParagraph(int v) {
        int v1 = this.getParagraphStart(v);
        int v2 = this.a.getLineForOffset(v1);
        return this.a.getParagraphDirection(v2) == -1;
    }
}

