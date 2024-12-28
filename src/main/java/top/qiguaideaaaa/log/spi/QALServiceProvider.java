package top.qiguaideaaaa.log.spi;

import top.qiguaideaaaa.log.factory.ICoreLoggerFactory;
import top.qiguaideaaaa.log.factory.ILoggerFactory;

public interface QALServiceProvider {
    ILoggerFactory getFactory();
    void setICoreLoggerFactory(ICoreLoggerFactory factory);
    void initialize();
}
