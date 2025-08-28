package net.daum.android.cafe.widget.tagview;

import Qd.b;
import Qd.c;
import Qd.d;
import Qd.e;
import Qd.f;
import Rd.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.z0;

public class TagCloudLinkView extends RelativeLayout {
    public final ArrayList b;
    public LayoutInflater c;
    public f d;
    public int e;
    public int f;
    public boolean g;
    public int h;
    public int i;
    public float j;
    public boolean k;
    public int l;
    public float m;
    public int n;
    public static final int o;
    public static final int p;
    public static final int q;

    static {
        TagCloudLinkView.o = Color.parseColor("#00000000");
        TagCloudLinkView.p = Color.parseColor("#444444");
        TagCloudLinkView.q = Color.parseColor("#1a1a1a");
    }

    public TagCloudLinkView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = new ArrayList();
        this.g = false;
        this.a(context0, attributeSet0, 0);
    }

    public TagCloudLinkView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = new ArrayList();
        this.g = false;
        this.a(context0, attributeSet0, v);
    }

    public final void a(Context context0, AttributeSet attributeSet0, int v) {
        this.c = (LayoutInflater)context0.getSystemService("layout_inflater");
        this.getViewTreeObserver().addOnGlobalLayoutListener(new c(this));
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, b1.TagCloudLinkView, v, v);
        this.h = typedArray0.getColor(b1.TagCloudLinkView_tagLayoutColor, TagCloudLinkView.o);
        this.n = typedArray0.getResourceId(b1.TagCloudLinkView_tagLayoutResource, TagCloudLinkView.o);
        this.i = typedArray0.getColor(b1.TagCloudLinkView_tagTextColor, TagCloudLinkView.p);
        this.j = typedArray0.getDimension(b1.TagCloudLinkView_tagTextSize, 11.0f);
        this.k = typedArray0.getBoolean(b1.TagCloudLinkView_isDeletable, false);
        this.l = typedArray0.getColor(b1.TagCloudLinkView_deletableTextColor, TagCloudLinkView.p);
        this.m = typedArray0.getDimension(b1.TagCloudLinkView_deletableTextSize, ((float)TagCloudLinkView.q));
    }

    public void add(a a0) {
        this.b.add(a0);
    }

    public void clear() {
        this.b.clear();
        this.drawTags();
    }

    public void drawTags() {
        if(!this.g) {
            return;
        }
        this.removeAllViews();
        int v = this.getPaddingLeft();
        float f = (float)(this.getPaddingRight() + v);
        int v1 = 0;
        int v2 = 1;
        int v3 = 1;
        for(Object object0: this.b) {
            a a0 = (a)object0;
            View view0 = this.c.inflate(V0.tag, null);
            view0.setId(v2);
            view0.setBackgroundColor(this.h);
            TextView textView0 = (TextView)view0.findViewById(T0.tag_txt);
            textView0.setBackgroundResource(this.n);
            textView0.setText(a0.getText());
            textView0.setHint(a0.getText());
            textView0.setPadding(z0.dp2px(8), z0.dp2px(6), z0.dp2px(8), z0.dp2px(6));
            textView0.setTextColor(this.i);
            textView0.setIncludeFontPadding(false);
            textView0.setGravity(17);
            textView0.setTextSize(0, this.j);
            ViewKt.onClickForJava(textView0, new b(this, textView0, a0, v1));
            float f1 = textView0.getPaint().measureText(a0.getText()) + 16.0f;
            TextView textView1 = (TextView)view0.findViewById(T0.delete_txt);
            if(this.k) {
                textView1.setVisibility(0);
                textView1.setText("×");
                textView1.setPadding(z0.dp2px(8), z0.dp2px(6), z0.dp2px(8), z0.dp2px(6));
                textView1.setTextColor(this.l);
                textView1.setTextSize(this.m);
                textView1.setOnClickListener(new d(this, a0, v1));
                f1 += textView1.getPaint().measureText("×") + 16.0f;
            }
            else {
                textView1.setVisibility(8);
            }
            RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(-2, -2);
            relativeLayout$LayoutParams0.setMargins(0, 0, 0, 0);
            if(((float)this.e) <= f + f1 + 6.0f) {
                relativeLayout$LayoutParams0.addRule(3, v3);
                relativeLayout$LayoutParams0.topMargin = z0.dp2px(6);
                int v4 = this.getPaddingLeft();
                f = (float)(this.getPaddingRight() + v4);
                v3 = v2;
            }
            else {
                relativeLayout$LayoutParams0.addRule(6, v3);
                relativeLayout$LayoutParams0.addRule(1, v2 - 1);
                if(v2 > 1) {
                    relativeLayout$LayoutParams0.leftMargin = z0.dp2px(6);
                    f += 6.0f;
                }
            }
            f += f1;
            this.addView(view0, relativeLayout$LayoutParams0);
            ++v2;
            ++v1;
        }
    }

    public List getTags() {
        return this.b;
    }

    public int height() {
        return this.f;
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        this.e = v;
        this.f = v1;
    }

    public void remove(int v) {
        this.b.remove(v);
        this.drawTags();
    }

    public void setOnTagDeleteListener(e e0) {
    }

    public void setOnTagSelectListener(f f0) {
        this.d = f0;
    }

    public int width() {
        return this.e;
    }
}

