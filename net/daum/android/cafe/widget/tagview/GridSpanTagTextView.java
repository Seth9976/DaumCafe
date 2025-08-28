package net.daum.android.cafe.widget.tagview;

import Qd.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.widget.TextView.BufferType;
import android.widget.TextView;
import java.util.List;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.model.bookmark.TagBookmark;
import net.daum.android.cafe.util.z0;

public class GridSpanTagTextView extends TextView {
    public static final float DEFAULT_LINE_HEIGHT = 20.0f;
    public static final String EMPTY_STRING = "";
    public static final int TAG_MAX_LENGTH_IF_LOW_DPI = 15;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public float g;
    public boolean h;
    public int i;
    public boolean j;
    public static final int k;
    public static final int l;

    static {
        GridSpanTagTextView.k = Color.parseColor("#000000");
        GridSpanTagTextView.l = Color.parseColor("#ffffff");
    }

    public GridSpanTagTextView(Context context0) {
        super(context0);
        this.b = 0;
        this.c = GridSpanTagTextView.k;
        this.d = GridSpanTagTextView.l;
        this.e = 14;
        this.f = 0;
        this.g = 20.0f;
    }

    public GridSpanTagTextView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = 0;
        this.c = GridSpanTagTextView.k;
        this.d = GridSpanTagTextView.l;
        this.e = 14;
        this.f = 0;
        this.g = 20.0f;
        this.c(context0, attributeSet0, 0);
    }

    public GridSpanTagTextView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = 0;
        this.c = GridSpanTagTextView.k;
        this.d = GridSpanTagTextView.l;
        this.e = 14;
        this.f = 0;
        this.g = 20.0f;
        this.c(context0, attributeSet0, v);
    }

    public final BitmapDrawable a(TextView textView0) {
        textView0.measure(0, 0);
        textView0.layout(0, 0, textView0.getMeasuredWidth(), textView0.getMeasuredHeight());
        int v = textView0.getMeasuredWidth();
        int v1 = textView0.getMeasuredHeight();
        Bitmap.Config bitmap$Config0 = Bitmap.Config.ARGB_8888;
        Canvas canvas0 = new Canvas(Bitmap.createBitmap(v, v1, bitmap$Config0));
        canvas0.translate(((float)(-textView0.getScrollX())), ((float)(-textView0.getScrollY())));
        textView0.draw(canvas0);
        textView0.setDrawingCacheEnabled(true);
        Bitmap bitmap0 = textView0.getDrawingCache().copy(bitmap$Config0, true);
        textView0.destroyDrawingCache();
        return new BitmapDrawable(this.getResources(), bitmap0);
    }

    public final BitmapDrawable b(String s, String s1) {
        boolean z = s.equals(s1);
        int v = s.length();
        if(this.j && v > 15) {
            s = s.substring(0, 8) + "..." + s.substring(v - 7, v);
        }
        TextView textView0 = new TextView(this.getContext());
        textView0.setTextColor((z ? this.d : this.c));
        textView0.setBackgroundResource(this.b);
        textView0.setTextSize(0, ((float)this.e));
        textView0.setText(s);
        textView0.setIncludeFontPadding(false);
        textView0.setGravity(16);
        if(this.f != 0) {
            textView0.setCompoundDrawablePadding(6);
            textView0.setCompoundDrawablesWithIntrinsicBounds(0, 0, this.f, 0);
        }
        textView0.measure(0, 0);
        BitmapDrawable bitmapDrawable0 = this.a(textView0);
        bitmapDrawable0.setBounds(0, 0, bitmapDrawable0.getIntrinsicWidth(), bitmapDrawable0.getIntrinsicHeight());
        return bitmapDrawable0;
    }

    public final void c(Context context0, AttributeSet attributeSet0, int v) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, b1.GridSpanTagTextView, v, v);
        boolean z = false;
        this.b = typedArray0.getResourceId(b1.GridSpanTagTextView_tag_background, 0);
        this.c = typedArray0.getColor(b1.GridSpanTagTextView_tag_text_color, GridSpanTagTextView.k);
        this.d = typedArray0.getColor(b1.GridSpanTagTextView_tag_text_point_color, GridSpanTagTextView.k);
        this.e = typedArray0.getDimensionPixelSize(b1.GridSpanTagTextView_tag_text_size, 14);
        this.f = typedArray0.getResourceId(b1.GridSpanTagTextView_tag_type_drawable, 0);
        this.g = typedArray0.getDimension(b1.GridSpanTagTextView_tag_line_height, 20.0f);
        this.h = typedArray0.getBoolean(b1.GridSpanTagTextView_tag_use_custom_ellipsize, false);
        typedArray0.recycle();
        if(z0.getDeviceDpi(context0) <= 320) {
            z = true;
        }
        this.j = z;
    }

    public void setTagsList(List list0, String s) {
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        if(this.h) {
            int v = 0;
            int v1 = 0;
            for(Object object0: list0) {
                this.measure(0, 0);
                String s1 = ((TagBookmark)object0).getTagString();
                BitmapDrawable bitmapDrawable0 = this.b(s1, s);
                v += bitmapDrawable0.getIntrinsicWidth();
                if(v > this.i) {
                    String s2 = "+" + (list0.size() - v1);
                    spannableStringBuilder0.append(s2);
                    int v2 = spannableStringBuilder0.length();
                    int v3 = spannableStringBuilder0.length();
                    TextView textView0 = new TextView(this.getContext());
                    textView0.setTextColor(this.getResources().getColor(Q0.type_white));
                    textView0.setBackgroundResource(S0.custom_background_tagview_line2);
                    textView0.setTextSize(0, ((float)this.e));
                    textView0.setText(s2);
                    textView0.setIncludeFontPadding(false);
                    textView0.setGravity(16);
                    BitmapDrawable bitmapDrawable1 = this.a(textView0);
                    bitmapDrawable1.setBounds(0, 0, bitmapDrawable1.getIntrinsicWidth(), bitmapDrawable1.getIntrinsicHeight());
                    spannableStringBuilder0.setSpan(new ImageSpan(bitmapDrawable1), v2 - s2.length(), v3, 33);
                    break;
                }
                spannableStringBuilder0.append(s1).append(" ");
                int v4 = spannableStringBuilder0.length();
                int v5 = spannableStringBuilder0.length();
                spannableStringBuilder0.setSpan(new ImageSpan(bitmapDrawable0), v4 - (s1.length() + 1), v5 - 1, 33);
                ++v1;
            }
        }
        else {
            for(Object object1: list0) {
                String s3 = ((TagBookmark)object1).getTagString();
                BitmapDrawable bitmapDrawable2 = this.b(s3, "");
                spannableStringBuilder0.append(s3).append(" ");
                int v6 = spannableStringBuilder0.length();
                int v7 = spannableStringBuilder0.length();
                spannableStringBuilder0.setSpan(new ImageSpan(bitmapDrawable2), v6 - (s3.length() + 1), v7 - 1, 33);
            }
        }
        spannableStringBuilder0.setSpan(new a(this.g), 0, spannableStringBuilder0.length(), 18);
        this.setText(spannableStringBuilder0, TextView.BufferType.SPANNABLE);
        this.measure(0, 0);
    }

    public void setViewEllipsizeWidth(int v) {
        this.i = v;
        Rect rect0 = new Rect();
        this.getPaint().getTextBounds("______", 0, 6, rect0);
        this.i -= rect0.width();
    }
}

