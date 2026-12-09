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

package com.mendhak.gpslogger.common;


public  class PreferenceNames {
    public static final String MINIMUM_INTERVAL ="time_before_logging";
    public static final String MINIMUM_DISTANCE = "distance_before_logging";
    public static final String MINIMUM_ACCURACY = "accuracy_before_logging";
    public static final String KEEP_GPS_ON_BETWEEN_FIXES = "keep_fix";
    public static final String LOGGING_RETRY_TIME = "retry_time";

    public static final String LOGGING_RETRY_SHOULD_GET_BEST_POSSIBLE_ACCURACY = "retry_get_best_possible_accuracy";
    public static final String ABSOLUTE_TIMEOUT = "absolute_timeout";
    public static final String PASSIVE_FILTER_INTERVAL = "passive_filter_interval";
    public static final String START_LOGGING_ON_APP_LAUNCH = "startonapplaunch";
    public static final String STOP_LOGGING_ON_APP_LAUNCH = "stoponapplaunch";
    public static final String AUTO_STOP_ASK = "autostop_ask";
    public static final String AUTO_STOP_NEXT_MINUTES = "autostop_next_minutes";
    public static final String AUTO_STOP_NEXT_AT = "autostop_next_at";
    public static final String AUTO_STOP_NEXT_REQUESTED_AT = "autostop_next_requested_at";
    public static final String AUTO_STOP_DEADLINE = "autostop_deadline";
    public static final String START_LOGGING_ON_BOOTUP = "startonbootup";
    public static final String LOG_TO_KML = "log_kml";
    public static final String LOG_TO_GPX = "log_gpx";
    public static final String LOG_AS_GPX_11 = "log_gpx_11";
    public static final String LOG_TO_CSV = "log_plain_text";
    public static final String LOG_TO_CSV_DELIMITER = "log_plain_text_csv_delimiter";
    public static final String LOG_TO_CSV_DECIMAL_COMMA = "log_plain_text_csv_decimal_comma";
    public static final String LOG_TO_GEOJSON = "log_geojson";
    public static final String LOG_TO_NMEA = "log_nmea";
    public static final String LOG_TO_URL = "log_customurl_enabled";
    public static final String LOG_TO_URL_PATH = "log_customurl_url";
    public static final String LOG_TO_URL_BODY = "log_customurl_body";
    public static final String LOG_TO_URL_HEADERS = "log_customurl_headers";
    public static final String LOG_TO_URL_METHOD = "log_customurl_method";
    public static final String LOG_TO_URL_BASICAUTH_USERNAME = "log_customurl_basicauth_username";
    public static final String LOG_TO_URL_BASICAUTH_PASSWORD = "log_customurl_basicauth_password";
    public static final String LOG_TO_URL_BASICAUTH_HIDE_PASSWORD = "log_customurl_basicauth_hide_password";
    public static final String LOG_TO_URL_DISCARD_OFFLINE_LOCATIONS_ENABLED = "log_customurl_discard_offline_locations_enabled";
    public static final String AUTOSEND_CUSTOMURL_ENABLED = "autocustomurl_enabled";
    public static final String CUSTOM_URL_BATCH_SIZE = "custom_url_batch_size";
    public static final String CUSTOM_URL_SLEEP_MS = "custom_url_sleep_ms";

    public static final String AUTOSEND_HTTPFILEUPLOAD_ENABLED = "autohttpfileupload_enabled";
    public static final String HTTPFILEUPLOAD_URL = "httpfileupload_url";
    public static final String HTTPFILEUPLOAD_METHOD = "httpfileupload_method";
    public static final String HTTPFILEUPLOAD_HEADERS = "httpfileupload_headers";
    public static final String HTTPFILEUPLOAD_BASICAUTH_USERNAME = "httpfileupload_basicauth_username";
    public static final String HTTPFILEUPLOAD_BASICAUTH_PASSWORD = "httpfileupload_basicauth_password";
    public static final String HTTPFILEUPLOAD_BODY_TYPE = "httpfileupload_body_type";

    public static final String LOG_TO_OPENGTS = "log_opengts";
    public static final String LOG_PASSIVE_LOCATIONS="log_passive_locations";
    public static final String LOG_SATELLITE_LOCATIONS = "log_satellite_locations";
    public static final String LOG_NETWORK_LOCATIONS="log_network_locations";
    public static final String LOG_FUSED_LOCATIONS="log_fused_locations";
    public static final String FUSED_QUALITY = "fused_quality";
    public static final String NEW_FILE_CREATION_MODE = "new_file_creation";
    public static final String LOG_DELETE_FILES = "delete_files";
    public static final String CUSTOM_FILE_NAME = "new_file_custom_name";
    public static final String CUSTOM_FILE_NAME_KEEP_CHANGING = "new_file_custom_keep_changing";
    public static final String ASK_CUSTOM_FILE_NAME = "new_file_custom_each_time";
    public static final String AUTOSEND_ENABLED = "autosend_enabled";
    public static final String AUTOSEND_FREQUENCY = "autosend_frequency_minutes";
    public static final String AUTOSEND_ON_STOP = "autosend_frequency_whenstoppressed";
    public static final String AUTOSEND_EMAIL_ENABLED = "autoemail_enabled";
    public static final String AUTOSEND_ZIP = "autosend_sendzip";
    public static final String AUTOSEND_OPENGTS_ENABLED = "autoopengts_enabled";
    public static final String EMAIL_SMTP_SERVER = "smtp_server";
    public static final String EMAIL_SMTP_PORT = "smtp_port";
    public static final String EMAIL_SMTP_USERNAME = "smtp_username";
    public static final String EMAIL_SMTP_PASSWORD = "smtp_password";

    public static final String EMAIL_SMTP_SSL = "smtp_ssl";
    public static final String EMAIL_TARGET = "autoemail_target";
    public static final String EMAIL_FROM = "smtp_from";
    public static final String DEBUG_TO_FILE = "debugtofile";
    public static final String OPENGTS_SERVER = "opengts_server";
    public static final String OPENGTS_PORT = "opengts_server_port";
    public static final String OPENGTS_PROTOCOL = "opengts_server_communication_method";
    public static final String OPENGTS_SERVER_PATH = "autoopengts_server_path";
    public static final String OPENGTS_DEVICE_ID = "opengts_device_id";
    public static final String OPENGTS_ACCOUNT_NAME = "opengts_accountname";
    public static final String HIDE_NOTIFICATION_BUTTONS = "hide_notification_buttons";
    public static final String HIDE_NOTIFICATION_FROM_STATUS_BAR = "hide_notification_from_status_bar";
    public static final String HIDE_NOTIFICATION_FROM_LOCK_SCREEN = "hide_notification_from_lock_screen";
    public static final String DISPLAY_IMPERIAL = "useImperial";

    public static final String OPENSTREETMAP_AUTH_STATE = "osm_oauthstate";

    public static final String OPENSTREETMAP_DESCRIPTION = "osm_description";
    public static final String OPENSTREETMAP_TAGS = "osm_tags";
    public static final String OPENSTREETMAP_VISIBILITY = "osm_visibility";
    public static final String OPENSTREETMAP_PROMPT_WHEN_LOGGING_STARTS = "osm_promptfordetails_when_logging_starts";
    public static final String AUTOSEND_DROPBOX_ENABLED = "dropbox_enabled";
    public static final String DROPBOX_LONG_LIVED_ACCESS_TOKEN = "DROPBOX_ACCESS_KEY";
    public static final String DROPBOX_REFRESH_TOKEN = "DROPBOX_REFRESH_TOKEN";
    public static final String GOOGLE_DRIVE_RESETAUTH = "google_drive_resetauth";
    public static final String GOOGLE_DRIVE_AUTH_STATE = "google_drive_auth_state";
    public static final String GOOGLE_DRIVE_FOLDER_PATH = "google_drive_folder_path";
    public static final String AUTOSEND_GOOGLE_DRIVE_ENABLED = "google_drive_enabled";
    public static final String AUTOSEND_OSM_ENABLED = "osm_enabled";
    public static final String FTP_SERVER = "autoftp_server";
    public static final String FTP_PORT = "autoftp_port";
    public static final String FTP_USERNAME = "autoftp_username";
    public static final String FTP_PASSWORD = "autoftp_password";
    public static final String FTP_USE_FTPS = "autoftp_useftps";
    public static final String FTP_SSLORTLS = "autoftp_ssltls";
    public static final String FTP_IMPLICIT = "autoftp_implicit";
    public static final String AUTOSEND_FTP_ENABLED = "autoftp_enabled";
    public static final String FTP_DIRECTORY = "autoftp_directory";
    public static final String OWNCLOUD_BASE_URL = "owncloud_server";
    public static final String OWNCLOUD_USERNAME = "owncloud_username";
    public static final String OWNCLOUD_PASSWORD = "owncloud_password";
    public static final String OWNCLOUD_DIRECTORY = "owncloud_directory";
    public static final String AUTOSEND_OWNCLOUD_ENABLED = "owncloud_enabled";
    public static final String GPSLOGGER_FOLDER = "gpslogger_folder";
    public static final String PREFIX_SERIAL_TO_FILENAME = "new_file_prefix_serial";

    public static final String AUTOSEND_DAWARICH_ENABLED = "dawarich_enabled";
    public static final String DAWARICH_BASE_URL = "dawarich_server";
    public static final String DAWARICH_APIKEY = "dawarich_apikey";
    public static final String DAWARICH_DEVICE_ID = "dawarich_device_id";
    public static final String DAWARICH_DISCARD_LOG_WHEN_OFFLINE = "dawarich_discard_offline_logs";
    public static final String DAWARICH_FILE_PATH = "dawarich_persistence_file_path";
    public static final String LOG_TO_DAWARICH = "dawarich_enable_logging";
    public static final String DAWARICH_BATCH_MIN = "dawarich_bulk_min";
    public static final String DAWARICH_BATCH_MAX = "dawarich_bulk_max";
    public static final String DAWARICH_MOTION = "dawarich_motion";
    public static final String DAWARICH_ACTIVITY = "dawarich_activity";

    public static final String ALTITUDE_SUBTRACT_OFFSET = "altitude_subtractoffset";
    public static final String ALTITUDE_SHOULD_ADJUST = "altitude_subtractgeoidheight";
    public static final String AUTOSEND_WIFI_ONLY = "autosend_wifionly";
    public static final String CURRENT_PROFILE_NAME = "current_profile_name";
    public static final String SELECTED_NAVITEM = "selected_navitem";

    public static final String LAST_VERSION_SEEN_BY_USER = "last_version_seen";
    public static final String USER_SPECIFIED_LANGUAGE = "user_specified_locale";

    public static final String LATLONG_DISPLAY_FORMAT="latlong_display_format";
    public static final String APP_THEME_SETTING = "app_theme_setting";
    public static final String LOGGING_WRITE_TIME_WITH_OFFSET = "file_logging_write_time_with_offset";



    public static enum DegreesDisplayFormat {
        DEGREES_MINUTES_SECONDS, DEGREES_DECIMAL_MINUTES, DECIMAL_DEGREES
    }

    public static final String SFTP_ENABLED ="sftp_enabled";
    public static final String SFTP_HOST ="sftp_host";
    public static final String SFTP_PORT ="sftp_port";
    public static final String SFTP_USER ="sftp_user";
    public static final String SFTP_PASSWORD ="sftp_password";
    public static final String SFTP_PRIVATE_KEY_PATH ="sftp_private_key_path";
    public static final String SFTP_PRIVATE_KEY_PASSPHRASE ="sftp_private_key_passphrase";
    public static final String SFTP_KNOWN_HOST_KEY ="sftp_known_host_key";
    public static final String SFTP_REMOTE_SERVER_PATH ="sftp_remote_server_path";

    public static final String ANNOTATIONS_BUTTON_SETTINGS = "annotations_buttons";

    public static final String ONLY_LOG_IF_SIGNIFICANT_MOTION = "only_log_if_significant_motion";
    public static final String SIGNIFICANT_MOTION_BYPASS_INTERVAL = "significant_motion_bypass_interval";

}
