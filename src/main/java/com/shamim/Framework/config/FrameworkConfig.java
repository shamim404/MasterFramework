package com.shamim.Framework.config;

import com.shamim.Framework.converter.BrowserTypeEnumConverter;
import com.shamim.Framework.enums.BrowserTypeEnums;
import org.aeonbits.owner.Config;


@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "system:env",
        "file:${user.dir}/src/test/resources/config.properties"
    }
)
public interface FrameworkConfig extends Config {
    @DefaultValue("chrome")
    @ConverterClass(BrowserTypeEnumConverter.class)
    BrowserTypeEnums browser();

    @Key("screrenshotRequired")
    boolean snipRequired();


}
