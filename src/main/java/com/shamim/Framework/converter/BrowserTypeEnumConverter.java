package com.shamim.Framework.converter;

import com.shamim.Framework.enums.BrowserTypeEnums;
import org.aeonbits.owner.Converter;

import java.lang.reflect.Method;

public class BrowserTypeEnumConverter implements Converter<BrowserTypeEnums> {
    @Override
    public BrowserTypeEnums convert(Method method, String browser) {
        return BrowserTypeEnums.valueOf(browser.toUpperCase());
    }
}

