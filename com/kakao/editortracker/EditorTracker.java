package com.kakao.editortracker;

import U7.l;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001A\u00020\u00042\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0006\u001A\u00020\u00042\u0006\u0010\t\u001A\u00020\bH&¢\u0006\u0004\b\u0006\u0010\nJ#\u0010\r\u001A\u00020\u00042\u0012\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\r\u0010\u0007J-\u0010\r\u001A\u00020\u00042\b\u0010\t\u001A\u0004\u0018\u00010\b2\u0012\u0010\f\u001A\u000E\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u000F"}, d2 = {"Lcom/kakao/editortracker/EditorTracker;", "", "Lkotlin/Function1;", "Lcom/kakao/editortracker/data/EditorInfo;", "Lkotlin/L;", "editorBuilder", "load", "(LU7/l;)V", "", "editorVersion", "(Ljava/lang/String;)V", "Lcom/kakao/editortracker/data/Action;", "clickBuilder", "click", "(Ljava/lang/String;LU7/l;)V", "editortracker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface EditorTracker {
    void click(l arg1);

    void click(String arg1, l arg2);

    void load(l arg1);

    void load(String arg1);
}

