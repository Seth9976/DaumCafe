package com.kakao.kandinsky.gesture;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J\"\u0010\t\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001A\u0010\r\u001A\u00020\u00062\u0006\u0010\n\u001A\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\u000E\u0010\u000F\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u0010"}, d2 = {"Lcom/kakao/kandinsky/gesture/GestureInteraction;", "", "LO/i;", "centroid", "", "zoom", "Lkotlin/L;", "onZoom-3MmeM6k", "(JF)V", "onZoom", "pan", "onDrag-k-4lQ0M", "(J)V", "onDrag", "onFinish", "()V", "gesture_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface GestureInteraction {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void onDrag-k-4lQ0M(GestureInteraction gestureInteraction0, long v) {
        }

        public static void onFinish(GestureInteraction gestureInteraction0) {
        }

        public static void onZoom-3MmeM6k(GestureInteraction gestureInteraction0, long v, float f) {
        }
    }

    void onDrag-k-4lQ0M(long arg1);

    void onFinish();

    void onZoom-3MmeM6k(long arg1, float arg2);
}

