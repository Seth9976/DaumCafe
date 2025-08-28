package androidx.constraintlayout.widget;

import B.e;
import android.content.Context;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.Writer;
import java.util.HashMap;

public final class q {
    public final int a;
    public Object b;
    public Object c;
    public int d;
    public Object e;

    public q(int v) {
        this.a = v;
        super();
    }

    public q(int v, DataOutputStream dataOutputStream0) {
        this.a = 2;
        super();
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        this.b = byteArrayOutputStream0;
        this.c = new DataOutputStream(byteArrayOutputStream0);
        this.d = v;
        this.e = dataOutputStream0;
    }

    public String a(int v) {
        String s1;
        String s;
        if(this.a != 0) {
            HashMap hashMap0 = (HashMap)this.e;
            if(hashMap0.containsKey(v)) {
                return j0.r(new StringBuilder("@+id/"), ((String)hashMap0.get(v)), "");
            }
            if(v == 0) {
                return "parent";
            }
            try {
                if(v == -1) {
                    int v1 = this.d + 1;
                    this.d = v1;
                    s = "unknown" + v1;
                }
                else {
                    s = ((Context)this.c).getResources().getResourceEntryName(v);
                }
            }
            catch(Exception unused_ex) {
                int v2 = this.d + 1;
                this.d = v2;
                s = "unknown" + v2;
            }
            hashMap0.put(v, s);
            return "@+id/" + s + "";
        }
        HashMap hashMap1 = (HashMap)this.e;
        if(hashMap1.containsKey(v)) {
            return j0.r(new StringBuilder("\'"), ((String)hashMap1.get(v)), "\'");
        }
        if(v == 0) {
            return "\'parent\'";
        }
        try {
            if(v == -1) {
                int v3 = this.d + 1;
                this.d = v3;
                s1 = "unknown" + v3;
            }
            else {
                s1 = ((Context)this.c).getResources().getResourceEntryName(v);
            }
        }
        catch(Exception unused_ex) {
            int v4 = this.d + 1;
            this.d = v4;
            s1 = "unknown" + v4;
        }
        hashMap1.put(v, s1);
        return "\'" + s1 + "\'";
    }

    public void b(int v, String s) {
        if(v != -5) {
            Writer writer0 = (Writer)this.b;
            if(v == -2) {
                writer0.write("\n       " + s + "=\"wrap_content\"");
                return;
            }
            if(v == -1) {
                writer0.write("\n       " + s + "=\"match_parent\"");
                return;
            }
            writer0.write("\n       " + s + "=\"" + v + "dp\"");
        }
    }

    public void c(String s, boolean z, boolean z1) {
        if(z != z1) {
            ((Writer)this.b).write("\n       " + s + "=\"" + z + "dp\"");
        }
    }

    public void d(int v, int v1, String s, String s1) {
        if(v == -1) {
            return;
        }
        Writer writer0 = (Writer)this.b;
        writer0.write("       " + s);
        writer0.write(":[");
        writer0.write(this.a(v));
        writer0.write(" , ");
        writer0.write(s1);
        if(v1 != 0) {
            writer0.write(" , " + v1);
        }
        writer0.write("],\n");
    }

    public void e(int v, int v1, String s) {
        if(v != v1) {
            ((Writer)this.b).write("\n       " + s + "=\"" + v + "dp\"");
        }
    }

    public void f(String s, int v, int v1, int v2, int v3, float f) {
        Writer writer0 = (Writer)this.b;
        if(v == 0) {
            if(v3 == -1 && v2 == -1) {
                switch(v1) {
                    case 1: {
                        writer0.write("       " + s + ": \'???????????\',\n");
                        return;
                    }
                    case 2: {
                        writer0.write("       " + s + ": \'" + f + "%\',\n");
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
            switch(v1) {
                case 0: {
                    StringBuilder stringBuilder0 = a.v("       ", v2, s, ": {\'spread\' ,", ", ");
                    stringBuilder0.append(v3);
                    stringBuilder0.append("}\n");
                    writer0.write(stringBuilder0.toString());
                    return;
                }
                case 1: {
                    StringBuilder stringBuilder1 = a.v("       ", v2, s, ": {\'wrap\' ,", ", ");
                    stringBuilder1.append(v3);
                    stringBuilder1.append("}\n");
                    writer0.write(stringBuilder1.toString());
                    return;
                }
                case 2: {
                    writer0.write("       " + s + ": {\'" + f + "\'% ," + v2 + ", " + v3 + "}\n");
                    return;
                }
                default: {
                    return;
                }
            }
        }
        switch(v) {
            case -2: {
                writer0.write("       " + s + ": \'wrap\'\n");
                return;
            }
            case -1: {
                writer0.write("       " + s + ": \'parent\'\n");
                return;
            }
            default: {
                writer0.write("       " + s + ": " + v + ",\n");
            }
        }
    }

    public void g(String s, int v, String[] arr_s, int v1) {
        if(v != v1) {
            String s1 = j0.r(e.y("\n       ", s, "=\""), arr_s[v], "\"");
            ((Writer)this.b).write(s1);
        }
    }

    public void h(int v, String s) {
        if(this.a != 0) {
            if(v != -1 && v != 0) {
                ((Writer)this.b).write("\n       " + s + "=\"" + v + "\"\n");
            }
            return;
        }
        if(v != -1 && v != 0) {
            Writer writer0 = (Writer)this.b;
            writer0.write("       " + s);
            writer0.write(":");
            writer0.write(", " + v);
            writer0.write("\n");
        }
    }

    public void i(String s, float f) {
        if(f == -1.0f) {
            return;
        }
        Writer writer0 = (Writer)this.b;
        writer0.write("       " + s);
        writer0.write(": " + f);
        writer0.write(",\n");
    }

    public void j(String s, float f, float f1) {
        if(f == f1) {
            return;
        }
        Writer writer0 = (Writer)this.b;
        writer0.write("\n       " + s);
        writer0.write("=\"" + f + "\"");
    }

    public void k(String s, String s1) {
        if(this.a != 0) {
            if(s1 != null && !s1.equals(null)) {
                Writer writer0 = (Writer)this.b;
                writer0.write("\n       " + s);
                writer0.write("=\"" + s1 + "\"");
            }
            return;
        }
        if(s1 != null) {
            Writer writer1 = (Writer)this.b;
            writer1.write("       " + s);
            writer1.write(":");
            writer1.write(", " + s1);
            writer1.write("\n");
        }
    }

    public void l(String s, float f) {
        if(f == 0.5f) {
            return;
        }
        Writer writer0 = (Writer)this.b;
        writer0.write("       " + s);
        writer0.write(": " + f);
        writer0.write(",\n");
    }

    public void m(int v, String s) {
        if(v == -1) {
            return;
        }
        Writer writer0 = (Writer)this.b;
        writer0.write("\n       " + s);
        writer0.write("=\"" + this.a(v) + "\"");
    }
}

