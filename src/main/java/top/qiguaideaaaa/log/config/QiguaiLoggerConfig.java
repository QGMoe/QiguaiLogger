package top.qiguaideaaaa.log.config;

import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.utils.Reporter;

public class QiguaiLoggerConfig {
    public static final String CONFIG_PREFIX = "top.qiguaideaaaa.ivpnfirewallmanager.config.log.";
    public static final String LOG_LEVEL = CONFIG_PREFIX+"defaultLogLevel";

    private static final LogLevel DEFAULT_LOG_LEVEL = LogLevel.INFO;

    private QiguaiLoggerConfig(){}
    public static LogLevel getLogLevel(){
        String setting = System.getProperty(LOG_LEVEL);
        if(setting == null){
            Reporter.debug("No log level setting, use default setting");
            return DEFAULT_LOG_LEVEL;
        }
        setting = setting.toUpperCase();
        for(LogLevel level :LogLevel.values()){
            if(level.name().equals(setting)){
                return level;
            }
        }
        Reporter.warn("Log level setting invalided ,use default setting");
        return DEFAULT_LOG_LEVEL;
    }
}
