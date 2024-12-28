package top.qiguaideaaaa.log.factory;

import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.log.panel.LogPanel;

public interface ILoggerFactory {
    /**
     * 根据系统名称获得Logger
     * @param systemPrefix 系统名称，作为前缀
     * @return 一个Logger
     */
    Logger getLogger(String systemPrefix);

    /**
     * 根据类获得Logger
     * @param cls 类
     * @return 一个Logger
     */
    Logger getLogger(Class<?> cls);

    /**
     * 添加一个新的Log Panel到核心Logger内<br/>
     * @param panel 新的Log Panel
     */
    void addLogPanel(LogPanel panel);
    /**
     * 从核心Logger内移除一个LogPanel
     * @param panel 要移除的LogPanel
     * @return 成功与否
     */
    boolean removeLogPanel(LogPanel panel);

    /**
     * 设置Core Logger的产生factory
     * @param coreLoggerFactory 指定的ICoreLoggerFactory
     * @return 是否成功设置
     */
    boolean setCoreLoggerFactory(ICoreLoggerFactory coreLoggerFactory);
}
