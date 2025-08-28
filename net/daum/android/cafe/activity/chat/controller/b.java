package net.daum.android.cafe.activity.chat.controller;

import N9.f;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.EditText;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.chat.ChatRoomActivity;
import net.daum.android.cafe.util.z;
import vc.a;

public final class b implements TextWatcher, View.OnClickListener {
    public final f b;
    public final EditText c;
    public final View d;

    public b(ChatRoomActivity chatRoomActivity0, View view0) {
        super();
        f f0 = chatRoomActivity0.getChatRoomManager();
        this.b = f0;
        View view1 = chatRoomActivity0.findViewById(T0.activity_chat_room_input_layout_line);
        if(f0.isCafeChat()) {
            view0.setVisibility(8);
            view1.setVisibility(8);
            return;
        }
        view0.setVisibility(0);
        view1.setVisibility(0);
        EditText editText0 = (EditText)view0.findViewById(T0.activity_chat_room_input_text);
        this.c = editText0;
        editText0.addTextChangedListener(this);
        View view2 = view0.findViewById(T0.activity_chat_room_input_send_button);
        this.d = view2;
        view2.setOnClickListener(this);
        view2.setContentDescription(chatRoomActivity0.getString(Z0.chat_message_description_send_button));
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        EditText editText0 = this.c;
        if(editText0 != null) {
            View view0 = this.d;
            if(view0 != null) {
                z.limitEditTextByByteLength(editText0, 4000);
                if((this.c == null ? "" : this.c.getText().toString().trim()).length() > 0) {
                    view0.setSelected(true);
                    return;
                }
                view0.setSelected(false);
            }
        }
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    public void clearInputBar() {
        EditText editText0 = this.c;
        if(editText0 == null) {
            return;
        }
        editText0.setText("");
    }

    public void hideSoftKeyboard() {
        EditText editText0 = this.c;
        if(editText0 != null) {
            a.hide(editText0);
        }
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(view0.getId() == T0.activity_chat_room_input_send_button) {
            String s = this.c == null ? "" : this.c.getText().toString().trim();
            if(!z.isEmpty(s)) {
                this.b.sendMessage(s);
            }
        }
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    public void setInputBar(boolean z) {
        EditText editText0 = this.c;
        if(editText0 != null) {
            View view0 = this.d;
            if(view0 != null) {
                this.hideSoftKeyboard();
                editText0.setText("");
                editText0.clearFocus();
                editText0.setClickable(z);
                editText0.setFocusable(z);
                editText0.setFocusableInTouchMode(z);
                view0.setOnClickListener((z ? this : null));
            }
        }
    }
}

