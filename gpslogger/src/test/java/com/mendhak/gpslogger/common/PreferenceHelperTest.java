package com.mendhak.gpslogger.common;

import android.content.SharedPreferences;
import android.location.LocationRequest;

import androidx.test.filters.SmallTest;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.junit.runner.RunWith;
import org.mockito.junit.MockitoJUnitRunner;

import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.mock;

@SmallTest
@RunWith(MockitoJUnitRunner.class)
public class PreferenceHelperTest {

    @Rule
    public TemporaryFolder folder = new TemporaryFolder();

    private final Map<String, Object> stored = new HashMap<>();
    private PreferenceHelper preferenceHelper;

    @Before
    public void setUp() throws Exception {
        SharedPreferences prefs = mock(SharedPreferences.class);
        SharedPreferences.Editor editor = mock(SharedPreferences.Editor.class);

        lenient().when(prefs.getString(anyString(), any())).thenAnswer(i -> stored.containsKey(i.getArgument(0)) ? stored.get(i.getArgument(0)) : i.getArgument(1));
        lenient().when(prefs.getBoolean(anyString(), anyBoolean())).thenAnswer(i -> stored.containsKey(i.getArgument(0)) ? stored.get(i.getArgument(0)) : i.getArgument(1));
        lenient().when(prefs.edit()).thenReturn(editor);
        lenient().when(editor.putString(anyString(), any())).thenAnswer(i -> { stored.put(i.getArgument(0), i.getArgument(1)); return editor; });
        lenient().when(editor.putBoolean(anyString(), anyBoolean())).thenAnswer(i -> { stored.put(i.getArgument(0), i.getArgument(1)); return editor; });

        Constructor<PreferenceHelper> constructor = PreferenceHelper.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        preferenceHelper = constructor.newInstance();
        Field prefsField = PreferenceHelper.class.getDeclaredField("prefs");
        prefsField.setAccessible(true);
        prefsField.set(preferenceHelper, prefs);
    }

    @Test
    public void savePropertiesFromPreferences_FusedQuality_SavesTheStoredName() throws Exception {
        preferenceHelper.setFusedQuality("QUALITY_HIGH_ACCURACY");
        File profile = folder.newFile("test.properties");

        preferenceHelper.savePropertiesFromPreferences(profile);

        Properties props = new Properties();
        props.load(new FileInputStream(profile));
        assertThat(props.getProperty(PreferenceNames.FUSED_QUALITY), is("QUALITY_HIGH_ACCURACY"));
    }

    @Test
    public void setPreferenceFromPropertiesFile_FusedQualityRoundTrip_KeepsHighAccuracy() throws Exception {
        preferenceHelper.setFusedQuality("QUALITY_HIGH_ACCURACY");
        File profile = folder.newFile("roundtrip.properties");
        preferenceHelper.savePropertiesFromPreferences(profile);

        stored.clear();
        preferenceHelper.setPreferenceFromPropertiesFile(profile);

        assertThat(preferenceHelper.getFusedQualityName(), is("QUALITY_HIGH_ACCURACY"));
        assertThat(preferenceHelper.getFusedQuality(), is(LocationRequest.QUALITY_HIGH_ACCURACY));
    }

    @Test
    public void getFusedQuality_IntValueFromAnOlderProfile_IsUnderstood() {
        preferenceHelper.setFusedQuality(String.valueOf(LocationRequest.QUALITY_HIGH_ACCURACY));
        assertThat(preferenceHelper.getFusedQuality(), is(LocationRequest.QUALITY_HIGH_ACCURACY));

        preferenceHelper.setFusedQuality(String.valueOf(LocationRequest.QUALITY_LOW_POWER));
        assertThat(preferenceHelper.getFusedQuality(), is(LocationRequest.QUALITY_LOW_POWER));
    }

    @Test
    public void getFusedQuality_NothingStored_IsBalanced() {
        assertThat(preferenceHelper.getFusedQuality(), is(LocationRequest.QUALITY_BALANCED_POWER_ACCURACY));
    }
}
