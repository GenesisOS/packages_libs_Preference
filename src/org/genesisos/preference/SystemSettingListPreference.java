/*
 * SPDX-FileCopyrightText: 2016 The CyanogenMod Project
 * SPDX-FileCopyrightText: The LiineageOS Project
 * SPDX-FileCopyrightText: GenesisOS
 * SPDX-License-Identifier: Apache-2.0
 */
package org.genesisos.preference;

import android.content.Context;
import android.util.AttributeSet;

import android.provider.Settings;

public class SystemSettingListPreference extends SelfRemovingListPreference {
    public SystemSettingListPreference(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public SystemSettingListPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public int getIntValue(int defValue) {
        return getValue() == null ? defValue : Integer.valueOf(getValue());
    }

    @Override
    protected boolean isPersisted() {
        return Settings.System.getString(getContext().getContentResolver(), getKey()) != null;
    }

    @Override
    protected void putString(String key, String value) {
        Settings.System.putString(getContext().getContentResolver(), key, value);
    }

    @Override
    protected String getString(String key, String defaultValue) {
        String result = Settings.System.getString(getContext().getContentResolver(), key);
        return result == null ? defaultValue : result;
    }
}
