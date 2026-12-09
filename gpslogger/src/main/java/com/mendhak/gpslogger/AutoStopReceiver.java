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

package com.mendhak.gpslogger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.mendhak.gpslogger.common.events.CommandEvents;
import com.mendhak.gpslogger.common.slf4j.Logs;
import de.greenrobot.event.EventBus;
import org.slf4j.Logger;

/**
 * Receives the automatic stop alarm and passes it to the logging service.
 *
 * The service is not started from here: if it is not running there is nothing to stop, and starting a
 * foreground service from the background is restricted on newer versions of Android.
 */
public class AutoStopReceiver extends BroadcastReceiver {

    private static final Logger LOG = Logs.of(AutoStopReceiver.class);

    @Override
    public void onReceive(Context context, Intent intent) {
        try {
            LOG.debug("Automatic stop alarm received");
            EventBus.getDefault().post(new CommandEvents.AutoStopAlarm());
        } catch (Exception ex) {
            LOG.error("AutoStopReceiver", ex);
        }
    }
}
