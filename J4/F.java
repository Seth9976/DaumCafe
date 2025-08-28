package j4;

import B.e;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class f {
    public static final Pattern a;
    public static final Pattern b;
    public static final Pattern c;
    public static final HashMap d;

    static {
        f.a = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
        f.b = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
        f.c = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");
        HashMap hashMap0 = new HashMap();
        f.d = hashMap0;
        e.z(0xFFF0F8FF, hashMap0, "aliceblue", 0xFFFAEBD7, "antiquewhite");
        hashMap0.put("aqua", 0xFF00FFFF);
        hashMap0.put("aquamarine", 0xFF7FFFD4);
        e.z(0xFFF0FFFF, hashMap0, "azure", 0xFFF5F5DC, "beige");
        e.z(-6972, hashMap0, "bisque", 0xFF000000, "black");
        e.z(-5171, hashMap0, "blanchedalmond", 0xFF0000FF, "blue");
        e.z(-7722014, hashMap0, "blueviolet", 0xFFA52A2A, "brown");
        e.z(-2180985, hashMap0, "burlywood", 0xFF5F9EA0, "cadetblue");
        e.z(0xFF7FFF00, hashMap0, "chartreuse", 0xFFD2691E, "chocolate");
        e.z(0xFFFF7F50, hashMap0, "coral", -10185235, "cornflowerblue");
        e.z(0xFFFFF8DC, hashMap0, "cornsilk", 0xFFDC143C, "crimson");
        hashMap0.put("cyan", 0xFF00FFFF);
        hashMap0.put("darkblue", 0xFF00008B);
        e.z(0xFF008B8B, hashMap0, "darkcyan", 0xFFB8860B, "darkgoldenrod");
        hashMap0.put("darkgray", 0xFFA9A9A9);
        hashMap0.put("darkgreen", 0xFF006400);
        hashMap0.put("darkgrey", 0xFFA9A9A9);
        hashMap0.put("darkkhaki", 0xFFBDB76B);
        e.z(0xFF8B008B, hashMap0, "darkmagenta", 0xFF556B2F, "darkolivegreen");
        e.z(0xFFFF8C00, hashMap0, "darkorange", -6737204, "darkorchid");
        e.z(0xFF8B0000, hashMap0, "darkred", -1468806, "darksalmon");
        e.z(0xFF8FBC8F, hashMap0, "darkseagreen", -12042869, "darkslateblue");
        hashMap0.put("darkslategray", 0xFF2F4F4F);
        hashMap0.put("darkslategrey", 0xFF2F4F4F);
        hashMap0.put("darkturquoise", 0xFF00CED1);
        hashMap0.put("darkviolet", 0xFF9400D3);
        e.z(-60269, hashMap0, "deeppink", 0xFF00BFFF, "deepskyblue");
        hashMap0.put("dimgray", 0xFF696969);
        hashMap0.put("dimgrey", 0xFF696969);
        hashMap0.put("dodgerblue", 0xFF1E90FF);
        hashMap0.put("firebrick", -5103070);
        e.z(0xFFFFFAF0, hashMap0, "floralwhite", 0xFF228B22, "forestgreen");
        hashMap0.put("fuchsia", 0xFFFF00FF);
        hashMap0.put("gainsboro", -2302756);
        e.z(0xFFF8F8FF, hashMap0, "ghostwhite", 0xFFFFD700, "gold");
        hashMap0.put("goldenrod", 0xFFDAA520);
        hashMap0.put("gray", 0xFF808080);
        e.z(0xFF008000, hashMap0, "green", 0xFFADFF2F, "greenyellow");
        hashMap0.put("grey", 0xFF808080);
        hashMap0.put("honeydew", 0xFFF0FFF0);
        e.z(0xFFFF69B4, hashMap0, "hotpink", 0xFFCD5C5C, "indianred");
        e.z(0xFF4B0082, hashMap0, "indigo", -16, "ivory");
        e.z(0xFFF0E68C, hashMap0, "khaki", 0xFFE6E6FA, "lavender");
        e.z(0xFFFFF0F5, hashMap0, "lavenderblush", 0xFF7CFC00, "lawngreen");
        e.z(0xFFFFFACD, hashMap0, "lemonchiffon", 0xFFADD8E6, "lightblue");
        e.z(0xFFF08080, hashMap0, "lightcoral", 0xFFE0FFFF, "lightcyan");
        hashMap0.put("lightgoldenrodyellow", -329006);
        hashMap0.put("lightgray", 0xFFD3D3D3);
        hashMap0.put("lightgreen", 0xFF90EE90);
        hashMap0.put("lightgrey", 0xFFD3D3D3);
        e.z(0xFFFFB6C1, hashMap0, "lightpink", 0xFFFFA07A, "lightsalmon");
        e.z(0xFF20B2AA, hashMap0, "lightseagreen", 0xFF87CEFA, "lightskyblue");
        hashMap0.put("lightslategray", 0xFF778899);
        hashMap0.put("lightslategrey", 0xFF778899);
        hashMap0.put("lightsteelblue", 0xFFB0C4DE);
        hashMap0.put("lightyellow", 0xFFFFFFE0);
        e.z(0xFF00FF00, hashMap0, "lime", 0xFF32CD32, "limegreen");
        hashMap0.put("linen", 0xFFFAF0E6);
        hashMap0.put("magenta", 0xFFFF00FF);
        e.z(0xFF800000, hashMap0, "maroon", -10039894, "mediumaquamarine");
        e.z(0xFF0000CD, hashMap0, "mediumblue", 0xFFBA55D3, "mediumorchid");
        e.z(0xFF9370DB, hashMap0, "mediumpurple", 0xFF3CB371, "mediumseagreen");
        e.z(0xFF7B68EE, hashMap0, "mediumslateblue", 0xFF00FA9A, "mediumspringgreen");
        e.z(-12004916, hashMap0, "mediumturquoise", -3730043, "mediumvioletred");
        e.z(0xFF191970, hashMap0, "midnightblue", 0xFFF5FFFA, "mintcream");
        e.z(0xFFFFE4E1, hashMap0, "mistyrose", -6987, "moccasin");
        e.z(-8531, hashMap0, "navajowhite", 0xFF000080, "navy");
        e.z(0xFFFDF5E6, hashMap0, "oldlace", 0xFF808000, "olive");
        e.z(0xFF6B8E23, hashMap0, "olivedrab", 0xFFFFA500, "orange");
        e.z(0xFFFF4500, hashMap0, "orangered", 0xFFDA70D6, "orchid");
        e.z(-1120086, hashMap0, "palegoldenrod", 0xFF98FB98, "palegreen");
        e.z(0xFFAFEEEE, hashMap0, "paleturquoise", 0xFFDB7093, "palevioletred");
        e.z(0xFFFFEFD5, hashMap0, "papayawhip", -9543, "peachpuff");
        e.z(-3308225, hashMap0, "peru", 0xFFFFC0CB, "pink");
        e.z(0xFFDDA0DD, hashMap0, "plum", 0xFFB0E0E6, "powderblue");
        e.z(0xFF800080, hashMap0, "purple", -10079335, "rebeccapurple");
        e.z(0xFFFF0000, hashMap0, "red", 0xFFBC8F8F, "rosybrown");
        e.z(0xFF4169E1, hashMap0, "royalblue", -7650029, "saddlebrown");
        e.z(0xFFFA8072, hashMap0, "salmon", 0xFFF4A460, "sandybrown");
        e.z(0xFF2E8B57, hashMap0, "seagreen", 0xFFFFF5EE, "seashell");
        e.z(0xFFA0522D, hashMap0, "sienna", 0xFFC0C0C0, "silver");
        e.z(0xFF87CEEB, hashMap0, "skyblue", -9807155, "slateblue");
        hashMap0.put("slategray", 0xFF708090);
        hashMap0.put("slategrey", 0xFF708090);
        hashMap0.put("snow", 0xFFFFFAFA);
        hashMap0.put("springgreen", 0xFF00FF7F);
        e.z(0xFF4682B4, hashMap0, "steelblue", 0xFFD2B48C, "tan");
        e.z(0xFF008080, hashMap0, "teal", 0xFFD8BFD8, "thistle");
        e.z(-40121, hashMap0, "tomato", 0, "transparent");
        e.z(0xFF40E0D0, hashMap0, "turquoise", -1146130, "violet");
        e.z(0xFFF5DEB3, hashMap0, "wheat", -1, "white");
        e.z(0xFFF5F5F5, hashMap0, "whitesmoke", 0xFFFFFF00, "yellow");
        hashMap0.put("yellowgreen", 0xFF9ACD32);
    }

    public static int a(String s, boolean z) {
        a.checkArgument(!TextUtils.isEmpty(s));
        String s1 = s.replace(" ", "");
        if(s1.charAt(0) == 35) {
            int v = (int)Long.parseLong(s1.substring(1), 16);
            if(s1.length() == 7) {
                return v | 0xFF000000;
            }
            if(s1.length() != 9) {
                throw new IllegalArgumentException();
            }
            return (v & 0xFF) << 24 | v >>> 8;
        }
        if(s1.startsWith("rgba")) {
            Matcher matcher0 = (z ? f.c : f.b).matcher(s1);
            if(matcher0.matches()) {
                int v1 = z ? ((int)(Float.parseFloat(matcher0.group(4)) * 255.0f)) : Integer.parseInt(matcher0.group(4), 10);
                int v2 = Integer.parseInt(matcher0.group(1), 10);
                int v3 = Integer.parseInt(matcher0.group(2), 10);
                return Integer.parseInt(matcher0.group(3), 10) | (v1 << 24 | v2 << 16 | v3 << 8);
            }
        }
        else if(s1.startsWith("rgb")) {
            Matcher matcher1 = f.a.matcher(s1);
            if(matcher1.matches()) {
                int v4 = Integer.parseInt(matcher1.group(1), 10);
                int v5 = Integer.parseInt(matcher1.group(2), 10);
                return Integer.parseInt(matcher1.group(3), 10) | (v4 << 16 | 0xFF000000 | v5 << 8);
            }
        }
        else {
            String s2 = Y.toLowerInvariant(s1);
            Integer integer0 = (Integer)f.d.get(s2);
            if(integer0 != null) {
                return (int)integer0;
            }
        }
        throw new IllegalArgumentException();
    }

    public static int parseCssColor(String s) {
        return f.a(s, true);
    }

    public static int parseTtmlColor(String s) {
        return f.a(s, false);
    }
}

