package U3;

import androidx.compose.animation.j0;
import java.util.Locale;

public final class t {
    public final String[] a;
    public final int[] b;
    public final String[] c;
    public final int d;

    public t(String[] arr_s, int[] arr_v, String[] arr_s1, int v) {
        super();
        this.a = arr_s;
        this.b = arr_v;
        this.c = arr_s1;
        this.d = v;
    }

    public String buildUri(String s, long v, int v1, long v2) {
        int v4;
        String[] arr_s;
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v3 = 0; true; ++v3) {
            arr_s = this.a;
            v4 = this.d;
            if(v3 >= v4) {
                break;
            }
            stringBuilder0.append(arr_s[v3]);
            int v5 = this.b[v3];
            if(v5 == 1) {
                stringBuilder0.append(s);
            }
            else {
                String[] arr_s1 = this.c;
                if(v5 == 2) {
                    stringBuilder0.append(String.format(Locale.US, arr_s1[v3], v));
                }
                else {
                    switch(v5) {
                        case 3: {
                            stringBuilder0.append(String.format(Locale.US, arr_s1[v3], v1));
                            break;
                        }
                        case 4: {
                            stringBuilder0.append(String.format(Locale.US, arr_s1[v3], v2));
                        }
                    }
                }
            }
        }
        stringBuilder0.append(arr_s[v4]);
        return stringBuilder0.toString();
    }

    public static t compile(String s) {
        String s2;
        String[] arr_s = new String[5];
        int[] arr_v = new int[4];
        String[] arr_s1 = new String[4];
        arr_s[0] = "";
        int v = 0;
        int v1 = 0;
        while(v < s.length()) {
            int v2 = s.indexOf("$", v);
            if(v2 == -1) {
                arr_s[v1] = arr_s[v1] + s.substring(v);
                v = s.length();
            }
            else if(v2 != v) {
                arr_s[v1] = arr_s[v1] + s.substring(v, v2);
                v = v2;
            }
            else if(s.startsWith("$$", v)) {
                arr_s[v1] = j0.r(new StringBuilder(), arr_s[v1], "$");
                v += 2;
            }
            else {
                int v3 = s.indexOf("$", v + 1);
                String s1 = s.substring(v + 1, v3);
                if(s1.equals("RepresentationID")) {
                    arr_v[v1] = 1;
                }
                else {
                    int v4 = s1.indexOf("%0");
                    if(v4 == -1) {
                        s2 = "%01d";
                    }
                    else {
                        s2 = s1.substring(v4);
                        s2 = s2.endsWith("d") || s2.endsWith("x") ? s1.substring(v4) : s2 + "d";
                        s1 = s1.substring(0, v4);
                    }
                    s1.getClass();
                    switch(s1) {
                        case "Bandwidth": {
                            arr_v[v1] = 3;
                            break;
                        }
                        case "Number": {
                            arr_v[v1] = 2;
                            break;
                        }
                        case "Time": {
                            arr_v[v1] = 4;
                            break;
                        }
                        default: {
                            throw new IllegalArgumentException("Invalid template: " + s);
                        }
                    }
                    arr_s1[v1] = s2;
                }
                ++v1;
                arr_s[v1] = "";
                v = v3 + 1;
            }
        }
        return new t(arr_s, arr_v, arr_s1, v1);
    }
}

