package c4;

import W3.b;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import j4.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public final class d {
    public static final String ANONYMOUS_REGION_ID = "";
    public static final String ATTR_ID = "id";
    public static final String ATTR_TTS_BACKGROUND_COLOR = "backgroundColor";
    public static final String ATTR_TTS_COLOR = "color";
    public static final String ATTR_TTS_DISPLAY_ALIGN = "displayAlign";
    public static final String ATTR_TTS_EXTENT = "extent";
    public static final String ATTR_TTS_FONT_FAMILY = "fontFamily";
    public static final String ATTR_TTS_FONT_SIZE = "fontSize";
    public static final String ATTR_TTS_FONT_STYLE = "fontStyle";
    public static final String ATTR_TTS_FONT_WEIGHT = "fontWeight";
    public static final String ATTR_TTS_ORIGIN = "origin";
    public static final String ATTR_TTS_TEXT_ALIGN = "textAlign";
    public static final String ATTR_TTS_TEXT_DECORATION = "textDecoration";
    public static final String BOLD = "bold";
    public static final String CENTER = "center";
    public static final String END = "end";
    public static final String ITALIC = "italic";
    public static final String LEFT = "left";
    public static final String LINETHROUGH = "linethrough";
    public static final String NO_LINETHROUGH = "nolinethrough";
    public static final String NO_UNDERLINE = "nounderline";
    public static final String RIGHT = "right";
    public static final String START = "start";
    public static final String TAG_BODY = "body";
    public static final String TAG_BR = "br";
    public static final String TAG_DATA = "data";
    public static final String TAG_DIV = "div";
    public static final String TAG_HEAD = "head";
    public static final String TAG_IMAGE = "image";
    public static final String TAG_INFORMATION = "information";
    public static final String TAG_LAYOUT = "layout";
    public static final String TAG_METADATA = "metadata";
    public static final String TAG_P = "p";
    public static final String TAG_REGION = "region";
    public static final String TAG_SPAN = "span";
    public static final String TAG_STYLE = "style";
    public static final String TAG_STYLING = "styling";
    public static final String TAG_TT = "tt";
    public static final String UNDERLINE = "underline";
    public final String[] a;
    public final HashMap b;
    public final HashMap c;
    public ArrayList d;
    public final long endTimeUs;
    public final String imageId;
    public final boolean isTextNode;
    public final String regionId;
    public final long startTimeUs;
    public final g style;
    public final String tag;
    public final String text;

    public d(String s, String s1, long v, long v1, g g0, String[] arr_s, String s2, String s3) {
        super();
        this.tag = s;
        this.text = s1;
        this.imageId = s3;
        this.style = g0;
        this.a = arr_s;
        this.isTextNode = s1 != null;
        this.startTimeUs = v;
        this.endTimeUs = v1;
        this.regionId = (String)a.checkNotNull(s2);
        this.b = new HashMap();
        this.c = new HashMap();
    }

    public final void a(TreeSet treeSet0, boolean z) {
        boolean z1 = "p".equals(this.tag);
        if(z || z1 || "div".equals(this.tag) && this.imageId != null) {
            long v = this.startTimeUs;
            if(v != 0x8000000000000001L) {
                treeSet0.add(v);
            }
            long v1 = this.endTimeUs;
            if(v1 != 0x8000000000000001L) {
                treeSet0.add(v1);
            }
        }
        if(this.d == null) {
            return;
        }
        for(int v2 = 0; v2 < this.d.size(); ++v2) {
            ((d)this.d.get(v2)).a(treeSet0, z || z1);
        }
    }

    public void addChild(d d0) {
        if(this.d == null) {
            this.d = new ArrayList();
        }
        this.d.add(d0);
    }

    public static SpannableStringBuilder b(String s, TreeMap treeMap0) {
        if(!treeMap0.containsKey(s)) {
            treeMap0.put(s, new SpannableStringBuilder());
        }
        return (SpannableStringBuilder)treeMap0.get(s);
    }

    public static d buildNode(String s, long v, long v1, g g0, String[] arr_s, String s1, String s2) {
        return new d(s, null, v, v1, g0, arr_s, s1, s2);
    }

    public static d buildTextNode(String s) {
        return new d(null, s.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), 0x8000000000000001L, 0x8000000000000001L, null, null, "", null);
    }

    public final void c(long v, String s, ArrayList arrayList0) {
        if(!"".equals(this.regionId)) {
            s = this.regionId;
        }
        if(this.isActive(v) && "div".equals(this.tag) && this.imageId != null) {
            arrayList0.add(new Pair(s, this.imageId));
            return;
        }
        for(int v1 = 0; v1 < this.getChildCount(); ++v1) {
            this.getChild(v1).c(v, s, arrayList0);
        }
    }

    public final void d(long v, Map map0, TreeMap treeMap0) {
        int v1;
        if(!this.isActive(v)) {
            return;
        }
        Iterator iterator0 = this.c.entrySet().iterator();
        while(true) {
            v1 = 0;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            String s = (String)((Map.Entry)object0).getKey();
            HashMap hashMap0 = this.b;
            if(hashMap0.containsKey(s)) {
                v1 = (int)(((Integer)hashMap0.get(s)));
            }
            int v2 = (int)(((Integer)((Map.Entry)object0).getValue()));
            if(v1 != v2) {
                SpannableStringBuilder spannableStringBuilder0 = (SpannableStringBuilder)treeMap0.get(s);
                g g0 = f.resolveStyle(this.style, this.a, map0);
                if(g0 != null) {
                    f.applyStylesToSpan(spannableStringBuilder0, v1, v2, g0);
                }
            }
        }
        while(v1 < this.getChildCount()) {
            this.getChild(v1).d(v, map0, treeMap0);
            ++v1;
        }
    }

    public final void e(long v, boolean z, String s, TreeMap treeMap0) {
        HashMap hashMap0 = this.b;
        hashMap0.clear();
        HashMap hashMap1 = this.c;
        hashMap1.clear();
        if("metadata".equals(this.tag)) {
            return;
        }
        String s1 = "".equals(this.regionId) ? s : this.regionId;
        if(this.isTextNode && z) {
            d.b(s1, treeMap0).append(this.text);
            return;
        }
        if("br".equals(this.tag) && z) {
            d.b(s1, treeMap0).append('\n');
            return;
        }
        if(this.isActive(v)) {
            for(Object object0: treeMap0.entrySet()) {
                hashMap0.put(((Map.Entry)object0).getKey(), ((SpannableStringBuilder)((Map.Entry)object0).getValue()).length());
            }
            boolean z1 = "p".equals(this.tag);
            for(int v1 = 0; v1 < this.getChildCount(); ++v1) {
                this.getChild(v1).e(v, z || z1, s1, treeMap0);
            }
            if(z1) {
                SpannableStringBuilder spannableStringBuilder0 = d.b(s1, treeMap0);
                int v2;
                for(v2 = spannableStringBuilder0.length() - 1; v2 >= 0 && spannableStringBuilder0.charAt(v2) == 0x20; --v2) {
                }
                if(v2 >= 0 && spannableStringBuilder0.charAt(v2) != 10) {
                    spannableStringBuilder0.append('\n');
                }
            }
            for(Object object1: treeMap0.entrySet()) {
                hashMap1.put(((Map.Entry)object1).getKey(), ((SpannableStringBuilder)((Map.Entry)object1).getValue()).length());
            }
        }
    }

    public d getChild(int v) {
        ArrayList arrayList0 = this.d;
        if(arrayList0 == null) {
            throw new IndexOutOfBoundsException();
        }
        return (d)arrayList0.get(v);
    }

    public int getChildCount() {
        return this.d == null ? 0 : this.d.size();
    }

    public List getCues(long v, Map map0, Map map1, Map map2) {
        ArrayList arrayList0 = new ArrayList();
        this.c(v, this.regionId, arrayList0);
        TreeMap treeMap0 = new TreeMap();
        this.e(v, false, this.regionId, treeMap0);
        this.d(v, map0, treeMap0);
        List list0 = new ArrayList();
        for(Object object0: arrayList0) {
            Pair pair0 = (Pair)object0;
            String s = (String)map2.get(pair0.second);
            if(s != null) {
                byte[] arr_b = Base64.decode(s, 0);
                Bitmap bitmap0 = BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length);
                e e0 = (e)map1.get(pair0.first);
                ((ArrayList)list0).add(new b(bitmap0, e0.position, 0, e0.line, e0.lineAnchor, e0.width, e0.height));
            }
        }
        for(Object object1: treeMap0.entrySet()) {
            e e1 = (e)map1.get(((Map.Entry)object1).getKey());
            SpannableStringBuilder spannableStringBuilder0 = (SpannableStringBuilder)((Map.Entry)object1).getValue();
            int v1 = spannableStringBuilder0.length();
            for(int v2 = 0; v2 < v1; ++v2) {
                if(spannableStringBuilder0.charAt(v2) == 0x20) {
                    int v3;
                    for(v3 = v2 + 1; v3 < spannableStringBuilder0.length() && spannableStringBuilder0.charAt(v3) == 0x20; ++v3) {
                    }
                    int v4 = v3 - (v2 + 1);
                    if(v4 > 0) {
                        spannableStringBuilder0.delete(v2, v2 + v4);
                        v1 -= v4;
                    }
                }
            }
            if(v1 > 0 && spannableStringBuilder0.charAt(0) == 0x20) {
                spannableStringBuilder0.delete(0, 1);
                --v1;
            }
            for(int v5 = 0; v5 < v1 - 1; ++v5) {
                if(spannableStringBuilder0.charAt(v5) == 10 && spannableStringBuilder0.charAt(v5 + 1) == 0x20) {
                    spannableStringBuilder0.delete(v5 + 1, v5 + 2);
                    --v1;
                }
            }
            if(v1 > 0 && spannableStringBuilder0.charAt(v1 - 1) == 0x20) {
                spannableStringBuilder0.delete(v1 - 1, v1);
                --v1;
            }
            for(int v6 = 0; v6 < v1 - 1; ++v6) {
                if(spannableStringBuilder0.charAt(v6) == 0x20 && spannableStringBuilder0.charAt(v6 + 1) == 10) {
                    spannableStringBuilder0.delete(v6, v6 + 1);
                    --v1;
                }
            }
            if(v1 > 0 && spannableStringBuilder0.charAt(v1 - 1) == 10) {
                spannableStringBuilder0.delete(v1 - 1, v1);
            }
            ((ArrayList)list0).add(new b(spannableStringBuilder0, null, e1.line, e1.lineType, e1.lineAnchor, e1.position, 0x80000000, e1.width, e1.textSizeType, e1.textSize));
        }
        return list0;
    }

    public long[] getEventTimesUs() {
        TreeSet treeSet0 = new TreeSet();
        int v = 0;
        this.a(treeSet0, false);
        long[] arr_v = new long[treeSet0.size()];
        for(Object object0: treeSet0) {
            arr_v[v] = (long)(((Long)object0));
            ++v;
        }
        return arr_v;
    }

    public String[] getStyleIds() {
        return this.a;
    }

    // 去混淆评级： 低(40)
    public boolean isActive(long v) {
        return this.startTimeUs == 0x8000000000000001L && this.endTimeUs == 0x8000000000000001L || this.startTimeUs <= v && this.endTimeUs == 0x8000000000000001L || this.startTimeUs == 0x8000000000000001L && v < this.endTimeUs || this.startTimeUs <= v && v < this.endTimeUs;
    }
}

