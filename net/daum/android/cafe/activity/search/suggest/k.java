package net.daum.android.cafe.activity.search.suggest;

import B.e;
import Ib.G2;
import android.text.Html;
import android.text.Spanned;
import androidx.compose.animation.j0;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.daum.android.cafe.model.cafesearch.HighLight;

public final class k extends z1 {
    public final G2 b;
    public final l c;

    public k(l l0, G2 g20) {
        this.c = l0;
        super(g20.getRoot());
        this.b = g20;
    }

    public void render(String s) {
        String s1;
        Matcher matcher0 = Pattern.compile(this.c.c.replace("\\", "\\\\").toLowerCase()).matcher(s.replace("\\", "\\\\").toLowerCase());
        ArrayList arrayList0 = new ArrayList();
        while(matcher0.find()) {
            arrayList0.add(new HighLight(matcher0.start(), matcher0.end()));
        }
        if(arrayList0.size() > 0) {
            int v = 0;
            int v1 = ((HighLight)arrayList0.get(0)).getStart();
            if(v1 - 1 < 0) {
                s1 = "";
            }
            else {
                s1 = s.substring(0, v1 - 1);
                v = v1 - 1;
            }
            for(Object object0: arrayList0) {
                StringBuilder stringBuilder0 = j0.s(s1);
                stringBuilder0.append(s.substring(v, ((HighLight)object0).getStart()));
                StringBuilder stringBuilder1 = e.x(stringBuilder0.toString(), "<font color=\"#ed3e49\">");
                stringBuilder1.append(s.substring(((HighLight)object0).getStart(), ((HighLight)object0).getEnd()));
                stringBuilder1.append("</font>");
                s1 = stringBuilder1.toString();
                v = ((HighLight)object0).getEnd();
            }
            if(v < s.length()) {
                StringBuilder stringBuilder2 = j0.s(s1);
                stringBuilder2.append(s.substring(v));
                s1 = stringBuilder2.toString();
            }
        }
        else {
            s1 = s;
        }
        Spanned spanned0 = Html.fromHtml(s1);
        this.b.tvKeyword.setText(spanned0);
        j j0 = new j(0, this, s);
        this.itemView.setOnClickListener(j0);
    }
}

