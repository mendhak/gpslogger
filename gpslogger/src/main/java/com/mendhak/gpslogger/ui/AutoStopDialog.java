/*
 * Copyright (C) 2016 mendhak
 *
 * This file is part of GPSLogger for Android.
 *
 * GPSLogger for Android is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 2 of the License, or
 * (at your option) any later version.
 *
 * GPSLogger for Android is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with GPSLogger for Android.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.mendhak.gpslogger.ui;

import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.TimePicker;

import androidx.appcompat.app.AlertDialog;

import com.mendhak.gpslogger.R;
import com.mendhak.gpslogger.common.AutoStop;

import java.util.Calendar;

/**
 * The "stop logging automatically after..." choice list, used when logging is started and when the
 * timer of a running session is changed.
 */
public final class AutoStopDialog {

    public interface Listener {
        /**
         * The user made a choice.
         *
         * @param minutes   stop this many minutes from now, or 0
         * @param timeOfDay stop at this time of day (HH:mm), or empty. Both 0 and empty means no limit.
         */
        void onChosen(int minutes, String timeOfDay);

        /**
         * The user closed the list without choosing (back, or a tap outside).
         */
        void onDismissed();
    }

    private AutoStopDialog() {
    }

    public static void show(final Context context, final CharSequence title, final Listener listener) {
        final int[] minutesForChoice = context.getResources().getIntArray(R.array.autostop_choice_minutes);

        // A choice is a single decision: make sure it is only reported once, however the dialog ends.
        final boolean[] decided = {false};

        new AlertDialog.Builder(context)
                .setTitle(title)
                .setItems(R.array.autostop_choice_entries, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface d, int which) {
                        if (decided[0]) {
                            return;
                        }
                        int minutes = minutesForChoice[which];
                        if (minutes < 0) {
                            showUntilTime(context, title, listener, decided);
                            return;
                        }
                        decided[0] = true;
                        listener.onChosen(minutes, "");
                    }
                })
                .setOnCancelListener(new DialogInterface.OnCancelListener() {
                    @Override
                    public void onCancel(DialogInterface d) {
                        if (decided[0]) {
                            return;
                        }
                        decided[0] = true;
                        listener.onDismissed();
                    }
                })
                .show();
    }

    /**
     * Cancelling the clock picker means the user still wants a limit, so go back to the list.
     */
    private static void showUntilTime(final Context context, final CharSequence title, final Listener listener, final boolean[] decided) {
        final boolean[] picked = {false};
        Calendar now = Calendar.getInstance();
        int suggestedHour = Math.min(now.get(Calendar.HOUR_OF_DAY) + 1, 23);

        TimePickerDialog picker = new TimePickerDialog(context,
                new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        if (picked[0]) {
                            return;
                        }
                        picked[0] = true;
                        decided[0] = true;
                        listener.onChosen(0, AutoStop.formatTimeOfDay(hourOfDay, minute));
                    }
                },
                suggestedHour, 0, android.text.format.DateFormat.is24HourFormat(context));

        picker.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface d) {
                if (!picked[0]) {
                    decided[0] = false;
                    show(context, title, listener);
                }
            }
        });
        picker.show();
    }
}
