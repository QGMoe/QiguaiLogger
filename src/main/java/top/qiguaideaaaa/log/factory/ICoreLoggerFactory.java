package top.qiguaideaaaa.log.factory;

import top.qiguaideaaaa.log.logger.BasicLogger;
import top.qiguaideaaaa.log.panel.LogPanel;

public interface ICoreLoggerFactory {
    /**
     * 帮助LoggerFactory获取自定义Logger
     * @param logPanel 提供的logPanel
     * @param systemName 提供的SystemName
     * @return CoreLogger
     */
    BasicLogger getCoreLogger(LogPanel logPanel, String systemName);
}
