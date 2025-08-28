package net.daum.android.cafe.schedule.edit;

import android.app.TimePickerDialog;
import android.widget.TimePicker;

public final class i extends TimePickerDialog {
    @Override  // android.app.TimePickerDialog
    public void onTimeChanged(TimePicker timePicker0, int v, int v1) {
        timePicker0.setOnTimeChangedListener(null);
        timePicker0.setCurrentMinute(59);
        timePicker0.setCurrentMinute(((int)(v1 / 5 * 5)));
        timePicker0.setOnTimeChangedListener(this);
    }
}

