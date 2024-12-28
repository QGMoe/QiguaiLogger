package top.qiguaideaaaa.log.factory;

import top.qiguaideaaaa.log.logger.BasicLogger;
import top.qiguaideaaaa.log.config.QiguaiLoggerConfig;
import top.qiguaideaaaa.log.LogLevel;
import top.qiguaideaaaa.log.logger.redirect.RedirectBasicLogger;
import top.qiguaideaaaa.log.list.ArrayLogList;
import top.qiguaideaaaa.log.panel.ConsoleLogPanel;
import top.qiguaideaaaa.log.panel.LogPanel;
import top.qiguaideaaaa.log.prefix.SystemLogPrefix;

public class QiguaiLoggerFactory implements ILoggerFactory {
    public static final String CORE_LOGGER_NAME = "Core Logger";
    private ICoreLoggerFactory coreLoggerFactory = (logPanel, systemName) -> new BasicLogger(logPanel,new SystemLogPrefix(systemName));
    private BasicLogger core;
    private ConsoleLogPanel defaultLogPanel;

    @Override
    public RedirectBasicLogger getLogger(String systemPrefix) {
        return new RedirectBasicLogger(core,new SystemLogPrefix(systemPrefix));
    }

    @Override
    public RedirectBasicLogger getLogger(Class<?> cls) {
        return new RedirectBasicLogger(core,cls);
    }

    public void initialise(){
        defaultLogPanel = new ConsoleLogPanel(new ArrayLogList());
        this.core = coreLoggerFactory.getCoreLogger(defaultLogPanel,CORE_LOGGER_NAME);
        LogLevel defaultLevel = QiguaiLoggerConfig.getLogLevel();
        this.core.setRecordLogLevel(defaultLevel);
    }
    @Override
    public void addLogPanel(LogPanel panel){
        if(panel==null){
            core.warn("Couldn't set new log panel because it's null");
            return;
        }
        this.core.addLogPanel(panel);
    }
    @Override
    public boolean removeLogPanel(LogPanel panel){
        return this.core.removeLogPanel(panel);
    }

    @Override
    public boolean setCoreLoggerFactory(ICoreLoggerFactory coreLoggerFactory) {
        if(coreLoggerFactory == null) return false;
        this.coreLoggerFactory = coreLoggerFactory;
        return true;
    }

    public ConsoleLogPanel getDefaultLogPanel(){
        return this.defaultLogPanel;
    }
}
